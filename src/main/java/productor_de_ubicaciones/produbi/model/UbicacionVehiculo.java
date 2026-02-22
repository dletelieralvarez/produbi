package productor_de_ubicaciones.produbi.model;
import java.time.Instant;

public record UbicacionVehiculo (
    String idVehiculo,
    double lat,
    double lon,
    Instant timestamp
){}
