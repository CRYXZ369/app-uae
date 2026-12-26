package mx.edu.uae.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class HealthControllerTest {
    @Test
    void reportsUpWithNoStoreCache() {
        HealthController controller = new HealthController();
        var response = controller.health();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("UP", response.getBody().get("status"));
        assertEquals("no-store", response.getHeaders().getCacheControl());
    }
}
