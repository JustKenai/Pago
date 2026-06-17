CREATE TABLE IF NOT EXISTS pago (
                        id bigint(20) NOT NULL AUTO_INCREMENT PRIMARY KEY,
                        cantidad_pago int(11) NOT NULL,
                        fecha_pago date NOT NULL,
                        socio_id bigint(20) NOT NULL
);

INSERT INTO pago (id, cantidad_pago, fecha_pago, socio_id) VALUES
                                                                         (1, 14000, '2001-01-24', 1),
                                                                         (2, 17450, '2002-02-22', 2),
                                                                         (3, 26900, '2003-03-03', 3);