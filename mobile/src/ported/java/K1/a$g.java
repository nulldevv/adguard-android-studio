package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$g extends K1.a {
    public final long i;

    public a$g() {
        this(0L, 1, (kotlin.jvm.internal.h) null);
    }

    public a$g(long value) {
        super((kotlin.jvm.internal.h) null);
        this.i = value;
    }

    public a$g(long value, int value2, kotlin.jvm.internal.h item) {
        this(((value2 & 1) != 0 ? 0L : value));
    }

    public final long a() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K1.a$g;
            if (flag) {
                K1.a$g item = (K1.a$g) object;
                long value = this.i;
                long value2 = item.i;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long value = this.i;
        return Long.hashCode(value);
    }

    public String toString() {
        long value = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsRequest(startTime=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
