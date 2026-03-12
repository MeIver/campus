SET NAMES utf8;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for article
-- ----------------------------
DROP TABLE IF EXISTS `article`;
CREATE TABLE `article` (
  `article_id` bigint NOT NULL AUTO_INCREMENT COMMENT '文章主键',
  `title` varchar(100) NOT NULL COMMENT '文章标题',
  `summary` varchar(500) DEFAULT NULL COMMENT '文章摘要',
  `content` longtext COMMENT '文章内容',
  `type` char(1) DEFAULT '0' COMMENT '文章类型（0普通文章 1通知公告 2新闻动态）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0草稿 1已发布 2已下架）',
  `author` varchar(50) DEFAULT NULL COMMENT '作者',
  `view_count` bigint DEFAULT '0' COMMENT '阅读数',
  `like_count` bigint DEFAULT '0' COMMENT '点赞数',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `del_flag` int DEFAULT '0' COMMENT '逻辑删除(1:已删除，0:未删除)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` bigint DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`article_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3 COMMENT='文章表';

-- ----------------------------
-- Records of article
-- ----------------------------
BEGIN;
INSERT INTO `article` (`article_id`, `title`, `summary`, `content`, `type`, `status`, `author`, `view_count`, `like_count`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (1, '欢迎使用Campus后台管理系统', '这是一篇示例文章，介绍Campus后台管理系统的基本功能。', '<p>Campus后台管理系统是一个基于Spring Boot和Vue.js开发的高效管理平台。</p><p>系统功能包括：</p><ul><li>用户管理</li><li>角色管理</li><li>菜单管理</li><li>文章管理</li><li>评论管理</li></ul>', '1', '1', '管理员', 100, 10, '示例文章', 0, '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1);
INSERT INTO `article` (`article_id`, `title`, `summary`, `content`, `type`, `status`, `author`, `view_count`, `like_count`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (2, '系统更新公告', '本次更新新增了文章管理和评论管理功能。', '<p>尊敬的各位用户：</p><p>我们很高兴地宣布，系统已完成最新版本的更新。本次更新主要包含以下内容：</p><ol><li>新增文章管理功能，支持文章的增删改查</li><li>新增评论管理功能，支持评论的查看和删除</li><li>优化了系统性能</li><li>修复了已知问题</li></ol><p>感谢您的支持！</p>', '1', '1', '系统管理员', 50, 5, '公告', 0, '2024-01-16 14:30:00', 1, '2024-01-16 14:30:00', 1);
INSERT INTO `article` (`article_id`, `title`, `summary`, `content`, `type`, `status`, `author`, `view_count`, `like_count`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (3, '技术分享：Spring Boot最佳实践', '分享Spring Boot开发中的一些最佳实践经验。', '<p>Spring Boot是目前最流行的Java开发框架之一。以下是一些最佳实践：</p><h3>1. 项目结构</h3><p>合理的项目结构可以提高代码的可维护性。</p><h3>2. 配置管理</h3><p>使用application.yml进行配置管理。</p><h3>3. 数据库访问</h3><p>使用MyBatis-Plus简化数据库操作。</p>', '0', '1', '张三', 80, 15, '技术文章', 0, '2024-01-17 09:00:00', 2, '2024-01-17 09:00:00', 2);
COMMIT;

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment` (
  `comment_id` bigint NOT NULL AUTO_INCREMENT COMMENT '评论主键',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `content` varchar(500) NOT NULL COMMENT '评论内容',
  `commenter_name` varchar(50) DEFAULT NULL COMMENT '评论者名称',
  `commenter_email` varchar(100) DEFAULT NULL COMMENT '评论者邮箱',
  `parent_id` bigint DEFAULT NULL COMMENT '父评论ID（用于回复）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1已删除）',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `del_flag` int DEFAULT '0' COMMENT '逻辑删除(1:已删除，0:未删除)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` bigint DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`comment_id`),
  KEY `idx_article_id` (`article_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3 COMMENT='评论表';

-- ----------------------------
-- Records of comment
-- ----------------------------
BEGIN;
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `commenter_name`, `commenter_email`, `parent_id`, `status`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (1, 1, '系统很好用，界面简洁清晰！', '李四', 'lisi@example.com', NULL, '0', NULL, 0, '2024-01-15 11:00:00', 2, '2024-01-15 11:00:00', 2);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `commenter_name`, `commenter_email`, `parent_id`, `status`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (2, 1, '期待更多功能的更新。', '王五', 'wangwu@example.com', NULL, '0', NULL, 0, '2024-01-15 12:30:00', 3, '2024-01-15 12:30:00', 3);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `commenter_name`, `commenter_email`, `parent_id`, `status`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (3, 2, '新功能很实用，感谢开发团队！', '赵六', 'zhaoliu@example.com', NULL, '0', NULL, 0, '2024-01-16 15:00:00', 4, '2024-01-16 15:00:00', 4);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `commenter_name`, `commenter_email`, `parent_id`, `status`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (4, 3, '写得很详细，学到了很多。', '钱七', 'qianqi@example.com', NULL, '0', NULL, 0, '2024-01-17 10:00:00', 5, '2024-01-17 10:00:00', 5);
INSERT INTO `comment` (`comment_id`, `article_id`, `content`, `commenter_name`, `commenter_email`, `parent_id`, `status`, `remark`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (5, 3, 'MyBatis-Plus确实很方便。', '孙八', 'sunba@example.com', NULL, '0', NULL, 0, '2024-01-17 11:30:00', 6, '2024-01-17 11:30:00', 6);
COMMIT;

-- ----------------------------
-- 菜单：内容管理目录
-- ----------------------------
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `remark`, `del_flag`, `create_time`, `update_user`, `update_time`, `create_user`) VALUES 
(2000, '内容管理', 0, 4, 'content', NULL, '', 1, 0, 'M', '0', '0', '', 'code', '内容管理目录', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1);

-- ----------------------------
-- 菜单：文章管理
-- ----------------------------
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `remark`, `del_flag`, `create_time`, `update_user`, `update_time`, `create_user`) VALUES 
(2001, '文章管理', 2000, 1, 'article', 'content/article/index', '', 1, 0, 'C', '0', '0', 'content:article:list', 'code', '文章管理菜单', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1);

-- ----------------------------
-- 菜单：评论管理
-- ----------------------------
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `remark`, `del_flag`, `create_time`, `update_user`, `update_time`, `create_user`) VALUES 
(2002, '评论管理', 2000, 2, 'comment', 'content/comment/index', '', 1, 0, 'C', '0', '0', 'content:comment:list', 'code', '评论管理菜单', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1);

-- ----------------------------
-- 菜单按钮权限：文章管理
-- ----------------------------
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `remark`, `del_flag`, `create_time`, `update_user`, `update_time`, `create_user`) VALUES 
(2100, '文章查询', 2001, 1, '', '', '', 1, 0, 'F', '0', '0', 'content:article:query', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1),
(2101, '文章新增', 2001, 2, '', '', '', 1, 0, 'F', '0', '0', 'content:article:add', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1),
(2102, '文章修改', 2001, 3, '', '', '', 1, 0, 'F', '0', '0', 'content:article:edit', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1),
(2103, '文章删除', 2001, 4, '', '', '', 1, 0, 'F', '0', '0', 'content:article:remove', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1);

-- ----------------------------
-- 菜单按钮权限：评论管理
-- ----------------------------
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `remark`, `del_flag`, `create_time`, `update_user`, `update_time`, `create_user`) VALUES 
(2200, '评论查询', 2002, 1, '', '', '', 1, 0, 'F', '0', '0', 'content:comment:query', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1),
(2201, '评论新增', 2002, 2, '', '', '', 1, 0, 'F', '0', '0', 'content:comment:add', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1),
(2202, '评论修改', 2002, 3, '', '', '', 1, 0, 'F', '0', '0', 'content:comment:edit', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1),
(2203, '评论删除', 2002, 4, '', '', '', 1, 0, 'F', '0', '0', 'content:comment:remove', '#', '', b'0', '2024-01-15 10:00:00', 1, '2024-01-15 10:00:00', 1);

SET FOREIGN_KEY_CHECKS = 1;
