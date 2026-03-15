CREATE TABLE tb_usuarios(
    id int auto_increment primary key,
    nome varchar(255),
    senha varchar(255),
    email varchar(255) unique ,
    cpf varchar(255) unique ,
    telefone varchar(255),
    data_cadastro TIMESTAMP default CURRENT_TIMESTAMP,
    plano_id int default  0,
    is_ativo boolean default  false
);