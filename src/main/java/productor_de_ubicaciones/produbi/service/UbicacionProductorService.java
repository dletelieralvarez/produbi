package productor_de_ubicaciones.produbi.service;

import org.springframework.kafka.core.KafkaTemplate;
import productor_de_ubicaciones.produbi.model.UbicacionVehiculo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UbicacionProductorService {
    private final KafkaTemplate<String, UbicacionVehiculo> kafkaTemplate;

    @Value("${app.topic.ubicaciones}")
    private String topicUbicaciones;

    public UbicacionProductorService(KafkaTemplate<String, UbicacionVehiculo> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviar(UbicacionVehiculo ubicacion) {        
        kafkaTemplate.send(topicUbicaciones, ubicacion.idVehiculo(), ubicacion);
    }
}
