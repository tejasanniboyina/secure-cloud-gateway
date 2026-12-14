package io.github.tejasanniboyina.secure_cloud_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@SpringBootApplication
@RestController
public class SecureCloudGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecureCloudGatewayApplication.class, args);
	}

	@GetMapping("/")
	public Map<String, Object> status() {
		return Map.of(
				"service", "secure-cloud-gateway",
				"status", "operational",
				"timestamp", Instant.now().toString()
		);
	}

	@GetMapping("/health")
	public Map<String, String> health() {
		return Map.of("status", "UP");
	}

}