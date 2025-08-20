CREATE TABLE IF NOT EXISTS roles (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS usuarios_roles (
    usuario_id BIGINT NOT NULL,
    rol_id BIGINT NOT NULL,
    PRIMARY KEY (usuario_id, rol_id),
    CONSTRAINT fk_user_role_user FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    CONSTRAINT fk_user_role_role FOREIGN KEY (rol_id) REFERENCES roles(id)
);

INSERT INTO roles(nombre) VALUES ('ROLE_USER') ON DUPLICATE KEY UPDATE nombre=nombre;
INSERT INTO roles(nombre) VALUES ('ROLE_ADMIN') ON DUPLICATE KEY UPDATE nombre=nombre;
