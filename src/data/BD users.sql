create database shoppi;
use shoppi;

create table users(
id int primary key auto_increment not null,
name varchar(50) not null,
lastname varchar(100) not null,
age int not null,
address varchar(100),
email varchar(100) not null,
phone varchar(30)
);

select * from users;

