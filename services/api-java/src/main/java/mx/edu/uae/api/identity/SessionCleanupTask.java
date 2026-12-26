package mx.edu.uae.api.identity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SessionCleanupTask {
    private static final Logger log = LoggerFactory.getLogger(SessionCleanupTask.class);
    private final JdbcTemplate db;

    public SessionCleanupTask(JdbcTemplate db) {
        this.db = db;
    }

    @Scheduled(
        fixedDelayString = "${SESSION_CLEANUP_MS:3600000}",
        initialDelayString = "${SESSION_CLEANUP_INITIAL_MS:60000}"
    )
    public void purgeExpiredSessions() {
        try {
            int deleted = db.update("DELETE FROM sesiones_identidad WHERE expira_en <= now()");
            if (deleted > 0) {
                log.info("Sesiones vencidas eliminadas: {}", deleted);
            }
        } catch (RuntimeException ex) {
            log.warn("No se pudieron limpiar sesiones vencidas ({})", ex.getClass().getSimpleName());
        }
    }
}
