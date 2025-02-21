/*
 Navicat Premium Dump SQL

 Source Server         : local.mysql8
 Source Server Type    : MySQL
 Source Server Version : 80402 (8.4.2)
 Source Host           : localhost:3306
 Source Schema         : scaffold

 Target Server Type    : MySQL
 Target Server Version : 80402 (8.4.2)
 File Encoding         : 65001

 Date: 21/02/2025 11:31:56
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `id` bigint NOT NULL,
  `created_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `created_time` datetime NULL DEFAULT NULL,
  `deleted` int NOT NULL,
  `updated_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `updated_time` datetime NULL DEFAULT NULL,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `parent_id` bigint NOT NULL,
  `sort` int NULL DEFAULT NULL,
  `state` int NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (514290564007591936, 'admin', '2023-04-02 21:27:58', 0, 'admin', '2023-04-02 21:34:16', '公司', 0, 0, 1);
INSERT INTO `sys_dept` VALUES (515187594628300800, 'admin', '2023-04-05 08:52:26', 0, 'admin', '2023-04-05 08:52:26', '销售部', 514290564007591936, 0, 1);

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` bigint NOT NULL,
  `created_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `created_time` datetime NULL DEFAULT NULL,
  `deleted` int NOT NULL,
  `updated_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `updated_time` datetime NULL DEFAULT NULL,
  `cache` int NULL DEFAULT NULL,
  `component` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `hide` int NULL DEFAULT NULL,
  `icon` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_embedded` int NULL DEFAULT NULL,
  `is_external_links` int NULL DEFAULT NULL,
  `is_fixed` int NULL DEFAULT NULL,
  `link` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `parent_id` bigint NOT NULL,
  `redirect` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `router_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `router_path` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `sort` int NULL DEFAULT NULL,
  `type` int NULL DEFAULT NULL,
  `permission` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, 'admin', '2023-03-31 21:47:01', 0, 'admin', '2023-04-01 21:59:30', 1, 'system/menu/index', 0, 'iconfont icon-quanjushezhi_o', 0, 0, 0, '', '系统设置', 0, '/system/menu', 'system', '/system', 10, 1, 'system');
INSERT INTO `sys_menu` VALUES (2, 'admin', '2023-03-31 21:53:42', 0, 'admin', '2023-04-05 19:03:33', 1, 'system/menu/index', 0, 'iconfont icon-caidan', 0, 0, 0, '', '菜单管理', 1, '', 'menu', '/system/menu', 10, 1, 'menu:list');
INSERT INTO `sys_menu` VALUES (514282732570935296, 'admin', '2023-04-02 20:56:50', 0, 'admin', '2023-04-02 20:56:50', 1, 'system/dept/index', 0, 'iconfont icon-shuxingtu', 0, 0, 0, '', '部门管理', 1, '', 'dept', '/system/dept', 2, 1, 'dept:list');
INSERT INTO `sys_menu` VALUES (514299372155043840, 'admin', '2023-04-02 22:02:58', 0, 'admin', '2023-04-02 22:02:58', 1, 'system/user/index', 0, 'iconfont icon-gerenzhongxin', 0, 0, 0, '', '用户管理', 1, '', 'user', '/system/user', 1, 1, 'user:list');
INSERT INTO `sys_menu` VALUES (515341602366029824, 'admin', '2023-04-05 19:04:25', 0, 'admin', '2023-04-05 19:04:25', 1, 'system/role/index', 0, 'iconfont icon-juxingkaobei', 0, 0, 0, '', '角色管理', 1, '', 'role', '/system/role', 3, 1, 'role:list');
INSERT INTO `sys_menu` VALUES (516088948083396608, 'admin', '2023-04-07 20:34:06', 0, 'admin', '2023-04-07 20:34:06', 1, '', 0, '', 0, 0, 0, '', '新增用户', 514299372155043840, '', '', '', 1, 2, 'user:add');
INSERT INTO `sys_menu` VALUES (516091172142452736, 'admin', '2023-04-07 20:42:56', 0, 'admin', '2023-04-07 20:42:56', 1, '', 0, '', 0, 0, 0, '', '修改用户', 514299372155043840, '', '', '', 2, 2, 'user:edit');
INSERT INTO `sys_menu` VALUES (516091243470786560, 'admin', '2023-04-07 20:43:13', 0, 'admin', '2023-04-07 20:43:20', 1, '', 0, '', 0, 0, 0, '', '用户详情', 514299372155043840, '', '', '', 3, 2, 'user:detail');
INSERT INTO `sys_menu` VALUES (516091365021716480, 'admin', '2023-04-07 20:43:42', 0, 'admin', '2023-04-07 20:43:42', 1, '', 0, '', 0, 0, 0, '', '删除用户', 514299372155043840, '', '', '', 4, 2, 'user:delete');
INSERT INTO `sys_menu` VALUES (516091452657504256, 'admin', '2023-04-07 20:44:03', 0, 'admin', '2023-04-07 20:44:03', 1, '', 0, '', 0, 0, 0, '', '新增部门', 514282732570935296, '', '', '', 1, 2, 'dept:add');
INSERT INTO `sys_menu` VALUES (516091539131469824, 'admin', '2023-04-07 20:44:24', 0, 'admin', '2023-04-07 20:44:24', 1, '', 0, '', 0, 0, 0, '', '修改部门', 514282732570935296, '', '', '', 2, 2, 'dept:edit');
INSERT INTO `sys_menu` VALUES (516091623567003648, 'admin', '2023-04-07 20:44:44', 0, 'admin', '2023-04-07 20:44:44', 1, '', 0, '', 0, 0, 0, '', '删除部门', 514282732570935296, '', '', '', 3, 2, 'dept:delete');
INSERT INTO `sys_menu` VALUES (516091673533747200, 'admin', '2023-04-07 20:44:56', 0, 'admin', '2023-04-07 20:44:56', 1, '', 0, '', 0, 0, 0, '', '部门详情', 514282732570935296, '', '', '', 4, 2, 'dept:detail');
INSERT INTO `sys_menu` VALUES (516091747751956480, 'admin', '2023-04-07 20:45:13', 0, 'admin', '2023-04-07 20:45:13', 1, '', 0, '', 0, 0, 0, '', '新增角色', 515341602366029824, '', '', '', 1, 2, 'role:add');
INSERT INTO `sys_menu` VALUES (516091802231771136, 'admin', '2023-04-07 20:45:26', 0, 'admin', '2023-04-07 20:45:26', 1, '', 0, '', 0, 0, 0, '', '修改角色', 515341602366029824, '', '', '', 2, 2, 'role:edit');
INSERT INTO `sys_menu` VALUES (516091892237340672, 'admin', '2023-04-07 20:45:48', 0, 'admin', '2023-04-07 20:45:48', 1, '', 0, '', 0, 0, 0, '', '删除角色', 515341602366029824, '', '', '', 3, 2, 'role:delete');
INSERT INTO `sys_menu` VALUES (516091957823672320, 'admin', '2023-04-07 20:46:03', 0, 'admin', '2023-04-07 20:46:03', 1, '', 0, '', 0, 0, 0, '', '角色详情', 515341602366029824, '', '', '', 4, 2, 'role:detail');
INSERT INTO `sys_menu` VALUES (516092005378691072, 'admin', '2023-04-07 20:46:15', 0, 'admin', '2023-04-07 20:46:15', 1, '', 0, '', 0, 0, 0, '', '新增菜单', 2, '', '', '', 1, 2, 'menu:add');
INSERT INTO `sys_menu` VALUES (516092144147238912, 'admin', '2023-04-07 20:46:48', 0, 'admin', '2023-04-07 20:46:48', 1, '', 0, '', 0, 0, 0, '', '修改菜单', 2, '', '', '', 2, 2, 'menu:edit');
INSERT INTO `sys_menu` VALUES (516092216045998080, 'admin', '2023-04-07 20:47:05', 0, 'admin', '2023-04-07 20:47:05', 1, '', 0, '', 0, 0, 0, '', '删除菜单', 2, '', '', '', 3, 2, 'menu:delete');
INSERT INTO `sys_menu` VALUES (516092295687442432, 'admin', '2023-04-07 20:47:24', 0, 'admin', '2023-04-07 20:47:24', 1, '', 0, '', 0, 0, 0, '', '菜单详情', 2, '', '', '', 4, 2, 'menu:detail');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` bigint NOT NULL,
  `created_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `created_time` datetime NULL DEFAULT NULL,
  `deleted` int NOT NULL,
  `updated_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `updated_time` datetime NULL DEFAULT NULL,
  `disabled` int NULL DEFAULT NULL,
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `state` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, 'admin', '2023-04-05 20:16:18', 0, 'admin', '2023-04-05 20:18:02', 1, '超级管理员', 'satan', NULL);
INSERT INTO `sys_role` VALUES (515366019297050624, 'admin', '2023-04-05 20:41:26', 0, 'admin', '2023-04-07 20:56:53', 1, '普通用户', 'aaa', NULL);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint NOT NULL,
  `menu_id` bigint NOT NULL,
  INDEX `fkf3mud4qoc7ayew8nml4plkevo`(`menu_id` ASC) USING BTREE,
  INDEX `fkkeitxsgxwayackgqllio4ohn5`(`role_id` ASC) USING BTREE,
  CONSTRAINT `fkf3mud4qoc7ayew8nml4plkevo` FOREIGN KEY (`menu_id`) REFERENCES `sys_menu` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fkkeitxsgxwayackgqllio4ohn5` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (515366019297050624, 516088948083396608);
INSERT INTO `sys_role_menu` VALUES (515366019297050624, 516091172142452736);
INSERT INTO `sys_role_menu` VALUES (515366019297050624, 516091243470786560);
INSERT INTO `sys_role_menu` VALUES (515366019297050624, 516091365021716480);
INSERT INTO `sys_role_menu` VALUES (515366019297050624, 516091452657504256);
INSERT INTO `sys_role_menu` VALUES (515366019297050624, 516091539131469824);
INSERT INTO `sys_role_menu` VALUES (515366019297050624, 516091623567003648);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL,
  `created_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `created_time` datetime NULL DEFAULT NULL,
  `deleted` int NOT NULL,
  `updated_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `updated_time` datetime NULL DEFAULT NULL,
  `gender` int NULL DEFAULT NULL,
  `nick_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `state` int NOT NULL,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `open_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `dept_id` bigint NULL DEFAULT NULL,
  `referrer_id` bigint NULL DEFAULT NULL,
  `user_type` int NULL DEFAULT NULL,
  `head_portrait` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_cb0fsvip6qow952a07et2k9xv`(`user_name` ASC) USING BTREE,
  INDEX `fkb3pkx0wbo6o8i8lj0gxr37v1n`(`dept_id` ASC) USING BTREE,
  CONSTRAINT `fkb3pkx0wbo6o8i8lj0gxr37v1n` FOREIGN KEY (`dept_id`) REFERENCES `sys_dept` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '2023-03-30 21:53:51', 0, 'admin', '2023-04-05 21:31:13', 1, 'admin', '$2a$10$JXRSk1.ujPINDEdPeK9r8esmth/Uft6ZSFm0iRhodOVoPQrq/WiTO', '18078359509', 1, 'admin', NULL, 514290564007591936, NULL, 0, NULL, NULL);
INSERT INTO `sys_user` VALUES (514666059937218560, 'admin', '2023-04-03 22:20:03', 0, 'admin', '2023-04-05 22:29:49', 1, 'test', '$2a$10$JXRSk1.ujPINDEdPeK9r8esmth/Uft6ZSFm0iRhodOVoPQrq/WiTO', '18033339999', 1, 'test', NULL, 515187594628300800, NULL, 0, NULL, NULL);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL,
  `role_id` bigint NOT NULL,
  INDEX `fkb40xxfch70f5qnyfw8yme1n1s`(`user_id` ASC) USING BTREE,
  INDEX `fkhh52n8vd4ny9ff4x9fb8v65qx`(`role_id` ASC) USING BTREE,
  CONSTRAINT `fkb40xxfch70f5qnyfw8yme1n1s` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fkhh52n8vd4ny9ff4x9fb8v65qx` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (514666059937218560, 515366019297050624);

SET FOREIGN_KEY_CHECKS = 1;
