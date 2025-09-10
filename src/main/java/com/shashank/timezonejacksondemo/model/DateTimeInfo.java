package com.shashank.timezonejacksondemo.model;

public record DateTimeInfo(
        String zoneId,
        String offset,
        String currentDate,
        String currentDateTime,
        long epochSecond
) {}
