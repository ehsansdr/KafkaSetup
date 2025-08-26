package ehsansadr.kafkasetup.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

  @Bean
  public OpenAPI barookOpenAPI() {
    // http://localhost:8080/swagger-ui/index.html
    return new OpenAPI()
        .info(new Info()
            .title("kafka set up API")
            .description("API documentation for kafka set up project")
            .version("v1.0"));
  }
}