package EVMS.acceleo.services;

import java.time.format.DateTimeFormatter;
import java.util.Date;

/** Formats model values as SQLite literals. */
public class SqlServices {
    public String quote(String value) {
        return "'" + value.replace("'", "''") + "'";
    }

    public String formatDate(Date value) {
        return quote(DateTimeFormatter.ISO_INSTANT.format(value.toInstant()));
    }
}
