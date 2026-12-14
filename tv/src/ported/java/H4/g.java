package H4;

/** TruncateUnit.kt */
public final class g implements H4.n {
    public static final H4.g a;

    static {
        H4.g item = new H4.g();
        a = item;
    }

    public g() {}

    public long a(long value) {
        H4.m item = H4.m.a;
        kotlinx.datetime.TimeZone timeZone = item.a();
        kotlinx.datetime.Instant$Companion companion = kotlinx.datetime.Instant.Companion;
        kotlinx.datetime.Instant instant = companion.fromEpochMilliseconds(value);
        kotlinx.datetime.LocalDateTime localDateTime = kotlinx.datetime.TimeZoneKt.toLocalDateTime(instant, timeZone);
        int value2 = localDateTime.getYear();
        java.time.Month month = localDateTime.getMonth();
        int value3 = localDateTime.getDayOfMonth();
        kotlinx.datetime.LocalDateTime localDateTime2 = new kotlinx.datetime.LocalDateTime(value2, month, value3, 0, 0, 0, 0);
        kotlinx.datetime.Instant instant2 = kotlinx.datetime.TimeZoneKt.toInstant(localDateTime2, timeZone);
        return instant2.toEpochMilliseconds();
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H4.g;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1636900295;
    }

    public String toString() {
        return "OneDayUnit";
    }
}
