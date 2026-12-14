package L5;

/** TruncateUnit.kt */
public final class h implements L5.n {
    public static final L5.h a;

    static {
        L5.h item = new L5.h();
        a = item;
    }

    public h() {}

    public long a(long value) {
        L5.m item = L5.m.a;
        kotlinx.datetime.TimeZone timeZone = item.a();
        kotlinx.datetime.Instant$Companion companion = kotlinx.datetime.Instant.Companion;
        kotlinx.datetime.Instant instant = companion.fromEpochMilliseconds(value);
        kotlinx.datetime.LocalDateTime localDateTime = kotlinx.datetime.TimeZoneKt.toLocalDateTime(instant, timeZone);
        int value2 = localDateTime.getYear();
        java.time.Month month = localDateTime.getMonth();
        int value3 = localDateTime.getDayOfMonth();
        int value4 = localDateTime.getHour();
        kotlinx.datetime.LocalDateTime localDateTime2 = new kotlinx.datetime.LocalDateTime(value2, month, value3, value4, 0, 0, 0);
        kotlinx.datetime.Instant instant2 = kotlinx.datetime.TimeZoneKt.toInstant(localDateTime2, timeZone);
        return instant2.toEpochMilliseconds();
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L5.h;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1371319889;
    }

    public String toString() {
        return "OneHourUnit";
    }
}
