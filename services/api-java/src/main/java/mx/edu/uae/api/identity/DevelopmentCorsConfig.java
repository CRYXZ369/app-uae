package mx.edu.uae.api.identity;

import java.net.InetAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class DevelopmentCorsConfig implements WebMvcConfigurer {
    private final List<String> origins;

    public DevelopmentCorsConfig(
            @Value("${ALLOWED_WEB_ORIGINS:${DEV_WEB_ORIGINS:${DEV_WEB_ORIGIN:}}}") String configuredOrigins) {
        origins = configuredOrigins.isBlank()
            ? List.of()
            : Arrays.stream(configuredOrigins.split(","))
                .map(String::trim)
                .filter(origin -> !origin.isEmpty())
                .toList();
        if (origins.stream().anyMatch(origin -> !isAllowedOrigin(origin))) {
            throw new IllegalArgumentException(
                "ALLOWED_WEB_ORIGINS solo acepta orígenes HTTPS válidos u HTTP localhost/IP privada con puerto.");
        }
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        if (!origins.isEmpty()) {
            String[] allowedOrigins = origins.toArray(String[]::new);
            registry.addMapping("/api/v1/health").allowedOrigins(allowedOrigins)
                .allowedMethods("GET");
            registry.addMapping("/api/v1/sessions/**").allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST").allowedHeaders("Authorization", "Content-Type");
            registry.addMapping("/api/v1/grades/**").allowedOrigins(allowedOrigins)
                .allowedMethods("GET").allowedHeaders("Authorization");
            registry.addMapping("/api/v1/academic/**").allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST")
                .allowedHeaders("Authorization", "Content-Type");
        }
    }

    private static boolean isAllowedOrigin(String origin) {
        if (origin == null || origin.isEmpty() || origin.contains("*")) return false;
        try {
            URI uri = URI.create(origin);
            if (uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null ||
                (uri.getPath() != null && !uri.getPath().isEmpty())) {
                return false;
            }
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (host == null || host.isBlank() || host.contains(" ") || host.contains("*")) {
                return false;
            }
            int port = uri.getPort();
            if ("https".equals(scheme)) {
                return port == -1 || (port >= 1 && port <= 65535);
            }
            if (!"http".equals(scheme) || port < 1 || port > 65535) {
                return false;
            }
            if ("localhost".equals(host)) return true;
            if (!host.matches("[0-9]{1,3}(\\.[0-9]{1,3}){3}")) return false;
            byte[] address = InetAddress.getByName(host).getAddress();
            int first = Byte.toUnsignedInt(address[0]);
            int second = Byte.toUnsignedInt(address[1]);
            return first == 10 || first == 127 ||
                (first == 172 && second >= 16 && second <= 31) ||
                (first == 192 && second == 168);
        } catch (Exception ignored) {
            return false;
        }
    }
}
