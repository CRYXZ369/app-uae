package mx.edu.uae.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

class SecurityHeadersFilterTest {
    @Test
    void addsSecurityHeadersAndHstsOnlyWhenSecure() throws Exception {
        SecurityHeadersFilter filter = new SecurityHeadersFilter();

        MockHttpServletRequest httpRequest = new MockHttpServletRequest();
        MockHttpServletResponse httpResponse = new MockHttpServletResponse();
        filter.doFilter(httpRequest, httpResponse, new MockFilterChain());
        assertEquals("nosniff", httpResponse.getHeader("X-Content-Type-Options"));
        assertEquals("DENY", httpResponse.getHeader("X-Frame-Options"));
        assertEquals("no-referrer", httpResponse.getHeader("Referrer-Policy"));
        assertEquals("geolocation=(), microphone=(), camera=()", httpResponse.getHeader("Permissions-Policy"));
        assertEquals("default-src 'none'; frame-ancestors 'none'", httpResponse.getHeader("Content-Security-Policy"));
        assertNull(httpResponse.getHeader("Strict-Transport-Security"));

        MockHttpServletRequest httpsRequest = new MockHttpServletRequest();
        httpsRequest.setSecure(true);
        MockHttpServletResponse httpsResponse = new MockHttpServletResponse();
        filter.doFilter(httpsRequest, httpsResponse, new MockFilterChain());
        assertEquals("max-age=31536000; includeSubDomains", httpsResponse.getHeader("Strict-Transport-Security"));
    }
}
