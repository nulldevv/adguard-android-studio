package H4;

/** TruncateUnit.kt */
public final class j implements H4.n {
    public static final H4.j a;

    static {
        H4.j item = new H4.j();
        a = item;
    }

    public j() {}

    public long a(long value) {
        H4.m item = H4.m.a;
        kotlinx.datetime.TimeZone timeZone = item.a();
        kotlinx.datetime.Instant$Companion companion = kotlinx.datetime.Instant.Companion;
        kotlinx.datetime.Instant instant = companion.fromEpochMilliseconds(value);
        kotlinx.datetime.LocalDateTime localDateTime = kotlinx.datetime.TimeZoneKt.toLocalDateTime(instant, timeZone);
        int value2 = localDateTime.getYear();
        java.time.Month month = localDateTime.getMonth();
        int value3 = localDateTime.getDayOfMonth();
        int value4 = localDateTime.getHour();
        int value5 = (value4 / 6);
        int value6 = (value5 * 6);
        kotlinx.datetime.LocalDateTime localDateTime2 = new kotlinx.datetime.LocalDateTime(value2, month, value3, value6, 0, 0, 0);
        kotlinx.datetime.Instant instant2 = kotlinx.datetime.TimeZoneKt.toInstant(localDateTime2, timeZone);
        return instant2.toEpochMilliseconds();
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H4.j;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x7384d6f0;
    }

    public String toString() {
        return "SixHoursUnit";
    }
}
