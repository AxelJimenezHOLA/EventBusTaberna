package event;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public abstract class Event {
    private final long timestamp = System.currentTimeMillis();
    public long getTimestamp() {
        return timestamp;
    }

    public String getFormattedDateTime() {
        Instant instant = Instant.ofEpochMilli(getTimestamp());
        LocalDateTime localDateTime = instant.atZone(ZoneId.systemDefault()).toLocalDateTime();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = localDateTime.format(formatter);

        return formattedDateTime;
    }
}