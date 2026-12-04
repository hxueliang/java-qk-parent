-- 创建数据库qk
create database qk;
use qk;

-- 部门表
create table dept(
                     id          int unsigned primary key auto_increment comment '部门id，主键',
                     name        varchar(10)      not null unique comment '部门名称',
                     status      tinyint unsigned not null default 1 comment '状态：0-停用，1-正常',
                     create_time datetime         not null comment '创建时间',
                     update_time datetime         not null comment '修改时间'
) comment '部门信息表';

-- 插入部门数据
insert into dept (name, status, create_time, update_time)
values ('部门1', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门2', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门3', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门4', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门5', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门6', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门7', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门8', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门9', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00'),
       ('部门10', 1, '2023-04-01 10:00:00', '2023-04-01 10:00:00');
