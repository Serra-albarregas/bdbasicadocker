-- =========================================
-- BASE DE DATOS: Super Mario Universe
-- =========================================

DROP DATABASE IF EXISTS super_mario;
CREATE DATABASE super_mario;
USE super_mario;

-- =========================================
-- TABLA: reinos
-- =========================================
CREATE TABLE reinos (
    id_reino INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion TEXT
);

INSERT INTO reinos (nombre, descripcion) VALUES
('Reino Champiñón', 'El reino principal gobernado por Peach'),
('Reino Koopa', 'Territorio dominado por Bowser'),
('Reino Donkey Kong', 'Selvas y montañas peligrosas'),
('Reino de las Nubes', 'Plataformas flotantes'),
('Reino del Desierto', 'Zonas áridas con pirámides');

-- =========================================
-- TABLA: personajes
-- =========================================
CREATE TABLE personajes (
    id_personaje INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    especie VARCHAR(50),
    rol VARCHAR(50),
    id_reino INT,
    FOREIGN KEY (id_reino) REFERENCES reinos(id_reino)
);

INSERT INTO personajes (nombre, especie, rol, id_reino) VALUES
('Mario', 'Humano', 'Héroe', 1),
('Luigi', 'Humano', 'Héroe', 1),
('Peach', 'Humana', 'Princesa', 1),
('Toad', 'Toad', 'Ayudante', 1),
('Bowser', 'Koopa', 'Villano', 2),
('Bowser Jr.', 'Koopa', 'Villano', 2),
('Donkey Kong', 'Gorila', 'Aliado', 3),
('Diddy Kong', 'Mono', 'Aliado', 3),
('Lakitu', 'Koopa', 'Enemigo', 4),
('Dry Bones', 'Koopa', 'Enemigo', 5);

-- =========================================
-- TABLA: juegos
-- =========================================
CREATE TABLE juegos (
    id_juego INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    anio_lanzamiento INT,
    consola VARCHAR(50)
);

INSERT INTO juegos (titulo, anio_lanzamiento, consola) VALUES
('Super Mario Bros', 1985, 'NES'),
('Super Mario Bros 3', 1988, 'NES'),
('Super Mario World', 1990, 'SNES'),
('Super Mario 64', 1996, 'Nintendo 64'),
('Super Mario Sunshine', 2002, 'GameCube'),
('Super Mario Galaxy', 2007, 'Wii'),
('Super Mario Odyssey', 2017, 'Nintendo Switch');

-- =========================================
-- TABLA: niveles
-- =========================================
CREATE TABLE niveles (
    id_nivel INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    dificultad VARCHAR(20),
    id_juego INT,
    id_reino INT,
    FOREIGN KEY (id_juego) REFERENCES juegos(id_juego),
    FOREIGN KEY (id_reino) REFERENCES reinos(id_reino)
);

INSERT INTO niveles (nombre, dificultad, id_juego, id_reino) VALUES
('World 1-1', 'Fácil', 1, 1),
('World 1-2', 'Fácil', 1, 1),
('Castillo de Bowser', 'Difícil', 1, 2),
('Chocolate Island', 'Media', 3, 1),
('Rainbow Ride', 'Difícil', 4, 4),
('Bianco Hills', 'Media', 5, 1),
('Galaxy Reactor', 'Difícil', 6, 4),
('Metro Kingdom', 'Media', 7, 1);

-- =========================================
-- TABLA: enemigos
-- =========================================
CREATE TABLE enemigos (
    id_enemigo INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    tipo VARCHAR(50),
    id_reino INT,
    FOREIGN KEY (id_reino) REFERENCES reinos(id_reino)
);

INSERT INTO enemigos (nombre, tipo, id_reino) VALUES
('Goomba', 'Terrestre', 1),
('Koopa Troopa', 'Terrestre', 1),
('Piranha Plant', 'Planta', 1),
('Bullet Bill', 'Proyectil', 2),
('Hammer Bro', 'Terrestre', 2),
('Chain Chomp', 'Bestia', 3),
('Pokey', 'Desierto', 5),
('Boo', 'Fantasma', 4);

-- =========================================
-- TABLA: poderes
-- =========================================
CREATE TABLE poderes (
    id_poder INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    descripcion TEXT
);

INSERT INTO poderes (nombre, descripcion) VALUES
('Super Champiñón', 'Aumenta el tamaño del personaje'),
('Flor de Fuego', 'Permite lanzar bolas de fuego'),
('Estrella', 'Invencibilidad temporal'),
('Pluma', 'Permite volar'),
('Capa', 'Vuelo prolongado'),
('Champiñón 1UP', 'Otorga una vida extra');

-- =========================================
-- TABLA RELACIÓN: personaje_poder
-- =========================================
CREATE TABLE personaje_poder (
    id_personaje INT,
    id_poder INT,
    PRIMARY KEY (id_personaje, id_poder),
    FOREIGN KEY (id_personaje) REFERENCES personajes(id_personaje),
    FOREIGN KEY (id_poder) REFERENCES poderes(id_poder)
);

INSERT INTO personaje_poder VALUES
(1, 1),
(1, 2),
(1, 3),
(1, 6),
(2, 1),
(2, 2),
(2, 6),
(7, 3);