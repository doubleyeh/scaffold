/*
 Navicat Premium Data Transfer

 Source Server         : local.pg
 Source Server Type    : PostgreSQL
 Source Server Version : 140002
 Source Host           : localhost:5432
 Source Catalog        : scaffold
 Source Schema         : public

 Target Server Type    : PostgreSQL
 Target Server Version : 140002
 File Encoding         : 65001

 Date: 02/02/2024 08:58:16
*/


-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_dept";
CREATE TABLE "public"."sys_dept" (
  "id" int8 NOT NULL,
  "created_by" varchar(64) COLLATE "pg_catalog"."default",
  "created_time" timestamp(6),
  "deleted" int4 NOT NULL,
  "updated_by" varchar(64) COLLATE "pg_catalog"."default",
  "updated_time" timestamp(6),
  "name" varchar(50) COLLATE "pg_catalog"."default",
  "parent_id" int8 NOT NULL,
  "sort" int4,
  "state" bool NOT NULL
)
;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO "public"."sys_dept" VALUES (514290564007591936, 'admin', '2023-04-02 21:27:57.607', 0, 'admin', '2023-04-02 21:34:16.319', '公司', 0, 0, 't');
INSERT INTO "public"."sys_dept" VALUES (515187594628300800, 'admin', '2023-04-05 08:52:26.375', 0, 'admin', '2023-04-05 08:52:26.375', '销售部', 514290564007591936, 0, 't');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_menu";
CREATE TABLE "public"."sys_menu" (
  "id" int8 NOT NULL,
  "created_by" varchar(64) COLLATE "pg_catalog"."default",
  "created_time" timestamp(6),
  "deleted" int4 NOT NULL,
  "updated_by" varchar(64) COLLATE "pg_catalog"."default",
  "updated_time" timestamp(6),
  "cache" bool,
  "component" varchar(64) COLLATE "pg_catalog"."default",
  "hide" bool,
  "icon" varchar(200) COLLATE "pg_catalog"."default",
  "is_embedded" bool,
  "is_external_links" bool,
  "is_fixed" bool,
  "link" varchar(255) COLLATE "pg_catalog"."default",
  "name" varchar(20) COLLATE "pg_catalog"."default",
  "parent_id" int8 NOT NULL,
  "redirect" varchar(50) COLLATE "pg_catalog"."default",
  "router_name" varchar(50) COLLATE "pg_catalog"."default",
  "router_path" varchar(50) COLLATE "pg_catalog"."default",
  "sort" int4,
  "type" int4,
  "permission" varchar(32) COLLATE "pg_catalog"."default"
)
;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO "public"."sys_menu" VALUES (1, 'admin', '2023-03-31 21:47:01', 0, 'admin', '2023-04-01 21:59:30.137', 't', 'system/menu/index', 'f', 'iconfont icon-quanjushezhi_o', 'f', 'f', 'f', '', '系统设置', 0, '/system/menu', 'system', '/system', 10, 1, 'system');
INSERT INTO "public"."sys_menu" VALUES (514282732570935296, 'admin', '2023-04-02 20:56:50.447', 0, 'admin', '2023-04-02 20:56:50.447', 't', 'system/dept/index', 'f', 'iconfont icon-shuxingtu', 'f', 'f', 'f', '', '部门管理', 1, '', 'dept', '/system/dept', 2, 1, 'dept:list');
INSERT INTO "public"."sys_menu" VALUES (514299372155043840, 'admin', '2023-04-02 22:02:57.634', 0, 'admin', '2023-04-02 22:02:57.634', 't', 'system/user/index', 'f', 'iconfont icon-gerenzhongxin', 'f', 'f', 'f', '', '用户管理', 1, '', 'user', '/system/user', 1, 1, 'user:list');
INSERT INTO "public"."sys_menu" VALUES (2, 'admin', '2023-03-31 21:53:42', 0, 'admin', '2023-04-05 19:03:33.476', 't', 'system/menu/index', 'f', 'iconfont icon-caidan', 'f', 'f', 'f', '', '菜单管理', 1, '', 'menu', '/system/menu', 10, 1, 'menu:list');
INSERT INTO "public"."sys_menu" VALUES (515341602366029824, 'admin', '2023-04-05 19:04:24.681', 0, 'admin', '2023-04-05 19:04:24.681', 't', 'system/role/index', 'f', 'iconfont icon-juxingkaobei', 'f', 'f', 'f', '', '角色管理', 1, '', 'role', '/system/role', 3, 1, 'role:list');
INSERT INTO "public"."sys_menu" VALUES (516088948083396608, 'admin', '2023-04-07 20:34:05.783237', 0, 'admin', '2023-04-07 20:34:05.783237', 't', '', 'f', '', 'f', 'f', 'f', '', '新增用户', 514299372155043840, '', '', '', 1, 2, 'user:add');
INSERT INTO "public"."sys_menu" VALUES (516091172142452736, 'admin', '2023-04-07 20:42:56.042575', 0, 'admin', '2023-04-07 20:42:56.042575', 't', '', 'f', '', 'f', 'f', 'f', '', '修改用户', 514299372155043840, '', '', '', 2, 2, 'user:edit');
INSERT INTO "public"."sys_menu" VALUES (516091243470786560, 'admin', '2023-04-07 20:43:13', 0, 'admin', '2023-04-07 20:43:19.878415', 't', '', 'f', '', 'f', 'f', 'f', '', '用户详情', 514299372155043840, '', '', '', 3, 2, 'user:detail');
INSERT INTO "public"."sys_menu" VALUES (516091365021716480, 'admin', '2023-04-07 20:43:42.02925', 0, 'admin', '2023-04-07 20:43:42.02925', 't', '', 'f', '', 'f', 'f', 'f', '', '删除用户', 514299372155043840, '', '', '', 4, 2, 'user:delete');
INSERT INTO "public"."sys_menu" VALUES (516091452657504256, 'admin', '2023-04-07 20:44:02.922579', 0, 'admin', '2023-04-07 20:44:02.922579', 't', '', 'f', '', 'f', 'f', 'f', '', '新增部门', 514282732570935296, '', '', '', 1, 2, 'dept:add');
INSERT INTO "public"."sys_menu" VALUES (516091539131469824, 'admin', '2023-04-07 20:44:23.539091', 0, 'admin', '2023-04-07 20:44:23.539091', 't', '', 'f', '', 'f', 'f', 'f', '', '修改部门', 514282732570935296, '', '', '', 2, 2, 'dept:edit');
INSERT INTO "public"."sys_menu" VALUES (516091623567003648, 'admin', '2023-04-07 20:44:43.67153', 0, 'admin', '2023-04-07 20:44:43.67153', 't', '', 'f', '', 'f', 'f', 'f', '', '删除部门', 514282732570935296, '', '', '', 3, 2, 'dept:delete');
INSERT INTO "public"."sys_menu" VALUES (516091673533747200, 'admin', '2023-04-07 20:44:55.584205', 0, 'admin', '2023-04-07 20:44:55.584205', 't', '', 'f', '', 'f', 'f', 'f', '', '部门详情', 514282732570935296, '', '', '', 4, 2, 'dept:detail');
INSERT INTO "public"."sys_menu" VALUES (516091747751956480, 'admin', '2023-04-07 20:45:13.279977', 0, 'admin', '2023-04-07 20:45:13.279977', 't', '', 'f', '', 'f', 'f', 'f', '', '新增角色', 515341602366029824, '', '', '', 1, 2, 'role:add');
INSERT INTO "public"."sys_menu" VALUES (516091802231771136, 'admin', '2023-04-07 20:45:26.268837', 0, 'admin', '2023-04-07 20:45:26.268837', 't', '', 'f', '', 'f', 'f', 'f', '', '修改角色', 515341602366029824, '', '', '', 2, 2, 'role:edit');
INSERT INTO "public"."sys_menu" VALUES (516091892237340672, 'admin', '2023-04-07 20:45:47.727939', 0, 'admin', '2023-04-07 20:45:47.727939', 't', '', 'f', '', 'f', 'f', 'f', '', '删除角色', 515341602366029824, '', '', '', 3, 2, 'role:delete');
INSERT INTO "public"."sys_menu" VALUES (516091957823672320, 'admin', '2023-04-07 20:46:03.364832', 0, 'admin', '2023-04-07 20:46:03.364832', 't', '', 'f', '', 'f', 'f', 'f', '', '角色详情', 515341602366029824, '', '', '', 4, 2, 'role:detail');
INSERT INTO "public"."sys_menu" VALUES (516092005378691072, 'admin', '2023-04-07 20:46:14.702373', 0, 'admin', '2023-04-07 20:46:14.702373', 't', '', 'f', '', 'f', 'f', 'f', '', '新增菜单', 2, '', '', '', 1, 2, 'menu:add');
INSERT INTO "public"."sys_menu" VALUES (516092144147238912, 'admin', '2023-04-07 20:46:47.787783', 0, 'admin', '2023-04-07 20:46:47.787783', 't', '', 'f', '', 'f', 'f', 'f', '', '修改菜单', 2, '', '', '', 2, 2, 'menu:edit');
INSERT INTO "public"."sys_menu" VALUES (516092216045998080, 'admin', '2023-04-07 20:47:04.929115', 0, 'admin', '2023-04-07 20:47:04.929115', 't', '', 'f', '', 'f', 'f', 'f', '', '删除菜单', 2, '', '', '', 3, 2, 'menu:delete');
INSERT INTO "public"."sys_menu" VALUES (516092295687442432, 'admin', '2023-04-07 20:47:23.917028', 0, 'admin', '2023-04-07 20:47:23.917028', 't', '', 'f', '', 'f', 'f', 'f', '', '菜单详情', 2, '', '', '', 4, 2, 'menu:detail');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_role";
CREATE TABLE "public"."sys_role" (
  "id" int8 NOT NULL,
  "created_by" varchar(64) COLLATE "pg_catalog"."default",
  "created_time" timestamp(6),
  "deleted" int4 NOT NULL,
  "updated_by" varchar(64) COLLATE "pg_catalog"."default",
  "updated_time" timestamp(6),
  "disabled" bool,
  "role_name" varchar(50) COLLATE "pg_catalog"."default",
  "code" varchar(50) COLLATE "pg_catalog"."default",
  "state" bool
)
;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO "public"."sys_role" VALUES (1, 'admin', '2023-04-05 20:16:18', 0, 'admin', '2023-04-05 20:18:01.531', 't', '超级管理员', 'satan', NULL);
INSERT INTO "public"."sys_role" VALUES (515366019297050624, 'admin', '2023-04-05 20:41:26', 0, 'admin', '2023-04-07 20:56:53.38718', 't', '普通用户', 'aaa', NULL);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_role_menu";
CREATE TABLE "public"."sys_role_menu" (
  "role_id" int8 NOT NULL,
  "menu_id" int8 NOT NULL
)
;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO "public"."sys_role_menu" VALUES (515366019297050624, 516088948083396608);
INSERT INTO "public"."sys_role_menu" VALUES (515366019297050624, 516091172142452736);
INSERT INTO "public"."sys_role_menu" VALUES (515366019297050624, 516091243470786560);
INSERT INTO "public"."sys_role_menu" VALUES (515366019297050624, 516091365021716480);
INSERT INTO "public"."sys_role_menu" VALUES (515366019297050624, 516091452657504256);
INSERT INTO "public"."sys_role_menu" VALUES (515366019297050624, 516091539131469824);
INSERT INTO "public"."sys_role_menu" VALUES (515366019297050624, 516091623567003648);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_user";
CREATE TABLE "public"."sys_user" (
  "id" int8 NOT NULL,
  "created_by" varchar(64) COLLATE "pg_catalog"."default",
  "created_time" timestamp(6),
  "deleted" int4 NOT NULL,
  "updated_by" varchar(64) COLLATE "pg_catalog"."default",
  "updated_time" timestamp(6),
  "gender" int4,
  "nick_name" varchar(20) COLLATE "pg_catalog"."default",
  "password" varchar(64) COLLATE "pg_catalog"."default",
  "phone" varchar(64) COLLATE "pg_catalog"."default",
  "state" int4 NOT NULL,
  "username" varchar(50) COLLATE "pg_catalog"."default",
  "open_id" varchar(64) COLLATE "pg_catalog"."default",
  "dept_id" int8,
  "referrer_id" int8,
  "user_type" int4,
  "head_portrait" varchar(200) COLLATE "pg_catalog"."default",
  "user_name" varchar(50) COLLATE "pg_catalog"."default"
)
;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO "public"."sys_user" VALUES (1, 'admin', '2023-03-30 21:53:51', 0, 'admin', '2023-04-05 21:31:12.666', 1, 'admin', '$2a$10$JXRSk1.ujPINDEdPeK9r8esmth/Uft6ZSFm0iRhodOVoPQrq/WiTO', '18078359509', 1, 'admin', NULL, 514290564007591936, NULL, 0, NULL, NULL);
INSERT INTO "public"."sys_user" VALUES (514666059937218560, 'admin', '2023-04-03 22:20:02.816', 0, 'admin', '2023-04-05 22:29:48.594', 1, 'test', '$2a$10$JXRSk1.ujPINDEdPeK9r8esmth/Uft6ZSFm0iRhodOVoPQrq/WiTO', '18033339999', 1, 'test', NULL, 515187594628300800, NULL, 0, NULL, NULL);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS "public"."sys_user_role";
CREATE TABLE "public"."sys_user_role" (
  "user_id" int8 NOT NULL,
  "role_id" int8 NOT NULL
)
;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO "public"."sys_user_role" VALUES (1, 1);
INSERT INTO "public"."sys_user_role" VALUES (514666059937218560, 515366019297050624);

-- ----------------------------
-- Primary Key structure for table sys_dept
-- ----------------------------
ALTER TABLE "public"."sys_dept" ADD CONSTRAINT "sys_dept_pkey" PRIMARY KEY ("id");

-- ----------------------------
-- Primary Key structure for table sys_menu
-- ----------------------------
ALTER TABLE "public"."sys_menu" ADD CONSTRAINT "sys_menu_pkey" PRIMARY KEY ("id");

-- ----------------------------
-- Primary Key structure for table sys_role
-- ----------------------------
ALTER TABLE "public"."sys_role" ADD CONSTRAINT "sys_role_pkey" PRIMARY KEY ("id");

-- ----------------------------
-- Uniques structure for table sys_user
-- ----------------------------
ALTER TABLE "public"."sys_user" ADD CONSTRAINT "uk_cb0fsvip6qow952a07et2k9xv" UNIQUE ("user_name");

-- ----------------------------
-- Primary Key structure for table sys_user
-- ----------------------------
ALTER TABLE "public"."sys_user" ADD CONSTRAINT "sys_user_pkey" PRIMARY KEY ("id");

-- ----------------------------
-- Foreign Keys structure for table sys_role_menu
-- ----------------------------
ALTER TABLE "public"."sys_role_menu" ADD CONSTRAINT "fkf3mud4qoc7ayew8nml4plkevo" FOREIGN KEY ("menu_id") REFERENCES "public"."sys_menu" ("id") ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE "public"."sys_role_menu" ADD CONSTRAINT "fkkeitxsgxwayackgqllio4ohn5" FOREIGN KEY ("role_id") REFERENCES "public"."sys_role" ("id") ON DELETE NO ACTION ON UPDATE NO ACTION;

-- ----------------------------
-- Foreign Keys structure for table sys_user
-- ----------------------------
ALTER TABLE "public"."sys_user" ADD CONSTRAINT "fkb3pkx0wbo6o8i8lj0gxr37v1n" FOREIGN KEY ("dept_id") REFERENCES "public"."sys_dept" ("id") ON DELETE NO ACTION ON UPDATE NO ACTION;

-- ----------------------------
-- Foreign Keys structure for table sys_user_role
-- ----------------------------
ALTER TABLE "public"."sys_user_role" ADD CONSTRAINT "fkb40xxfch70f5qnyfw8yme1n1s" FOREIGN KEY ("user_id") REFERENCES "public"."sys_user" ("id") ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE "public"."sys_user_role" ADD CONSTRAINT "fkhh52n8vd4ny9ff4x9fb8v65qx" FOREIGN KEY ("role_id") REFERENCES "public"."sys_role" ("id") ON DELETE NO ACTION ON UPDATE NO ACTION;
