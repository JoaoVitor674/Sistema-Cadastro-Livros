create database cadastrolivros;

use cadastrolivros;

create table livro(
isbn varchar(50) primary key,
nome varchar(100) not null,
autor varchar(100) not null,
categoria varchar(100) not null
);

select * from livro;