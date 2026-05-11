drop table if exists demo_order;
drop table if exists demo_account;

create table demo_order (
    id varchar(64) primary key,
    user_id varchar(64) not null,
    amount int not null,
    status varchar(32) not null
);

create table demo_account (
    user_id varchar(64) primary key,
    balance int not null
);

insert into demo_account(user_id, balance) values ('u1001', 1000);
