SET NAMES utf8;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `sys_article`;
CREATE TABLE `sys_article` (
  `article_id` bigint NOT NULL AUTO_INCREMENT COMMENT '文章主键',
  `title` varchar(255) DEFAULT '' COMMENT '文章标题',
  `author` varchar(100) DEFAULT '' COMMENT '作者',
  `type` char(1) DEFAULT '1' COMMENT '文章类型（1技术 2生活 3其他）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `content` longtext COMMENT '文章内容',
  `del_flag` bit(1) DEFAULT b'0' COMMENT '逻辑删除(1:已删除，0:未删除)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` bigint DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`article_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb3 COMMENT='文章表';

BEGIN;
INSERT INTO `sys_article` (`article_id`, `title`, `author`, `type`, `status`, `content`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (1, 'Vue.js基础教程', '张三', '1', '0', 'Vue.js是一套用于构建用户界面的渐进式框架...', b'0', '2026-01-01 10:00:00', 1, '2026-01-01 10:00:00', NULL);
INSERT INTO `sys_article` (`article_id`, `title`, `author`, `type`, `status`, `content`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (2, 'Spring Boot入门', '李四', '1', '0', 'Spring Boot让Spring应用开发变得更简单...', b'0', '2026-01-05 14:30:00', 1, '2026-01-05 14:30:00', NULL);
INSERT INTO `sys_article` (`article_id`, `title`, `author`, `type`, `status`, `content`, `del_flag`, `create_time`, `create_user`, `update_time`, `update_user`) VALUES (3, '我的旅行日记', '王五', '2', '1', '今天去了美丽的西湖，风景如画...', b'0', '2026-01-10 09:15:00', 1, '2026-01-10 09:15:00', NULL);
COMMIT;

DROP TABLE IF EXISTS `sys_comment`;
CREATE TABLE `sys_comment` (
  `comment_id` bigint NOT NULL AUTO_INCREMENT COMMENT '评论主键',
  `article_id` bigint DEFAULT NULL COMMENT '文章ID',
  `commenter` varchar(100) DEFAULT '' COMMENT '评论人',
  `content` varchar(500) DEFAULT '' COMMENT '评论内容',
  `del_flag` bit(1) DEFAULT b'0' COMMENT '逻辑删除(1:已删除，0:未删除)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`comment_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb3 COMMENT='评论表';

BEGIN;
INSERT INTO `sys_comment` (`comment_id`, `article_id`, `commenter`, `content`, `del_flag`, `create_time`, `create_user`) VALUES (1, 1, '用户A', '写得很详细，对我帮助很大！', b'0', '2026-01-02 08:00:00', NULL);
INSERT INTO `sys_comment` (`comment_id`, `article_id`, `commenter`, `content`, `del_flag`, `create_time`, `create_user`) VALUES (2, 1, '用户B', '期待更多Vue.js相关教程！', b'0', '2026-01-03 16:20:00', NULL);
INSERT INTO `sys_comment` (`comment_id`, `article_id`, `commenter`, `content`, `del_flag`, `create_time`, `create_user`) VALUES (3, 2, '用户C', 'Spring Boot确实简化了很多配置。', b'0', '2026-01-06 11:45:00', NULL);
INSERT INTO `sys_comment` (`comment_id`, `article_id`, `commenter`, `content`, `del_flag`, `create_time`, `create_user`) VALUES (4, 3, '用户D', '西湖景色真美，我也想去！', b'0', '2026-01-11 15:30:00', NULL);
COMMIT;

INSERT INTO `sys_dict_type` (`dict_id`, `dict_name`, `dict_type`, `status`, `create_time`, `remark`) VALUES (NULL, '文章类型', 'sys_article_type', '0', NOW(), '文章类型列表');
INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_time`, `remark`) VALUES (NULL, 1, '技术', '1', 'sys_article_type', '', 'primary', 'N', '0', NOW(), '');
INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_time`, `remark`) VALUES (NULL, 2, '生活', '2', 'sys_article_type', '', 'success', 'N', '0', NOW(), '');
INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_time`, `remark`) VALUES (NULL, 3, '其他', '3', 'sys_article_type', '', 'info', 'N', '0', NOW(), '');

INSERT INTO `sys_dict_type` (`dict_id`, `dict_name`, `dict_type`, `status`, `create_time`, `remark`) VALUES (NULL, '文章状态', 'sys_article_status', '0', NOW(), '文章状态列表');
INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_time`, `remark`) VALUES (NULL, 1, '正常', '0', 'sys_article_status', '', 'primary', 'Y', '0', NOW(), '');
INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_time`, `remark`) VALUES (NULL, 2, '停用', '1', 'sys_article_status', '', 'danger', 'N', '0', NOW(), '');

SET FOREIGN_KEY_CHECKS = 1;
