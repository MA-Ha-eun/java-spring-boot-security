create database minitodo default character set utf8 default collate utf8_general_ci;
use minitodo;

create table if not exists todo(
    id bigint auto_increment not null primary key,
    user_id varchar (255) not null,
    title varchar (255) not null,
    done boolean default false
);
desc todo;