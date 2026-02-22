package productor_de_ubicaciones.produbi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ProdubiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProdubiApplication.class, args);
	}

}
