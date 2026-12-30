#define _CRT_SECURE_NO_WARNINGS 1
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>
#ifdef _WIN32
#include <windows.h>
#endif
#define DATA_FILE "leave_data.txt"
#define MAX_NAME 20
#define MAX_CLASS 32
#define MAX_REASON 64
#define MAX_DAYS 30
#define FIELD_CNT 8
#define ID_MAX 2147483000L
typedef struct {
    int  id;
    char name[MAX_NAME];
    char cls[MAX_CLASS];
    char type[12];
    int  sy, sm, sd;
    int  ey, em, ed;
    int  days, state;
    char reason[MAX_REASON];
} Leave;
typedef struct Node { Leave data; struct Node* next; } Node;
static Node* g_head = NULL; static int g_bad_lines = 0;
/* ---------- 日期工具 ---------- */
static int is_leap(int y) { return (y % 4 == 0 && y % 100 != 0) || y % 400 == 0; }
static int month_days(int y, int m)
{
    static const int t[] = { 31,28,31,30,31,30,31,31,30,31,30,31 };
    if (m < 1 || m > 12) return 0;
    return (m == 2 && is_leap(y)) ? 29 : t[m - 1];
}
static int valid_date(int y, int m, int d)
{
    return y >= 2000 && y <= 2100 && m >= 1 && m <= 12 && d >= 1 && d <= month_days(y, m);
}
static long date_to_days(int y, int m, int d)
{
    long yy = y, mm = m;
    if (mm < 3) { yy--; mm += 12; }
    return 365 * yy + yy / 4 - yy / 100 + yy / 400 + (153 * (mm - 3) + 2) / 5 + d;
}
static int parse_date(const char* s, int* y, int* m, int* d)
{
    return sscanf(s, "%d-%d-%d", y, m, d) == 3 && valid_date(*y, *m, *d);
}

/* ---------- 输入工具 ---------- */
static int read_line(char* buf, int n)
{
    int l;
    if (!fgets(buf, n, stdin)) { buf[0] = '\0'; return 0; }
    l = (int)strlen(buf);
    while (l > 0 && (buf[l - 1] == '\n' || buf[l - 1] == '\r')) buf[--l] = '\0';
    return 1;
}
static int read_int(const char* tip, int lo, int hi, int* out)
{
    char buf[32], * end;
    long v;
    while (1) {
        printf("%s", tip);
        if (!read_line(buf, sizeof buf)) return 0;
        v = strtol(buf, &end, 10);
        while (end && *end == ' ') end++;
        if (buf[0] && end && *end == '\0' && v >= lo && v <= hi) { *out = (int)v; return 1; }
        printf("输入无效，请输入 %d~%d 之间的整数。\n", lo, hi);
    }
}
static int is_blank(const char* s)
{
    while (*s) { if (!isspace((unsigned char)*s)) return 0; s++; }
    return 1;
}
/* ---------- 链表操作 ---------- */
static Node* node_new(const Leave* lv)
{
    Node* p = (Node*)malloc(sizeof(Node));
    if (!p) { printf("内存分配失败。\n"); exit(1); }
    p->data = *lv;
    p->next = NULL;
    return p;
}
static void list_append(Node* p)
{
    Node* q = g_head;
    if (!g_head) { g_head = p; return; }
    while (q->next) q = q->next;
    q->next = p;
}
static int list_count(void)
{
    int n = 0;
    Node* p = g_head;
    while (p) { n++; p = p->next; }
    return n;
}
static Node* find_id(int id)
{
    Node* p = g_head;
    while (p && p->data.id != id) p = p->next;
    return p;
}
/* 同一学生、未销假且时间区间重叠视为冲突 */
static int has_overlap(int id, long s, long e)
{
    Node* p = g_head;
    while (p) {
        if (p->data.id == id && p->data.state != 2) {
            long ps = date_to_days(p->data.sy, p->data.sm, p->data.sd);
            long pe = date_to_days(p->data.ey, p->data.em, p->data.ed);
            if (!(e < ps || s > pe)) return 1;
        }
        p = p->next;
    }
    return 0;
}
/* ---------- 记录校验 ---------- */
static void fill_days(Leave* lv)
{
    lv->days = (int)(date_to_days(lv->ey, lv->em, lv->ed)
        - date_to_days(lv->sy, lv->sm, lv->sd) + 1);
}
static int check_leave(const Leave* lv, char* err, int errsz)
{
    if (lv->id <= 0) { snprintf(err, errsz, "学号必须为正整数"); return 0; }
    if (is_blank(lv->name)) { snprintf(err, errsz, "姓名不能为空"); return 0; }
    if (is_blank(lv->cls)) { snprintf(err, errsz, "班级不能为空"); return 0; }
    if (is_blank(lv->type)) { snprintf(err, errsz, "请假类型不能为空"); return 0; }
    if (!valid_date(lv->sy, lv->sm, lv->sd)) { snprintf(err, errsz, "起始日期非法"); return 0; }
    if (!valid_date(lv->ey, lv->em, lv->ed)) { snprintf(err, errsz, "结束日期非法"); return 0; }
    if (date_to_days(lv->ey, lv->em, lv->ed) < date_to_days(lv->sy, lv->sm, lv->sd)) {
        snprintf(err, errsz, "结束日期早于起始日期"); return 0;
    }
    if (lv->days < 1 || lv->days > MAX_DAYS) { snprintf(err, errsz, "请假天数须在 1~%d 天", MAX_DAYS); return 0; }
    if (lv->state < 0 || lv->state > 2) { snprintf(err, errsz, "状态取值非法"); return 0; }
    return 1;
}
/* ---------- 文件读写 ---------- */
static int load_file(void)
{
    char line[256], * f[FIELD_CNT], * tok, err[80];
    int lineno = 0, ok = 0, n, l;
    long idv;
    Leave lv;
    FILE* fp = fopen(DATA_FILE, "r");
    if (!fp) { printf("未找到 %s，已按空表启动。\n", DATA_FILE); return 0; }
    while (fgets(line, sizeof line, fp)) {
        lineno++;
        l = (int)strlen(line);
        while (l > 0 && (line[l - 1] == '\n' || line[l - 1] == '\r')) line[--l] = '\0';
        if (is_blank(line)) continue;
        n = 0;
        tok = strtok(line, "|");
        while (tok && n < FIELD_CNT) { f[n++] = tok; tok = strtok(NULL, "|"); }
        if (n != FIELD_CNT) { g_bad_lines++; continue; }
        memset(&lv, 0, sizeof lv);
        idv = strtol(f[0], NULL, 10);
        if (idv <= 0 || idv > ID_MAX) { g_bad_lines++; continue; }
        lv.id = (int)idv;
        snprintf(lv.name, sizeof lv.name, "%s", f[1]);
        snprintf(lv.cls, sizeof lv.cls, "%s", f[2]);
        snprintf(lv.type, sizeof lv.type, "%s", f[3]);
        snprintf(lv.reason, sizeof lv.reason, "%s", f[7]);
        lv.state = (int)strtol(f[6], NULL, 10);
        if (!parse_date(f[4], &lv.sy, &lv.sm, &lv.sd)) { g_bad_lines++; continue; }
        if (!parse_date(f[5], &lv.ey, &lv.em, &lv.ed)) { g_bad_lines++; continue; }
        fill_days(&lv);
        if (!check_leave(&lv, err, sizeof err)) { g_bad_lines++; continue; }
        list_append(node_new(&lv));
        ok++;
    }
    fclose(fp);
    printf("载入完成：有效 %d 条，忽略异常 %d 条（共扫描 %d 行）。\n", ok, g_bad_lines, lineno);
    return ok;
}
static void save_file(void)
{
    FILE* fp = fopen(DATA_FILE, "w");
    Node* p = g_head;
    if (!fp) { printf("保存失败，无法写入 %s。\n", DATA_FILE); return; }
    while (p) {
        fprintf(fp, "%d|%s|%s|%s|%04d-%02d-%02d|%04d-%02d-%02d|%d|%s\n",
            p->data.id, p->data.name, p->data.cls, p->data.type,
            p->data.sy, p->data.sm, p->data.sd,
            p->data.ey, p->data.em, p->data.ed, p->data.state, p->data.reason);
        p = p->next;
    }
    fclose(fp);
    printf("已保存 %d 条记录到 %s。\n", list_count(), DATA_FILE);
}
/* ---------- 显示与排序 ---------- */
static const char* state_cn(int s)
{
    return s == 0 ? "待审批" : (s == 1 ? "已批准" : "已销假");
}
/* 按显示宽度补齐：中文占两列，避免表格错位 */
static int dwidth(const char* s)
{
    int w = 0; unsigned char c;
    while ((c = (unsigned char)*s++)) w += (c < 0x80) ? 1 : (((c & 0xC0) != 0x80) ? 2 : 0);
    return w;
}
static void put_pad(const char* s, int w)
{
    int d = w - dwidth(s);
    printf("%s", s);
    while (d-- > 0) putchar(' ');
}
static void print_head(void)
{
    put_pad("学号", 11); put_pad("姓名", 10); put_pad("班级", 16); put_pad("类型", 8);
    printf("%-24s%-8s", "起始~结束", "天数");
    put_pad("状态", 10); printf("事由\n");
    printf("--------------------------------------------------------------------------\n");
}
static void print_one(const Leave* lv)
{
    char span[32];
    printf("%-10d ", lv->id);
    put_pad(lv->name, 10); put_pad(lv->cls, 16); put_pad(lv->type, 8);
    snprintf(span, sizeof span, "%04d-%02d-%02d~%02d-%02d-%02d",
        lv->sy, lv->sm, lv->sd, lv->ey, lv->em, lv->ed);
    printf("%-24s%-8d", span, lv->days);
    put_pad(state_cn(lv->state), 10);
    printf("%s\n", lv->reason);
}
static void sort_by_start(void)
{
    int n = list_count(), i;
    Leave t;
    for (i = 0; i < n - 1; i++) {
        Node* p = g_head;
        while (p && p->next) {
            if (date_to_days(p->data.sy, p->data.sm, p->data.sd)
    > date_to_days(p->next->data.sy, p->next->data.sm, p->next->data.sd)) {
                t = p->data; p->data = p->next->data; p->next->data = t;
            }
            p = p->next;
        }
    }
}
/* ---------- 功能模块 ---------- */
static void add_record(void)
{
    Leave lv;
    char buf[64], err[80];
    long s, e;
    memset(&lv, 0, sizeof lv);
    printf("\n===== 登记请假 =====\n");
    if (!read_int("学号：", 1, 2147483000, &lv.id)) return;
    if (find_id(lv.id)) printf("提示：该学号已有请假记录，本次将新增一条。\n");
    printf("姓名："); if (!read_line(lv.name, sizeof lv.name)) return;
    printf("班级："); if (!read_line(lv.cls, sizeof lv.cls)) return;
    printf("请假类型（病假/事假/公假）："); if (!read_line(lv.type, sizeof lv.type)) return;
    while (1) {
        printf("起始日期（YYYY-MM-DD）：");
        if (!read_line(buf, sizeof buf)) return;
        if (parse_date(buf, &lv.sy, &lv.sm, &lv.sd)) break;
        printf("日期非法，请重新输入。\n");
    }
    while (1) {
        printf("结束日期（YYYY-MM-DD）：");
        if (!read_line(buf, sizeof buf)) return;
        if (!parse_date(buf, &lv.ey, &lv.em, &lv.ed)) { printf("日期非法，请重新输入。\n"); continue; }
        if (date_to_days(lv.ey, lv.em, lv.ed) < date_to_days(lv.sy, lv.sm, lv.sd)) {
            printf("结束日期早于起始日期，请重新输入。\n"); continue;
        }
        break;
    }
    printf("事由："); if (!read_line(lv.reason, sizeof lv.reason)) return;
    if (!read_int("状态（0待审批 1已批准 2已销假）：", 0, 2, &lv.state)) return;
    fill_days(&lv);
    if (!check_leave(&lv, err, sizeof err)) { printf("登记失败：%s。\n", err); return; }
    s = date_to_days(lv.sy, lv.sm, lv.sd);
    e = date_to_days(lv.ey, lv.em, lv.ed);
    if (lv.state != 2 && has_overlap(lv.id, s, e)) {
        printf("登记失败：该生此时间段已有未销假的请假，时间冲突。\n"); return;
    }
    list_append(node_new(&lv));
    printf("登记成功，共 %d 天。\n", lv.days);
}
static void query_by_id(void)
{
    int id, found = 0;
    Node* p = g_head;
    printf("\n===== 按学号查询 =====\n");
    if (!read_int("学号：", 1, 2147483000, &id)) return;
    printf("\n"); print_head();
    while (p) { if (p->data.id == id) { print_one(&p->data); found++; } p = p->next; }
    if (found) printf("共 %d 条记录。\n", found); else printf("未找到该学号的记录。\n");
}
static void query_by_class(void)
{
    char cls[MAX_CLASS];
    int found = 0;
    Node* p = g_head;
    printf("\n===== 按班级查询 =====\n");
    printf("班级："); if (!read_line(cls, sizeof cls)) return;
    printf("\n"); print_head();
    while (p) { if (!strcmp(p->data.cls, cls)) { print_one(&p->data); found++; } p = p->next; }
    if (found) printf("共 %d 条记录。\n", found); else printf("该班级暂无请假记录。\n");
}
static void show_all(void)
{
    int n = list_count();
    Node* p = g_head;
    printf("\n===== 全部记录（%d 条，按起始日期排序）=====\n", n);
    if (n == 0) { printf("当前无记录。\n"); return; }
    sort_by_start();
    print_head();
    while (p) { print_one(&p->data); p = p->next; }
}
static void change_state(void)
{
    int id, st;
    Node* p;
    printf("\n===== 审批 / 销假 =====\n");
    if (!read_int("学号：", 1, 2147483000, &id)) return;
    p = find_id(id);
    if (!p) { printf("未找到该学号的记录。\n"); return; }
    printf("当前记录：\n"); print_head(); print_one(&p->data);
    if (!read_int("新状态（0待审批 1已批准 2已销假）：", 0, 2, &st)) return;
    if (st == p->data.state) { printf("状态未变化。\n"); return; }
    p->data.state = st;
    printf("已更新为：%s。\n", state_cn(st));
}
static void del_record(void)
{
    int id, cnt = 0;
    Node* p = g_head, * prev = NULL, * victim;
    printf("\n===== 删除记录 =====\n");
    if (!read_int("学号：", 1, 2147483000, &id)) return;
    while (p) {
        if (p->data.id == id) {
            victim = p;
            if (prev) prev->next = p->next; else g_head = p->next;
            p = p->next;
            free(victim);
            cnt++;
        }
        else { prev = p; p = p->next; }
    }
    if (cnt) printf("已删除 %d 条记录。\n", cnt); else printf("未找到该学号的记录。\n");
}
static void statistics(void)
{
    int n = list_count(), wait = 0, pass = 0, back = 0, total = 0, sick = 0, thing = 0, pub = 0;
    Node* p = g_head;
    while (p) {
        total += p->data.days;
        if (p->data.state == 0) wait++; else if (p->data.state == 1) pass++; else back++;
        if (!strcmp(p->data.type, "病假")) sick++;
        else if (!strcmp(p->data.type, "事假")) thing++;
        else if (!strcmp(p->data.type, "公假")) pub++;
        p = p->next;
    }
    printf("\n===== 统计信息 =====\n");
    printf("记录总数：%d 条，累计请假 %d 天\n", n, total);
    printf("状态分布：待审批 %d 条，已批准 %d 条，已销假 %d 条\n", wait, pass, back);
    printf("类型分布：病假 %d 条，事假 %d 条，公假 %d 条\n", sick, thing, pub);
    if (n > 0) printf("平均每条请假 %.2f 天\n", (double)total / n);
}
static void menu(void)
{
    printf("\n=========== 学生请假登记系统 ===========\n"
        "  1.登记请假  2.按学号查询  3.按班级查询\n"
        "  4.显示全部  5.审批/销假    6.删除记录\n"
        "  7.统计信息  8.保存数据     0.保存并退出\n"
        "========================================\n");
}

int main(void)
{
    int ch;
#ifdef _WIN32
    SetConsoleOutputCP(65001);
    SetConsoleCP(65001);
#endif
    printf("正在读取数据文件 %s ...\n", DATA_FILE);
    load_file();
    while (1) {
        menu();
        if (!read_int("", 0, 8, &ch)) { save_file(); printf("已退出系统。\n"); return 0; }
        switch (ch) {
        case 1: add_record(); break;
        case 2: query_by_id(); break;
        case 3: query_by_class(); break;
        case 4: show_all(); break;
        case 5: change_state(); break;
        case 6: del_record(); break;
        case 7: statistics(); break;
        case 8: save_file(); break;
        case 0: save_file(); printf("已退出系统。\n"); return 0;
        default: printf("无效选项，请重新选择。\n");
        }
    }
}
//（注：内容由AI生成）
