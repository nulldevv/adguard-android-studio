package L5;

/** TimeRangeUnit.kt */
public abstract class l {
    public static final L5.l$a e;
    public final boolean a;
    public final L5.n b;
    public long c;
    public long d;

    static {
        L5.l$a item = new L5.l$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public l(boolean flag, L5.n truncateUnit) {
        kotlin.jvm.internal.p.g((Object) truncateUnit, "truncateUnit");
        this.a = flag;
        this.b = truncateUnit;
    }

    public final long a(long value, int value2) {
        kotlinx.datetime.Instant$Companion companion = kotlinx.datetime.Instant.Companion;
        kotlinx.datetime.Instant instant = companion.fromEpochMilliseconds(value);
        kotlinx.datetime.DateTimeUnit$Companion companion2 = kotlinx.datetime.DateTimeUnit.Companion;
        kotlinx.datetime.DateTimeUnit$DayBased dayBased = companion2.getDAY();
        L5.m item = L5.m.a;
        kotlinx.datetime.TimeZone timeZone = item.a();
        kotlinx.datetime.Instant instant2 = kotlinx.datetime.InstantJvmKt.plus(instant, value2, (kotlinx.datetime.DateTimeUnit) dayBased, timeZone);
        return instant2.toEpochMilliseconds();
    }

    public final boolean b(long value) {
        long value2 = this.c;
        int value3 = Long.compare(value2, value);
        if (value3 > 0) {
            return false;
        }
        boolean flag = this.a;
        if (!flag) {
            long value4 = this.d;
            int value5 = Long.compare(value, value4);
            if (value5 >= 0) {
                return false;
            }
            return true;
        }
        long value6 = this.d;
        int value7 = Long.compare(value, value6);
        if (value7 > 0) {
            return false;
        }
        return true;
    }

    public final long c() {
        return this.c;
    }

    public final z7.k d() {
        long value = this.c;
        boolean flag = this.a;
        if (!flag) {
            long value2 = this.d;
            long value3 = (value2 - 1L);
            return new z7.k(value, value3);
        }
        long value4 = this.d;
        return new z7.k(value, value4);
    }

    public final long e() {
        return this.d;
    }

    public final L5.n f() {
        return this.b;
    }

    public final void g(long value) {
        this.c = value;
    }

    public final void h(long value) {
        this.d = value;
    }

    public String toString() {
        boolean flag = this.a;
        L5.n item = this.b;
        long value = this.c;
        long value2 = this.d;
        z7.k item2 = this.d();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TimeRangeUnit[inclusiveTo=");
        stringBuilder.append(flag);
        stringBuilder.append(", truncateUnit=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", from=");
        stringBuilder.append(value);
        stringBuilder.append(", to=");
        stringBuilder.append(value2);
        stringBuilder.append(", range=");
        stringBuilder.append((Object) item2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
