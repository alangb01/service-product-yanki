package pe.nom.charlygastelo.app.yankiservice.infrastructure.config.security;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "security")
public class SecurityPermitPathsProperties {
    private List<String> permitPaths = List.of();
}
