package com.shashank.timezonejacksondemo.web.filter;

import com.shashank.timezonejacksondemo.time.ZoneContext;
import org.springframework.boot.autoconfigure.jackson.JacksonProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.TimeZone;

@Component
public class TimezoneRequestFilter extends OncePerRequestFilter {

    private static final String HEADER_NAME = "x-timezone";
    private final JacksonProperties jacksonProperties;

    public TimezoneRequestFilter(JacksonProperties jacksonProperties) {
        this.jacksonProperties = jacksonProperties;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        ZoneId zone = resolveZone(request.getHeader(HEADER_NAME));
        if (zone == null) {
            zone = getDefaultZoneIdFromProperties();
        }

        try {
            ZoneContext.setZoneId(zone);
            filterChain.doFilter(request, response);
        } finally {
            // Ensure no memory leak in pooled request threads
            ZoneContext.clear();
        }
    }

    private ZoneId getDefaultZoneIdFromProperties() {
        TimeZone tz = jacksonProperties.getTimeZone();
        return (tz != null) ? tz.toZoneId() : ZoneId.of("UTC");
    }

    private ZoneId resolveZone(String zoneString) {
        if (zoneString == null || zoneString.isBlank()) {
            return null;
        }
        String trimmed = zoneString.trim();
        try {
            return ZoneId.of(trimmed);
        } catch (Exception e) {
            try {
                // Support pure offsets like "+02:00" or "Z"
                return ZoneOffset.of(trimmed);
            } catch (Exception ignored) {
                return null;
            }
        }
    }
}
