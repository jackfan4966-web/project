/*
 Navicat Premium Data Transfer

 Source Server         : project
 Source Server Type    : MySQL
 Source Server Version : 80040
 Source Host           : localhost:3306
 Source Schema         : springbootdata

 Target Server Type    : MySQL
 Target Server Version : 80040
 File Encoding         : 65001

 Date: 31/12/2024 16:36:36
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for articles
-- ----------------------------
DROP TABLE IF EXISTS `articles`;
CREATE TABLE `articles`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `created` date NULL DEFAULT NULL,
  `modified` date NULL DEFAULT NULL,
  `categories` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `tags` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `thumbnail` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `thumbnailVideo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 90 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of articles
-- ----------------------------
INSERT INTO `articles` VALUES (52, 'vivoY29', 'haohaohao!', '2024-12-27', NULL, 'vivo系列', NULL, '/static/CommunityImageAndVideo/1735290281200_vivoX200宝石蓝.png', '/static/CommunityImageAndVideo/1735290281200_chip.webm', 'anonymousUser');
INSERT INTO `articles` VALUES (83, 'oppX9', '快来买', '2024-12-27', NULL, 'opp系列', NULL, '/static/CommunityImageAndVideo/1735299733669_oppo.jpg', '/static/CommunityImageAndVideo/1735299733669_chip.webm', 'jj');
INSERT INTO `articles` VALUES (84, 'oppX9', '快来买', '2024-12-27', NULL, 'opp系列', NULL, '/static/CommunityImageAndVideo/1735299747490_oppo.jpg', '/static/CommunityImageAndVideo/1735299747490_chip.webm', 'jj');
INSERT INTO `articles` VALUES (85, 'oppX9', '快来买', '2024-12-27', NULL, 'opp系列', NULL, '/static/CommunityImageAndVideo/1735299761781_oppo.jpg', '/static/CommunityImageAndVideo/1735299761781_chip.webm', 'jj');
INSERT INTO `articles` VALUES (86, 'oppX9', '快来买', '2024-12-27', NULL, 'opp系列', NULL, '/static/CommunityImageAndVideo/1735299986521_oppo.jpg', '/static/CommunityImageAndVideo/1735299986521_chip.webm', 'jj');
INSERT INTO `articles` VALUES (87, 'huaweimate9', 'huawei真好', '2024-12-27', NULL, '华为系列', NULL, '/static/CommunityImageAndVideo/1735300092544_荣耀.jpg', '/static/CommunityImageAndVideo/1735300092544_appearance.webm', 'jj');
INSERT INTO `articles` VALUES (88, 'vivox100', 'sfsggd', '2024-12-30', NULL, 'vivo系列', NULL, '/static/CommunityImageAndVideo/1735564665572_1735289125550_vivoX200宝石蓝.png', '/static/CommunityImageAndVideo/1735564665572_1735286617784_appearance.webm', 'jj');
INSERT INTO `articles` VALUES (89, '等候机', '简书', '2024-12-31', NULL, 'vivo系列', NULL, '/static/CommunityImageAndVideo/1735614760001_1734489839829_spring-img1734428297594_wp10466251-interstellar-4k-wallpapers.jpg', '/static/CommunityImageAndVideo/1735614760001_1735283428037_chip.webm', 'jj');

-- ----------------------------
-- Table structure for buyinfo
-- ----------------------------
DROP TABLE IF EXISTS `buyinfo`;
CREATE TABLE `buyinfo`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `colorid` int NULL DEFAULT NULL,
  `typeid` int NULL DEFAULT NULL,
  `preid` int NULL DEFAULT NULL,
  `perid` int NULL DEFAULT NULL,
  `paramid` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_typeid`(`typeid` ASC) USING BTREE,
  INDEX `fk_preid2`(`colorid` ASC) USING BTREE,
  INDEX `fk_preid`(`preid` ASC) USING BTREE,
  INDEX `fk_perid`(`perid` ASC) USING BTREE,
  INDEX `fk_parid`(`paramid` ASC) USING BTREE,
  CONSTRAINT `fk_colorid2` FOREIGN KEY (`colorid`) REFERENCES `phonecolor` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_parid` FOREIGN KEY (`paramid`) REFERENCES `phoneparam` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_perid` FOREIGN KEY (`perid`) REFERENCES `phoneseries` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_preid` FOREIGN KEY (`preid`) REFERENCES `present` (`preid`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_typeid` FOREIGN KEY (`typeid`) REFERENCES `phonetype` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of buyinfo
-- ----------------------------

-- ----------------------------
-- Table structure for diray
-- ----------------------------
DROP TABLE IF EXISTS `diray`;
CREATE TABLE `diray`  (
  `diray_id` int NOT NULL AUTO_INCREMENT,
  `stu_username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `diray_time` datetime NULL DEFAULT NULL,
  `attachment` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`diray_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of diray
-- ----------------------------

-- ----------------------------
-- Table structure for pcategory
-- ----------------------------
DROP TABLE IF EXISTS `pcategory`;
CREATE TABLE `pcategory`  (
  `sid` int NOT NULL,
  `pcategory` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`sid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of pcategory
-- ----------------------------
INSERT INTO `pcategory` VALUES (1, 'vivo系列');
INSERT INTO `pcategory` VALUES (2, 'oppo系列');
INSERT INTO `pcategory` VALUES (3, '小米系列');
INSERT INTO `pcategory` VALUES (4, '华为系列');

-- ----------------------------
-- Table structure for persistent_logins
-- ----------------------------
DROP TABLE IF EXISTS `persistent_logins`;
CREATE TABLE `persistent_logins`  (
  `username` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `series` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `token` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `last_used` timestamp NOT NULL,
  PRIMARY KEY (`series`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of persistent_logins
-- ----------------------------

-- ----------------------------
-- Table structure for phonebuy
-- ----------------------------
DROP TABLE IF EXISTS `phonebuy`;
CREATE TABLE `phonebuy`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `pname` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pimg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pprice` decimal(10, 0) NULL DEFAULT NULL,
  `pnumber` int NULL DEFAULT NULL,
  `pgifts` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pversion` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pcolor` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `buytime` datetime NULL DEFAULT NULL,
  `phone_serisid` int NULL DEFAULT NULL,
  `presentid` int NULL DEFAULT NULL,
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_serisid`(`phone_serisid` ASC) USING BTREE,
  INDEX `fk_presentid`(`presentid` ASC) USING BTREE,
  CONSTRAINT `fk_presentid` FOREIGN KEY (`presentid`) REFERENCES `present` (`preid`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_serisid` FOREIGN KEY (`phone_serisid`) REFERENCES `phoneseries` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of phonebuy
-- ----------------------------
INSERT INTO `phonebuy` VALUES (4, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E7%99%BD%E6%9C%88%E5%85%89.png', 9798, 2, '耳机套餐', '12GB+512GB', '白月光', '2024-12-24 00:00:00', NULL, NULL, 'jj');
INSERT INTO `phonebuy` VALUES (5, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E6%99%A8%E5%A4%9C%E9%BB%91.png', 10258, 2, '22.5w移动电源套餐', '16GB+512GB', '晨夜黑', '2024-12-24 00:00:00', NULL, NULL, 'jj');
INSERT INTO `phonebuy` VALUES (6, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E5%AE%9D%E7%9F%B3%E8%93%9D.png', 11398, 2, '耳机套餐', '16GB+1TB', '宝石蓝', '2024-12-24 00:00:00', NULL, NULL, 'jj');
INSERT INTO `phonebuy` VALUES (7, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E5%AE%9D%E7%9F%B3%E8%93%9D.png', 4899, 1, '耳机套餐', '12GB+512GB', '宝石蓝', '2024-12-24 00:00:00', NULL, NULL, 'jj');
INSERT INTO `phonebuy` VALUES (8, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E6%99%A8%E5%A4%9C%E9%BB%91.png', 9658, 2, '22.5w移动电源套餐', '12GB+512GB', '晨夜黑', '2024-12-24 00:00:00', NULL, NULL, 'jj');
INSERT INTO `phonebuy` VALUES (9, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E5%AE%9D%E7%9F%B3%E8%93%9D.png', 11258, 2, '22.5w移动电源套餐', '16GB+1TB', '宝石蓝', '2024-12-24 00:00:00', NULL, NULL, 'jj');
INSERT INTO `phonebuy` VALUES (10, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E7%99%BD%E6%9C%88%E5%85%89.png', 8998, 2, '耳机套餐', '12GB+256GB', '白月光', '2024-12-24 00:00:00', NULL, NULL, 'jj');
INSERT INTO `phonebuy` VALUES (13, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E7%99%BD%E6%9C%88%E5%85%89.png', 11258, 2, '22.5w移动电源套餐', '16GB+1TB', '白月光', '2024-12-31 00:00:00', NULL, NULL, NULL);
INSERT INTO `phonebuy` VALUES (14, 'vivoX200', 'http://localhost:8080/static/images/vivoX200%E9%92%9B%E8%89%B2.png', 10998, 2, 'WATCH套餐', '16GB+512GB', '钛色', '2024-12-31 00:00:00', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for phonecatelink
-- ----------------------------
DROP TABLE IF EXISTS `phonecatelink`;
CREATE TABLE `phonecatelink`  (
  `id` int NOT NULL,
  `pid` int NULL DEFAULT NULL,
  `pcid` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_p1`(`pid` ASC) USING BTREE,
  INDEX `fk_pc1`(`pcid` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of phonecatelink
-- ----------------------------
INSERT INTO `phonecatelink` VALUES (1, 1, 1);
INSERT INTO `phonecatelink` VALUES (2, 2, 1);
INSERT INTO `phonecatelink` VALUES (3, 3, 1);

-- ----------------------------
-- Table structure for phonecolor
-- ----------------------------
DROP TABLE IF EXISTS `phonecolor`;
CREATE TABLE `phonecolor`  (
  `id` int NOT NULL,
  `color` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `id`(`id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of phonecolor
-- ----------------------------
INSERT INTO `phonecolor` VALUES (1, '青云');
INSERT INTO `phonecolor` VALUES (3, '钛色');
INSERT INTO `phonecolor` VALUES (4, '白月光');
INSERT INTO `phonecolor` VALUES (5, '深空灰');
INSERT INTO `phonecolor` VALUES (6, '极光白');
INSERT INTO `phonecolor` VALUES (7, '曜石黑');
INSERT INTO `phonecolor` VALUES (8, '星河蓝');
INSERT INTO `phonecolor` VALUES (9, '晨夜黑');
INSERT INTO `phonecolor` VALUES (10, '宝石蓝');

-- ----------------------------
-- Table structure for phoneparam
-- ----------------------------
DROP TABLE IF EXISTS `phoneparam`;
CREATE TABLE `phoneparam`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `price` int NULL DEFAULT NULL,
  `protime` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `cpu` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `battery` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `resolution` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `color` int NULL DEFAULT NULL,
  `typstor` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_color`(`color` ASC) USING BTREE,
  INDEX `fk_typestor`(`typstor` ASC) USING BTREE,
  CONSTRAINT `fk_color` FOREIGN KEY (`color`) REFERENCES `phonecolor` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_typestor` FOREIGN KEY (`typstor`) REFERENCES `phonetype` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of phoneparam
-- ----------------------------
INSERT INTO `phoneparam` VALUES (2, 4999, '2024年10月', '天玑 9400', '锂离子电池+5800mAh', '2800 × 1260', 4, 3);
INSERT INTO `phoneparam` VALUES (3, 3999, '2024年5月', '天玑 9300+', '/5A，20V/5A）\r\n锂电池+2550mAh', '2800 × 1260', 1, 1);
INSERT INTO `phoneparam` VALUES (4, 1800, '2016年4月', '四核1.2GHz 64位处理器', '2000mAh', '1280 × 720', 7, 9);
INSERT INTO `phoneparam` VALUES (5, 1600, '2015年10月', '高通骁龙处理器', '2260mAh', '1280 × 720', 6, 10);
INSERT INTO `phoneparam` VALUES (6, 2299, '2021年11月', '天玑810', '4100mAh', '2408x1080', 8, 11);
INSERT INTO `phoneparam` VALUES (7, 5499, '2024年10月', '天玑 9400', '锂离子电池+5800mAh', '2800 × 1260', 3, 4);
INSERT INTO `phoneparam` VALUES (8, 4699, '2024年10月', '天玑 9400', '锂离子电池+5800mAh', '2800 × 1260', 4, 3);

-- ----------------------------
-- Table structure for phoneseries
-- ----------------------------
DROP TABLE IF EXISTS `phoneseries`;
CREATE TABLE `phoneseries`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `sname` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `sid` int NULL DEFAULT NULL,
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `psid` int NULL DEFAULT NULL,
  `paraid` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_pcid2`(`sid` ASC) USING BTREE,
  INDEX `fk_psid1`(`psid` ASC) USING BTREE,
  INDEX `fk_paraid1`(`paraid` ASC) USING BTREE,
  CONSTRAINT `fk_paraid1` FOREIGN KEY (`paraid`) REFERENCES `phoneparam` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_pcid2` FOREIGN KEY (`sid`) REFERENCES `pcategory` (`sid`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_psid1` FOREIGN KEY (`psid`) REFERENCES `storage` (`psid`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of phoneseries
-- ----------------------------
INSERT INTO `phoneseries` VALUES (5, NULL, 'oppX7', NULL, NULL, NULL, NULL);
INSERT INTO `phoneseries` VALUES (6, NULL, 'oppoA59', NULL, NULL, NULL, NULL);
INSERT INTO `phoneseries` VALUES (7, NULL, 'xiaomaiA4', NULL, NULL, NULL, NULL);
INSERT INTO `phoneseries` VALUES (8, NULL, 'xiaomaiB5', NULL, NULL, NULL, NULL);
INSERT INTO `phoneseries` VALUES (9, NULL, 'HuaWeiMate9', NULL, NULL, NULL, NULL);
INSERT INTO `phoneseries` VALUES (10, NULL, 'HuaWei_荣耀', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for phoneshop
-- ----------------------------
DROP TABLE IF EXISTS `phoneshop`;
CREATE TABLE `phoneshop`  (
  `shopid` int NOT NULL AUTO_INCREMENT,
  `pimg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pversion` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pcolor` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pnumber` int NULL DEFAULT NULL,
  `pprice` decimal(50, 2) NULL DEFAULT NULL,
  `pgifts` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pname` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`shopid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 39 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of phoneshop
-- ----------------------------
INSERT INTO `phoneshop` VALUES (37, 'http://localhost:8080/static/images/vivoX200%E5%AE%9D%E7%9F%B3%E8%93%9D.png', '12GB+256GB', '宝石蓝', 1, 4299.00, '官方标配', 'vivoX200');
INSERT INTO `phoneshop` VALUES (38, 'http://localhost:8080/static/images/vivoX200%E5%AE%9D%E7%9F%B3%E8%93%9D.png', NULL, NULL, 1, 4299.00, NULL, NULL);

-- ----------------------------
-- Table structure for phonetype
-- ----------------------------
DROP TABLE IF EXISTS `phonetype`;
CREATE TABLE `phonetype`  (
  `id` int NOT NULL,
  `typestor` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of phonetype
-- ----------------------------
INSERT INTO `phonetype` VALUES (1, '12GB+256GB');
INSERT INTO `phonetype` VALUES (2, '12GB+512GB');
INSERT INTO `phonetype` VALUES (3, '16GB+512GB');
INSERT INTO `phonetype` VALUES (4, '16GB+1TB');
INSERT INTO `phonetype` VALUES (5, '24GB+256GB');
INSERT INTO `phonetype` VALUES (6, '24GB+512GB');
INSERT INTO `phonetype` VALUES (7, '32GB+256GB');
INSERT INTO `phonetype` VALUES (8, '32GB+512GB');
INSERT INTO `phonetype` VALUES (9, '4GB+128GB');
INSERT INTO `phonetype` VALUES (10, '2GB+64G');
INSERT INTO `phonetype` VALUES (11, '8GB+256G');

-- ----------------------------
-- Table structure for present
-- ----------------------------
DROP TABLE IF EXISTS `present`;
CREATE TABLE `present`  (
  `preid` int NOT NULL AUTO_INCREMENT,
  `present` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`preid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of present
-- ----------------------------
INSERT INTO `present` VALUES (1, '官方标配');
INSERT INTO `present` VALUES (2, '22.5w移动电源套餐');
INSERT INTO `present` VALUES (3, 'WATCH套餐');
INSERT INTO `present` VALUES (4, '耳机套餐');

-- ----------------------------
-- Table structure for storage
-- ----------------------------
DROP TABLE IF EXISTS `storage`;
CREATE TABLE `storage`  (
  `psid` int NOT NULL AUTO_INCREMENT,
  `storage` int NULL DEFAULT NULL,
  `perid` int NULL DEFAULT NULL,
  PRIMARY KEY (`psid`) USING BTREE,
  INDEX `fk_pesid`(`perid` ASC) USING BTREE,
  CONSTRAINT `fk_pesid` FOREIGN KEY (`perid`) REFERENCES `phoneseries` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of storage
-- ----------------------------

-- ----------------------------
-- Table structure for t_article
-- ----------------------------
DROP TABLE IF EXISTS `t_article`;
CREATE TABLE `t_article`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '文章id',
  `title` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '文章标题',
  `content` longtext CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '文章内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_article
-- ----------------------------
INSERT INTO `t_article` VALUES (1, 'Spring Boot基础入门', '从入门到精通讲解...');
INSERT INTO `t_article` VALUES (2, 'Spring Cloud基础入门', '从入门到精通讲解...');

-- ----------------------------
-- Table structure for t_authority
-- ----------------------------
DROP TABLE IF EXISTS `t_authority`;
CREATE TABLE `t_authority`  (
  `aid` int NOT NULL AUTO_INCREMENT,
  `authority` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`aid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_authority
-- ----------------------------
INSERT INTO `t_authority` VALUES (1, 'ROLE_common');
INSERT INTO `t_authority` VALUES (2, 'ROLE_admin');

-- ----------------------------
-- Table structure for t_comment
-- ----------------------------
DROP TABLE IF EXISTS `t_comment`;
CREATE TABLE `t_comment`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '评论id',
  `content` longtext CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '评论内容',
  `author` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '评论作者',
  `a_id` int NULL DEFAULT NULL COMMENT '关联的文章id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_comment
-- ----------------------------
INSERT INTO `t_comment` VALUES (1, '很全、很详细', '狂奔的蜗牛', 1);
INSERT INTO `t_comment` VALUES (2, '赞一个', 'tom', 1);
INSERT INTO `t_comment` VALUES (3, '很详细', 'kitty', 1);
INSERT INTO `t_comment` VALUES (4, '很好，非常详细', '张三', 1);
INSERT INTO `t_comment` VALUES (5, '很不错', '张杨', 2);

-- ----------------------------
-- Table structure for t_user
-- ----------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user`  (
  `uid` int NOT NULL AUTO_INCREMENT,
  `username` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `email` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `created` date NOT NULL,
  `valid` tinyint(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`uid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 36 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO `t_user` VALUES (1, 'jj', '$2a$06$82m5PDhNX.1/1CgNk4BB7eNxS7yoHSL.zusoj8zugNgk1AyiK/i9K', 'jj@abc.com', '2024-12-15', 1);
INSERT INTO `t_user` VALUES (2, 'admin', '$2a$06$6EdE7JsKWXEFBcbmNORxWOjY5l93qAKzmUmc7YI7Y4EpHCqE2ZQUO', 'admin@admin.com', '2024-12-16', 1);
INSERT INTO `t_user` VALUES (3, 'fql', '$2a$06$xdnHtmzkpylluTuk6YKkCujIo5ZBIxlC.4b.n/DLsMhufjP8ubAT2', 'ql@123.com', '2024-12-16', 1);
INSERT INTO `t_user` VALUES (4, 'ycx', '$2a$06$eUeVzNFHutIZ3yP3ypMYfOy1nBgJm8jPpMiwmwykZWKsGsVrzLqYa', 'ycx@com.cn', '2024-12-16', 1);
INSERT INTO `t_user` VALUES (24, 'ljx', '$2a$06$Io/XLTnttCSJuLn/t6i97.N9qkYTtTujMdG4AupsvBz0LqH3bj.7i', 'ljx@cc.cn', '2024-12-16', 1);
INSERT INTO `t_user` VALUES (26, 'ggg', '$2a$06$78e6NITsgXbWMjYFkokzHuIGu8qbp1D8IKq9QzAbabwLXptJCQqcu', 'gg@aa.com', '2024-12-16', 1);
INSERT INTO `t_user` VALUES (35, 'wrmz', '$2a$06$.99JFX5SawN//1vxg7GMg.X6HVGlC8DBl0Aj/1Tir54sKVEzjkafO', 'wang@com.cn', '2024-12-16', 1);

-- ----------------------------
-- Table structure for t_user_authority
-- ----------------------------
DROP TABLE IF EXISTS `t_user_authority`;
CREATE TABLE `t_user_authority`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `uid` int NULL DEFAULT NULL,
  `aid` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_id1`(`uid` ASC) USING BTREE,
  INDEX `fk_id2`(`aid` ASC) USING BTREE,
  CONSTRAINT `fk_id1` FOREIGN KEY (`uid`) REFERENCES `t_user` (`uid`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_id2` FOREIGN KEY (`aid`) REFERENCES `t_authority` (`aid`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_user_authority
-- ----------------------------
INSERT INTO `t_user_authority` VALUES (1, 1, 1);
INSERT INTO `t_user_authority` VALUES (2, 2, 2);
INSERT INTO `t_user_authority` VALUES (8, 24, 1);
INSERT INTO `t_user_authority` VALUES (10, 26, 1);
INSERT INTO `t_user_authority` VALUES (19, 35, 1);

SET FOREIGN_KEY_CHECKS = 1;
