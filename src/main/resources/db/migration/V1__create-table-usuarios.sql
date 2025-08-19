create table usuarios(

    id bigint not null auto_increment,
    nombre varchar(100) not null,
    login varchar(100) not null,
    contrasena varchar(255) not null,

    primary key(id)

);


# Agregar usuarios iniciales para internas (contraseña '123456')
insert into usuarios (nombre, login, contrasena)
values ('Paul McCartney', 'paul.mccartney@email.com', '$2a$12$9KAMWkzZWQDc7tQjOsp7ouZls9L5yPIoR5sqrbutfuDz0hLNC1RBe');

insert into usuarios (nombre, login, contrasena)
values ('John Lennon', 'john.lennon@email.com', '$2a$12$lLx6Bo/ojFqCR0teCy8Cgu7xkC3.QXUKREU3lrDRzJ7JzEmhos9va');

insert into usuarios (nombre, login, contrasena)
values ('Ringo Starr', 'ringo.starr@email.com', '$2a$12$5GuD7JSuEokurB0qKzoYzuR63NkB/OTnTpErm72cnfgGutjchw0CO');

insert into usuarios (nombre, login, contrasena)
values ('George Harrison', 'george.harrison@email.com', '$2a$12$tc77ndtih3U2LJz1SEfoLOcrznvkDd9GaiGMMZxbx3QhzYZRwUYRO');