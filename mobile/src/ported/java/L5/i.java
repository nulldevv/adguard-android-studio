package L5;

/** TruncateUnit.kt */
public final class i implements L5.n {
    public static final L5.i a;

    static {
        L5.i item = new L5.i();
        a = item;
    }

    public i() {}

    public long a(long value) {
        L5.m item = L5.m.a;
        kotlinx.datetime.TimeZone timeZone = item.a();
        kotlinx.datetime.Instant$Companion companion = kotlinx.datetime.Instant.Companion;
        kotlinx.datetime.Instant instant = companion.fromEpochMilliseconds(value);
        kotlinx.datetime.LocalDateTime localDateTime = kotlinx.datetime.TimeZoneKt.toLocalDateTime(instant, timeZone);
        int value2 = localDateTime.getYear();
        java.time.Month month = localDateTime.getMonth();
        kotlinx.datetime.LocalDateTime localDateTime2 = new kotlinx.datetime.LocalDateTime(value2, month, 1, 0, 0, 0, 0);
        kotlinx.datetime.Instant instant2 = kotlinx.datetime.TimeZoneKt.toInstant(localDateTime2, timeZone);
        return instant2.toEpochMilliseconds();
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L5.i;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1852074787;
    }

    public String toString() {
        return "OneMonthUnit";
    }
}
