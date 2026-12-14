package o1;

/** CallToBuyLicenseNotification.kt */
public final class b implements a3.b {
    public static final o1.b$a i;
    public long e;

    static {
        o1.b$a item = new o1.b$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public b(long value) {
        this.e = value;
    }

    public final long a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o1.b;
            if (flag) {
                o1.b item = (o1.b) object;
                long value = this.e;
                long value2 = item.e;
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
        long value = this.e;
        return Long.hashCode(value);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        long value = this.e;
        Long item = Long.valueOf(value);
        view.c("time", item);
    }

    public String toString() {
        long value = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CallToBuyLicenseNotification(time=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
