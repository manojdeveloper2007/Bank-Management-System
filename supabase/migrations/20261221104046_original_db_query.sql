create extension if not exists pgcrypto;

create table users (
  id serial primary key,
  name text not null,
  age int check (age >= 18),
  phoneNumber bigint unique not null
)

create sequence gen_account_number
start 1000000001
increment 1;

create table account (
  id serial primary key,
  user_id int references users(id) on delete cascade,
  account_number bigint unique default nextval('gen_account_number'),
  type text not null check (type in ('savings','current')),
  initial_balance numeric(10,2) default 500.0,
  created_at timestamp default now()
)

create table transaction (
  id uuid primary key default gen_random_uuid(),
  from_account int references users(id) on delete cascade,
  to_account int references users(id) on delete cascade,
  amount numeric(10,2) not null check (amount > 0),
  transaction_type text not null check (transaction_type in ('withdraw','deposit','transfer')),
  transaction_at timestamp default now()
)

alter table account alter column user_id set not null;


select * from account;
