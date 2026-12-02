-- Temp
create DATABASE teaching;
use teaching;
SET NAMES utf8;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for class
-- ----------------------------


DROP TABLE IF EXISTS `class`;
CREATE TABLE `class`  (
  `classno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `classname` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `department` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `monitor` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`classno`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of class
-- ----------------------------
INSERT INTO `class` VALUES ('080501', '计算机0801', '计算机学院', '刘国平');
INSERT INTO `class` VALUES ('080601', '机械0801', '机械学院', '王善执');
INSERT INTO `class` VALUES ('090501', '计算机0901', '计算机学院', '马文斐');
INSERT INTO `class` VALUES ('090502', '计算机0902', '计算机学院', '章成楠');
INSERT INTO `class` VALUES ('090801', '管理0901', '管理学院', '党海平');
INSERT INTO `class` VALUES ('090802', '管理0802', '管理学院', '李红章');

-- ----------------------------
-- Table structure for course
-- ----------------------------
DROP TABLE IF EXISTS `course`;
CREATE TABLE `course`  (
  `courseno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `cname` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `type` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `period` tinyint(4) NULL DEFAULT NULL,
  `credit` decimal(4, 1) NULL DEFAULT NULL,
  PRIMARY KEY (`courseno`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of course
-- ----------------------------
INSERT INTO `course` VALUES ('c05103', '电子技术', '必修', 64, 4.0);
INSERT INTO `course` VALUES ('c05109', 'C语言', '必修', 72, 4.5);
INSERT INTO `course` VALUES ('c05127', '数据结构', '必修', 64, 4.0);
INSERT INTO `course` VALUES ('c05138', '软件工程', '选修', 48, 3.0);
INSERT INTO `course` VALUES ('c06108', '机械制图', '必修', 60, 3.5);
INSERT INTO `course` VALUES ('c06127', '机械设计', '必修', 64, 4.0);
INSERT INTO `course` VALUES ('c06172', '铸造工艺', '选修', 42, 2.5);
INSERT INTO `course` VALUES ('c08106', '经济法', '必修', 48, 3.0);
INSERT INTO `course` VALUES ('c08123', '金融学', '必修', 40, 2.5);
INSERT INTO `course` VALUES ('c08171', '会计软件', '选修', 32, 2.0);

-- ----------------------------
-- Table structure for score
-- ----------------------------
DROP TABLE IF EXISTS `score`;
CREATE TABLE `score`  (
  `studentno` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `courseno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `usually` decimal(6, 2) NULL DEFAULT NULL,
  `final` decimal(6, 2) NULL DEFAULT NULL,
  PRIMARY KEY (`studentno`, `courseno`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of score
-- ----------------------------
INSERT INTO `score` VALUES ('0822111208', 'c05109', 85.00, 91.00);
INSERT INTO `score` VALUES ('0822111208', 'c06108', 89.00, 95.00);
INSERT INTO `score` VALUES ('0822111208', 'c06127', 78.00, 67.00);
INSERT INTO `score` VALUES ('0823210007', 'c05103', 82.00, 69.00);
INSERT INTO `score` VALUES ('0823210007', 'c05109', 85.00, 77.00);
INSERT INTO `score` VALUES ('0824113307', 'c05103', 85.00, 77.00);
INSERT INTO `score` VALUES ('0824113307', 'c05109', 88.00, 79.00);
INSERT INTO `score` VALUES ('0824113307', 'c06108', 66.00, 82.00);
INSERT INTO `score` VALUES ('0922210009', 'c05103', 87.00, 82.00);
INSERT INTO `score` VALUES ('0922210009', 'c05109', 77.00, 91.00);
INSERT INTO `score` VALUES ('0922221324', 'c05103', 88.00, 62.00);
INSERT INTO `score` VALUES ('0922221324', 'c05109', 91.00, 77.00);
INSERT INTO `score` VALUES ('0925111109', 'c08106', 79.00, 99.00);
INSERT INTO `score` VALUES ('0925111109', 'c08123', 85.00, 92.00);
INSERT INTO `score` VALUES ('0925111109', 'c08171', 77.00, 92.00);
INSERT INTO `score` VALUES ('0925121107', 'c05103', 74.00, 91.00);
INSERT INTO `score` VALUES ('0925121107', 'c05109', 89.00, 62.00);
INSERT INTO `score` VALUES ('0935222201', 'c05109', 99.00, 92.00);
INSERT INTO `score` VALUES ('0935222201', 'c08171', 95.00, 82.00);
INSERT INTO `score` VALUES ('0937221508', 'c08106', 78.00, 95.00);
INSERT INTO `score` VALUES ('0937221508', 'c08123', 78.00, 89.00);
INSERT INTO `score` VALUES ('0937221508', 'c08171', 88.00, 98.00);

-- ----------------------------
-- Table structure for student
-- ----------------------------
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student`  (
  `studentno` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '学生学号',
  `sname` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '学生姓名',
  `sex` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `birthday` datetime NULL DEFAULT NULL COMMENT '出生日期',
  `classno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班级编号',
  `point` smallint(6) NULL DEFAULT NULL COMMENT '入学成绩',
  `phone` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电话',
  `Email` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电子信箱',
  PRIMARY KEY (`studentno`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of student
-- ----------------------------
INSERT INTO `student` VALUES ('0822111208', '韩吟秋', '男', '1989-12-18 00:00:00', '080601', 666, '15878945612', 'han@163.com');
INSERT INTO `student` VALUES ('0823210007', '宿致远', '男', '1988-12-07 00:00:00', '080501', 658, '12545678998', 'su12@163.com');
INSERT INTO `student` VALUES ('0824113307', '崔岩坚', '男', '1988-04-08 00:00:00', '080601', 787, '15556845645', 'cui@126.com');
INSERT INTO `student` VALUES ('0922210009', '许海冰', '男', '1989-09-08 00:00:00', '090501', 789, '13623456778', 'qwe@163.com');
INSERT INTO `student` VALUES ('0922221324', '何影', '女', '1990-10-07 00:00:00', '090501', 879, '13178978999', 'aaa@sina.com');
INSERT INTO `student` VALUES ('0925111109', '敬秉辰', '男', '1991-01-02 00:00:00', '090801', 789, '15678945623', 'jing@sinacom');
INSERT INTO `student` VALUES ('0925121107', '梁欣', '女', '1989-07-07 00:00:00', '090502', 777, '12145678921', 'bing@126.com');
INSERT INTO `student` VALUES ('0935222201', '夏文斐', '女', '1990-08-09 00:00:00', '090502', 867, '15978945645', 'tang@163.com');
INSERT INTO `student` VALUES ('0937221508', '平清', '女', '1989-12-17 00:00:00', '090802', 789, '12367823453', 'ping@163.com');

-- ----------------------------
-- Table structure for teach_class
-- ----------------------------
DROP TABLE IF EXISTS `teach_class`;
CREATE TABLE `teach_class`  (
  `teachno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `classno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `courseno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`teachno`, `classno`, `courseno`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teach_class
-- ----------------------------
INSERT INTO `teach_class` VALUES ('t05001', '080501', 'c05109');
INSERT INTO `teach_class` VALUES ('t05001', '090502', 'c05127');
INSERT INTO `teach_class` VALUES ('t05003', '090501', 'c05127');
INSERT INTO `teach_class` VALUES ('t05011', '090502', 'c05138');
INSERT INTO `teach_class` VALUES ('t05017', '090501', 'c05127');
INSERT INTO `teach_class` VALUES ('t06011', '080601', 'c06127');
INSERT INTO `teach_class` VALUES ('t06023', '080601', 'c06172');
INSERT INTO `teach_class` VALUES ('t07019', '090801', 'c08106');

-- ----------------------------
-- Table structure for teacher
-- ----------------------------
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher`  (
  `teacherno` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `tname` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `major` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `prof` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `department` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`teacherno`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teacher
-- ----------------------------
INSERT INTO `teacher` VALUES ('t05001', '韩晋升', '软件工程', '教授', '计算机学院');
INSERT INTO `teacher` VALUES ('t05003', '刘元朝', '网络技术', '教授', '计算机学院');
INSERT INTO `teacher` VALUES ('t05011', '海封', '计算机设计', '副教授', '计算机学院');
INSERT INTO `teacher` VALUES ('t05017', '卢明欣', '软件测试', '讲师', '计算机学院');
INSERT INTO `teacher` VALUES ('t06011', '胡海悦', '机械制造', '教授', '机械学院');
INSERT INTO `teacher` VALUES ('t06023', '姚思远', '铸造工艺', '副教授', '机械学院');
INSERT INTO `teacher` VALUES ('t07019', '马爱芬', '经济管理', '讲师', '管理学院');
INSERT INTO `teacher` VALUES ('t08017', '田有余', '金融管理', '副教授', '管理学院');

SET FOREIGN_KEY_CHECKS = 1;

3.利用T-SQL语句在teaching数据库中创建v_teacher_course，包含教师编号、教师姓名、职称、课程号和任课班级。
CREATE OR REPLACE VIEW v_teacher_course AS
SELECT
    t.teacherno   AS 教师编号,
    t.tname       AS 教师姓名,
    t.prof        AS 职称,
    tc.courseno   AS 课程号,
    tc.classno    AS 任课班级
FROM teacher t
JOIN teach_class tc
  ON t.teacherno = tc.teachno;

4.利用T-SQL语句,完成下列各题。
CREATE OR REPLACE VIEW v_age AS
SELECT studentno, sname, sex, birthday, classno
FROM student;
INSERT INTO v_age
VALUES ('0938211038', '李静', '女', '2018-06-03', '090802');

SELECT * FROM v_age;
SELECT * FROM student;

ALTER VIEW v_age AS
SELECT studentno, sname, sex, birthday, classno
FROM student
WITH CHECK OPTION;

INSERT INTO v_age
VALUES ('0938211039', '李玲玲', '女', '2018-06-03', '090802');

SELECT * FROM v_age;
SELECT * FROM student;

5.通过视图v_teacher_course将教师编号为’t05017’的教师的职称更改为‘副教授’。
UPDATE v_teacher_course
SET 职称 = '副教授'
WHERE 教师编号 = 't05017';

6.利用T-SQL语句删除索引UQ_tname和v_age视图。
DROP VIEW IF EXISTS v_age;
DROP INDEX UQ_tname ON teacher;























