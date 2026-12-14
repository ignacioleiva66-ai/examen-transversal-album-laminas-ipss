package cl.ipss.albumlaminas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Optional;

/**
 * Configuracion de auditoria automatica de JPA.
 * Permite registrar quien crea o modifica cada entidad en tiempo real.
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditingConfig {

    /**
     * Obtiene el usuario actual desde el header HTTP "X-Usuario".
     * Si no se envia dicho header, utiliza "sistema-ipss" por defecto.
     */
    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> {
            ServletRequestAttributes attributes =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                String usuario = attributes.getRequest().getHeader("X-Usuario");
                if (usuario != null && !usuario.isBlank()) {
                    return Optional.of(usuario.trim());
                }
            }
            return Optional.of("sistema-ipss");
        };
    }
}
