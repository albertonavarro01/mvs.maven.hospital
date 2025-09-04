package mvs.maven.hospital.infrastructure.config;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.codec.ServerCodecConfigurer;
import org.springframework.http.codec.json.Jackson2JsonDecoder;
import org.springframework.http.codec.json.Jackson2JsonEncoder;
import org.springframework.web.reactive.config.EnableWebFlux;
import org.springframework.web.reactive.config.WebFluxConfigurer;

@Configuration
@EnableWebFlux
public class JacksonConfig  implements WebFluxConfigurer {

    @Bean
    @Primary
    public ObjectMapper reactiveObjectMapper(){
        final ObjectMapper mapper = new ObjectMapper();
        mapper.configure(JsonParser.Feature.STRICT_DUPLICATE_DETECTION, true);
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    public void configureHttpMessageCodecs(ServerCodecConfigurer configurer) {
        final Jackson2JsonDecoder jsonDecoder = new Jackson2JsonDecoder(reactiveObjectMapper());
        final Jackson2JsonEncoder jsonEncoder = new Jackson2JsonEncoder(reactiveObjectMapper());

        configurer.defaultCodecs().jackson2JsonDecoder(jsonDecoder);
        configurer.defaultCodecs().jackson2JsonEncoder(jsonEncoder);


    }
}
