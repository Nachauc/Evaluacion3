CREATE TABLE pago (
                      id BIGSERIAL PRIMARY KEY,
                      pedido_id BIGINT NOT NULL,
                      monto DOUBLE PRECISION NOT NULL,
                      metodo_pago VARCHAR(255) NOT NULL,
                      estado VARCHAR(50) NOT NULL,
                      transaccion_externa_id VARCHAR(255),
                      fecha_pago TIMESTAMP NOT NULL
);
