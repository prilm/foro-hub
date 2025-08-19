create table cursos(

    id bigint not null auto_increment,
    nombre varchar(100) not null,
    categoria varchar(100) not null,

    primary key(id)

);

INSERT INTO cursos (nombre, categoria) VALUES ('Cómo hacer queries en SQL', 'BASES_DE_DATOS');
INSERT INTO cursos (nombre, categoria) VALUES ('Creando controllers en Spring Boot', 'JAVA');
INSERT INTO cursos (nombre, categoria) VALUES ('Introducción a los algoritmos', 'JAVASCRIPT');