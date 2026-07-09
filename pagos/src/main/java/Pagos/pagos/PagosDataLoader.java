package Pagos.pagos;

import Pagos.pagos.model.Pago;
import Pagos.pagos.repository.PagoRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.concurrent.TimeUnit;

@Profile("dev")
@Component
public class PagosDataLoader  implements CommandLineRunner {

    @Autowired
    PagoRepository pagoRepository;
    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        for(int i = 0; i < 20; i++ ) {
            Pago pago = new Pago();

            pago.setPedidoId((long)(i +1));

            Double montoFalso = faker.number().randomDouble(2,5,150);
            pago.setMonto(montoFalso);

            String metodoPagoFalso = faker.options().option("credito", "efectivo","trasferencia","cheque");
            pago.setMetodoPago(metodoPagoFalso);

            String estadoFalso = faker.options().option("rechazado", "aprobado","en espera");
            pago.setEstado(estadoFalso);

            String transaccionFalso ="UwU" + faker.random().hex(12).toUpperCase();
            pago.setTransaccionExternaId(transaccionFalso);

            java.time.Instant instantPasado = faker.date().past(15, TimeUnit.DAYS).toInstant();
            LocalDateTime fechafalsa = LocalDateTime.ofInstant(instantPasado, ZoneId.systemDefault());
            pago.setFechaPago(fechafalsa);

            pagoRepository.save(pago);




        }
    }
}
