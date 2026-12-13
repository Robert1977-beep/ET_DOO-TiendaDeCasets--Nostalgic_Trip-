CREATE TABLE cliente (
    rut      VARCHAR2(15)  PRIMARY KEY,
    nombre   VARCHAR2(80)  NOT NULL,
    apellido VARCHAR2(80)  NOT NULL,
    telefono VARCHAR2(25)  NOT NULL,
    correo   VARCHAR2(120) NOT NULL UNIQUE
);

CREATE TABLE cassette (
    codigo            VARCHAR2(7)    PRIMARY KEY,
    titulo            VARCHAR2(120)  NOT NULL,
    artista           VARCHAR2(120)  NOT NULL,
    anio              NUMBER(4)      NOT NULL,
    duracion_min      NUMBER(4)      NOT NULL,
    dias_arriendo     NUMBER(4)      NOT NULL,
    tarifa_diaria     NUMBER(10,2)   NOT NULL,
    estado            VARCHAR2(15)   NOT NULL,
    tipo_cassette     VARCHAR2(20)   NOT NULL,
    genero            VARCHAR2(50),
    cantidad_pistas   NUMBER(2),
    cantidad_artistas NUMBER(2),
    decada            VARCHAR2(10),
    numero_edicion    NUMBER(3),
    conservacion      VARCHAR2(15),

    CONSTRAINT chk_cod_cassette
    CHECK (codigo LIKE 'CAS-___' AND LENGTH(codigo) = 7),
    CONSTRAINT chk_estado_cassette
        CHECK (estado IN ('Reserva', 'Arrendado', 'Devuelto')),
    CONSTRAINT chk_tipo_cassette
        CHECK (tipo_cassette IN ('Album', 'Recopilatorio', 'EdicionColeccion')),
    CONSTRAINT chk_pistas_album
        CHECK (cantidad_pistas IS NULL OR cantidad_pistas BETWEEN 4 AND 40),
    CONSTRAINT chk_artistas_recop
        CHECK (cantidad_artistas IS NULL OR cantidad_artistas BETWEEN 2 AND 20),
    CONSTRAINT chk_decada_recop
        CHECK (decada IS NULL OR decada IN ('60s', '70s', '80s', '90s')),
    CONSTRAINT chk_edicion_col
        CHECK (numero_edicion IS NULL OR numero_edicion BETWEEN 1 AND 500),
    CONSTRAINT chk_conservacion_col
        CHECK (conservacion IS NULL OR conservacion IN ('Nuevo', 'bueno', 'regular'))
);

CREATE TABLE arriendo (
    id_arriendo     NUMBER        PRIMARY KEY,
    rut_cliente     VARCHAR2(15)  NOT NULL,
    codigo_cassette VARCHAR2(7)   NOT NULL,
    estado_arriendo VARCHAR2(15)  NOT NULL,
    costo_arriendo  NUMBER(12,2)  NOT NULL,
    multa_atraso    NUMBER(12,2)  DEFAULT 0 NOT NULL,

    CONSTRAINT fk_arriendo_cliente
        FOREIGN KEY (rut_cliente) REFERENCES cliente(rut),
    CONSTRAINT fk_arriendo_cassette
        FOREIGN KEY (codigo_cassette) REFERENCES cassette(codigo),
    CONSTRAINT chk_estado_arriendo
        CHECK (estado_arriendo IN ('Reserva', 'Arrendado', 'Devuelto'))
);

SELECT
    COUNT(*) AS total_cassettes,
    SUM(costo_arriendo) AS suma_costo_arriendo
FROM arriendo;