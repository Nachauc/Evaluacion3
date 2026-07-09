package puntos.puntos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PuntosApplication {

	public static void main(String[] args) {
		SpringApplication.run(PuntosApplication.class, args);
	}

}
