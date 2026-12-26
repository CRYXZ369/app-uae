package mx.edu.uae.api.identity;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class LoginRateLimiter {
    private static final int MAX_ENTRIES = 4096;
    private static final int MAX_ACCOUNT_ATTEMPTS = 10;
    private static final int MAX_IP_ATTEMPTS = 120;
    private static final Duration WINDOW_DURATION = Duration.ofMinutes(1);
    private final Map<String, Window> accountWindows = new HashMap<>();
    private final Map<String, Window> ipWindows = new HashMap<>();
    private final Clock clock;

    public LoginRateLimiter() {
        this(Clock.systemUTC());
    }

    LoginRateLimiter(Clock clock) {
        this.clock = clock;
    }

    synchronized boolean allow(String address) {
        Instant now = clock.instant();
        pruneExpired(now);
        return consume(accountWindows, safeKey(address), MAX_ACCOUNT_ATTEMPTS, now);
    }

    synchronized boolean allow(String address, String normalizedEmail) {
        Instant now = clock.instant();
        pruneExpired(now);
        String ipKey = safeKey(address);
        String accountKey = ipKey + "|" + safeKey(normalizedEmail);
        if (!canConsume(ipWindows, ipKey, MAX_IP_ATTEMPTS)) return false;
        if (!canConsume(accountWindows, accountKey, MAX_ACCOUNT_ATTEMPTS)) return false;
        increment(ipWindows, ipKey, now);
        increment(accountWindows, accountKey, now);
        return true;
    }

    private void pruneExpired(Instant now) {
        accountWindows.entrySet().removeIf(entry -> !entry.getValue().until().isAfter(now));
        ipWindows.entrySet().removeIf(entry -> !entry.getValue().until().isAfter(now));
    }

    private static boolean canConsume(Map<String, Window> map, String key, int maxAttempts) {
        Window window = map.get(key);
        if (window == null) return map.size() < MAX_ENTRIES;
        return window.attempts() < maxAttempts;
    }

    private static boolean consume(Map<String, Window> map, String key, int maxAttempts, Instant now) {
        if (!canConsume(map, key, maxAttempts)) return false;
        increment(map, key, now);
        return true;
    }

    private static void increment(Map<String, Window> map, String key, Instant now) {
        Window window = map.get(key);
        if (window == null) {
            map.put(key, new Window(now.plus(WINDOW_DURATION), 1));
        } else {
            map.put(key, new Window(window.until(), window.attempts() + 1));
        }
    }

    private static String safeKey(String value) {
        return value == null ? "" : value;
    }

    private record Window(Instant until, int attempts) {}
}
