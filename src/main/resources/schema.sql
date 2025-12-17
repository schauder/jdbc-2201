create table tenant_user (
    uid varchar(255),
    tid varchar(255),
    alias varchar(255),
    primary key (uid, tid)
);