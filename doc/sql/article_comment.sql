SET NAMES utf8;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for article
-- ----------------------------
DROP TABLE IF EXISTS `article`;
CREATE TABLE `article` (
  `article_id` bigint NOT NULL AUTO_INCREMENT COMMENT '文章ID',
  `article_title` varchar(200) NOT NULL COMMENT '文章标题',
  `author` varchar(100) DEFAULT '' COMMENT '作者',
  `article_type` varchar(50) DEFAULT '' COMMENT '文章类型',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `content` text COMMENT '文章内容',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `del_flag` bit(1) DEFAULT b'0' COMMENT '逻辑删除(1:已删除，0:未删除)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` bigint DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`article_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb3 COMMENT='文章表';

-- ----------------------------
-- Records of article
-- ----------------------------
BEGIN;
INSERT INTO `article` (`article_id`, `article_title`, `author`, `article_type`, `status`, `content`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (1, 'Spring Boot入门教程', '张三', '技术', '0', 'Spring Boot是一个开源的Java框架，它简化了Spring应用程序的创建和部署过程。', '入门教程', b'0', '2024-01-01 10:00:00', 1, '2024-01-01 10:00:00', NULL);
INSERT INTO `article` (`article_id`, `article_title`, `author`, `article_type`, `status`, `content`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (2, 'Vue.js实战指南', '李四', '技术', '0', 'Vue.js是一款流行的前端JavaScript框架，用于构建用户界面。', '前端开发', b'0', '2024-01-02 14:30:00', 1, '2024-01-02 14:30:00', NULL);
INSERT INTO `article` (`article_id`, `article_title`, `author`, `article_type`, `status`, `content`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (3, '数据库优化技巧', '王五', '技术', '0', '数据库优化是提高系统性能的重要手段，包括索引优化、查询优化等。', '数据库', b'0', '2024-01-03 09:15:00', 1, '2024-01-03 09:15:00', NULL);
INSERT INTO `article` (`article_id`, `article_title`, `author`, `article_type`, `status`, `content`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (4, '公司年度总结报告', '赵六', '公告', '0', '2023年度公司取得了显著的成绩，感谢全体员工的努力付出。', '年度总结', b'0', '2024-01-05 16:00:00', 1, '2024-01-05 16:00:00', NULL);
INSERT INTO `article` (`article_id`, `article_title`, `author`, `article_type`, `status`, `content`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (5, '新员工入职须知', '人事部', '公告', '1', '欢迎新员工加入公司，请仔细阅读入职须知。', '入职须知', b'0', '2024-01-06 08:00:00', 1, '2024-01-06 08:00:00', NULL);
COMMIT;

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment` (
  `comment_id` bigint NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `content` varchar(1000) NOT NULL COMMENT '评论内容',
  `comment_user` varchar(100) DEFAULT '' COMMENT '评论人',
  `del_flag` bit(1) DEFAULT b'0' COMMENT '逻辑删除(1:已删除，0:未删除)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` bigint DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`comment_id`),
  KEY `idx_article_id` (`article_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb3 COMMENT='评论表';

-- ----------------------------
-- Records of comment
-- ----------------------------
BEGIN;
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `comment_user`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (1, 1, '这篇文章写得很好，对我帮助很大！', '小明', b'0', '2024-01-01 12:00:00', 1, '2024-01-01 12:00:00', NULL);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `comment_user`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (2, 1, '期待更多Spring Boot相关的教程！', '小红', b'0', '2024-01-01 14:30:00', 1, '2024-01-01 14:30:00', NULL);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `comment_user`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (3, 2, 'Vue.js确实很好用，推荐！', '小刚', b'0', '2024-01-02 16:00:00', 1, '2024-01-02 16:00:00', NULL);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `comment_user`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (4, 3, '数据库优化是重点，学习了', '小华', b'0', '2024-01-03 10:00:00', 1, '2024-01-03 10:00:00', NULL);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `comment_user`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (5, 4, '公司发展越来越好！', '小李', b'0', '2024-01-05 17:00:00', 1, '2024-01-05 17:00:00', NULL);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `comment_user`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (6, 1, '感谢分享，已收藏', '小王', b'0', '2024-01-07 09:00:00', 1, '2024-01-07 09:00:00', NULL);
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
