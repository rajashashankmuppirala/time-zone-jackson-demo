package com.shashank.timezonejacksondemo.service;

import com.shashank.timezonejacksondemo.model.DateTimeInfo;
import com.shashank.timezonejacksondemo.time.ZoneContext;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Service
public class DateTimeService {

    public DateTimeInfo getCurrentDateTimeInfo() {
        ZoneId zone = ZoneContext.getZoneId();
        if (zone == null) {
            // Should not occur for HTTP requests since filter sets it;
            // minimal safe fallback to ensure service works in non-web contexts.
            zone = ZoneId.systemDefault();
        }

        ZonedDateTime now = ZonedDateTime.now(zone);
        return new DateTimeInfo(
                zone.getId(),
                now.getOffset().getId(),
                now.toLocalDate().toString(),
                now.toOffsetDateTime().toString(),
                now.toEpochSecond()
        );
    }
}
