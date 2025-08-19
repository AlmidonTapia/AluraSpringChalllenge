-- Insertar perfiles
INSERT INTO perfiles (nombre) VALUES ('USUARIO');
INSERT INTO perfiles (nombre) VALUES ('ADMIN');

-- Insertar cursos
INSERT INTO cursos (nombre, categoria) VALUES ('Spring Boot', 'Programación');
INSERT INTO cursos (nombre, categoria) VALUES ('Java', 'Programación');
INSERT INTO cursos (nombre, categoria) VALUES ('React', 'Frontend');
INSERT INTO cursos (nombre, categoria) VALUES ('MySQL', 'Base de Datos');

-- Insertar usuarios (contraseña: 123456 encriptada con BCrypt)
INSERT INTO usuarios (nombre, correo_electronico, contrasena) VALUES 
('Admin Usuario', 'admin@email.com', '$2a$10$Y50UaMFOxteibQEYLrwuAOgx2mEbfqxRuVAhWyKg9zF8LzDKqL4Hu');

INSERT INTO usuarios (nombre, correo_electronico, contrasena) VALUES 
('Juan Pérez', 'juan@email.com', '$2a$10$Y50UaMFOxteibQEYLrwuAOgx2mEbfqxRuVAhWyKg9zF8LzDKqL4Hu');

-- Asignar perfiles a usuarios
INSERT INTO usuario_perfil (usuario_id, perfil_id) VALUES (1, 2); -- Admin es ADMIN
INSERT INTO usuario_perfil (usuario_id, perfil_id) VALUES (2, 1); -- Juan es USUARIO
