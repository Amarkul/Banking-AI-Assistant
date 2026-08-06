package com.ai.tool.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.util.Locale;

@Component
public class CurrentDateTimeTool {

    private final Logger logger = LoggerFactory.getLogger(CurrentDateTimeTool.class);

    public record DateTimeResponse(String date, String time, String dayOfWeek, String timezone) {}


    @Tool(description = "Get the current date and time")
    public DateTimeResponse getCurrentDateTime() {

        logger.info("Fetching current date and time in Asia/Kolkata timezone");

        ZonedDateTime now = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        return new DateTimeResponse(
                now.toLocalDate().toString(),                          // e.g. "2026-08-04"
                now.toLocalTime().withNano(0).toString(),               // e.g. "15:42:10"
                now.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH), // "Tuesday"
                now.getZone().toString()                                // "Asia/Kolkata"
        );
    }

}
