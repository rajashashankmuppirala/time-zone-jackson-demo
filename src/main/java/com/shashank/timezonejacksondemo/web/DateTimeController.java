package com.shashank.timezonejacksondemo.web;

import com.shashank.timezonejacksondemo.model.DateTimeInfo;
import com.shashank.timezonejacksondemo.service.DateTimeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/date-time")
public class DateTimeController {

    private final DateTimeService dateTimeService;

    public DateTimeController(DateTimeService dateTimeService) {
        this.dateTimeService = dateTimeService;
    }

    @Operation(
            summary = "Get current date and time",
            description = "Returns the current date/time and timezone details. "
                    + "If the 'x-timezone' header is provided with a valid IANA timezone (e.g., 'America/New_York') "
                    + "or an offset (e.g., '+02:00' or 'Z'), that timezone is used; "
                    + "otherwise, the default from application properties is used.",
            parameters = {
                    @Parameter(name = "x-timezone", in = ParameterIn.HEADER, required = false,
                            description = "IANA timezone ID or offset. Examples: 'UTC', 'Europe/Paris', '+05:30', 'Z'")
            }
    )
    @GetMapping
    public DateTimeInfo getCurrentDateTime() {
        return dateTimeService.getCurrentDateTimeInfo();
    }
}
