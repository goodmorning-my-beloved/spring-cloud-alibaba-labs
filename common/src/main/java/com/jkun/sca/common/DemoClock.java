package com.jkun.sca.common;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DemoClock {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private DemoClock() {
    }

    public static String now() {
        return LocalDateTime.now().format(FORMATTER);
    }
}
