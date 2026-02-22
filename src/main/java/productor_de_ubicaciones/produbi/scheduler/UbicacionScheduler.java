package productor_de_ubicaciones.produbi.scheduler;

import java.time.Instant;
import java.util.Random;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import productor_de_ubicaciones.produbi.model.UbicacionVehiculo;
import productor_de_ubicaciones.produbi.service.UbicacionProductorService;

@Component
public class UbicacionScheduler {
    private final UbicacionProductorService producer;
    private final Random random = new Random();

    public UbicacionScheduler(UbicacionProductorService producer) {
        this.producer = producer;
    }

    //genera ubicaciones cada 1 segundo
    @Scheduled(fixedRate = 1000)
    public void publicarCadaSegundo() {
        //3 vehiculos
        String idVehiculo = "V-" + (1 + random.nextInt(3));

        // coordenadas, cerca de stgo
        double lat = -33.45 + (random.nextDouble() * 0.02); 
        double lon = -70.66 + (random.nextDouble() * 0.02);

        UbicacionVehiculo ubicacion = new UbicacionVehiculo(
            idVehiculo,
            lat,
            lon,
            Instant.now()
        );

        producer.enviar(ubicacion);
        System.out.println("Enviado a Kafka: " + ubicacion);
  }
}
