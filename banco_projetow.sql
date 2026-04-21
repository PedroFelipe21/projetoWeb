create schema if not exists bdProjeto default character set utf8;
use bdProjeto;

CREATE TABLE IF NOT EXISTS Aluno (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    idCurso INT NOT NULL,
    matricula VARCHAR(100) NOT NULL,
    nome VARCHAR(100) NOT NULL,
    status VARCHAR(100) NOT NULL,
    turno VARCHAR(100) NOT NULL,
    FOREIGN KEY (idCurso)
        REFERENCES curso (id)
)  ENGINE=INNODB;

select * from Aluno;

create table if not exists Usuario(
 id int not null auto_increment primary key,
 email varchar(100) not null,
 senha varchar(100) not null,
 user varchar(100) not null
)Engine= InnoDB;

select * from Usuario;

create table if not exists curso(
 idCurso bigint not null auto_increment primary key,
 nomeC varchar(200) not null,
 duracao int not null

)Engine= InnoDB;



DROP TABLE IF EXISTS curso;

CREATE TABLE curso (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nomeC VARCHAR(255) NOT NULL,
    duracao INT DEFAULT NULL
) ENGINE=InnoDB;



select * from curso;
select * from aluno;