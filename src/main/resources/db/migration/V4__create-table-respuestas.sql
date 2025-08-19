create table respuestas(

    id bigint not null auto_increment,
    autor_id bigint not null,
    topico_id bigint not null,
    fecha_creacion datetime not null,
    mensaje text not null,
    solucion text,

    primary key(id),
    constraint fk_respuestas_autor_id foreign key(autor_id) references usuarios(id),
    constraint fk_respuestas_topico_id foreign key(topico_id) references topicos(id)
);