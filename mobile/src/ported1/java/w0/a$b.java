package w0;

/** Adaptation_N88.kt */
public final class a$b {
    public final long a;
    public final long b;

    public a$b(long value, long value2) {
        this.a = value;
        this.b = value2;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof w0.a$b;
            if (flag) {
                w0.a$b item = (w0.a$b) object;
                long value = this.a;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    long value4 = this.b;
                    long value5 = item.b;
                    int value6 = Long.compare(value4, value5);
                    if (value6 == 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long value = this.a;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        long value4 = this.b;
        int value5 = Long.hashCode(value4);
        return (value3 + value5);
    }

    public String toString() {
        kotlinx.datetime.Instant$Companion companion = kotlinx.datetime.Instant.Companion;
        long value = this.a;
        kotlinx.datetime.Instant instant = companion.fromEpochMilliseconds(value);
        kotlinx.datetime.TimeZone$Companion companion2 = kotlinx.datetime.TimeZone.Companion;
        kotlinx.datetime.TimeZone timeZone = companion2.currentSystemDefault();
        kotlinx.datetime.LocalDateTime localDateTime = kotlinx.datetime.TimeZoneKt.toLocalDateTime(instant, timeZone);
        long value2 = this.b;
        kotlinx.datetime.Instant instant2 = companion.fromEpochMilliseconds(value2);
        kotlinx.datetime.TimeZone timeZone2 = companion2.currentSystemDefault();
        kotlinx.datetime.LocalDateTime localDateTime2 = kotlinx.datetime.TimeZoneKt.toLocalDateTime(instant2, timeZone2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TimePeriod(start=");
        stringBuilder.append((Object) localDateTime);
        stringBuilder.append(", end=");
        stringBuilder.append((Object) localDateTime2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
