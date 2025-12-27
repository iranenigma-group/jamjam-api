package ir.jjiitv.jamjam;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(
                        null,
                        "null",
                        "https://jjiitv.ir",
                        "https://admin.jjiitv.ir",
                        "https://new.jjiitv.ir",
                        "https://s3.jjiitv.ir",
                        "https://storage.jjiitv.ir",
                        "https://enigmateam.website",
                        "https://admin.enigmateam.website",
                        "http://localhost:5173",
                        "http://localhost:3032"
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS");
//                .allowedHeaders("Authorization")
//                .exposedHeaders("Authorization")
//                .allowCredentials(false)
//                .maxAge(3600);

    }
}
