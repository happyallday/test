-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    nickname VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(20),
    status TINYINT DEFAULT 1,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 角色表
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    code VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 权限表
CREATE TABLE IF NOT EXISTS sys_permission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    code VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255),
    type VARCHAR(20) DEFAULT 'button',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS sys_user_role (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id)
);

-- 角色权限关联表
CREATE TABLE IF NOT EXISTS sys_role_permission (
    role_id BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,
    PRIMARY KEY (role_id, permission_id)
);

-- 插入角色
INSERT INTO sys_role (name, code, description) VALUES 
('管理员', 'admin', '系统管理员'),
('普通用户', 'user', '普通用户');

-- 插入权限
INSERT INTO sys_permission (name, code, description, type) VALUES 
('用户列表', 'user:list', '查看用户列表', 'menu'),
('新增用户', 'user:add', '新增用户', 'button'),
('编辑用户', 'user:edit', '编辑用户', 'button'),
('删除用户', 'user:delete', '删除用户', 'button'),
('管理员权限', 'admin:access', '管理员专属', 'menu');

-- 插入用户 (密码: 123456)
INSERT INTO sys_user (username, password, nickname, status) VALUES 
('admin', '$2a$10$K8532Pkm7fPfitbvrxf0hOJFTOwPgWeTwk7Zt/Zn0aNnw6i0CRvoS', '管理员', 1),
('user', '$2a$10$K8532Pkm7fPfitbvrxf0hOJFTOwPgWeTwk7Zt/Zn0aNnw6i0CRvoS', '测试用户', 1);

-- 关联用户和角色
INSERT INTO sys_user_role (user_id, role_id) VALUES 
(1, 1),
(2, 2);

-- 关联角色和权限
INSERT INTO sys_role_permission (role_id, permission_id) VALUES 
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5),
(2, 1);
