package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$a extends K1.a {
    public final long i;

    public a$a() {
        this(0L, 1, (kotlin.jvm.internal.h) null);
    }

    public a$a(long value) {
        super((kotlin.jvm.internal.h) null);
        this.i = value;
    }

    public a$a(long value, int value2, kotlin.jvm.internal.h item) {
        this(((value2 & 1) != 0 ? 0L : value));
    }

    public final long a() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K1.a$a;
            if (flag) {
                K1.a$a item = (K1.a$a) object;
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
        stringBuilder.append("BlockedByFirewallRequest(creationTime=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
