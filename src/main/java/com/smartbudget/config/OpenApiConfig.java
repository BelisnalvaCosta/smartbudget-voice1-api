package com.smartbudget.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;
@Configuration
public class OpenApiConfig {
 @Bean OpenAPI openAPI(){
  return new OpenAPI()
          .info(new Info()
                  .title("SmartBudget Voice1 API")
                  .version("1.0.0")
                  .description("API financeira inteligente com voz, IA, JWT e SQLite."));
 }
}
