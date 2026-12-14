package z1;

/** CallToBuyLicenseNotification.kt */
public final class b implements X3.b {
    public static final z1.b$a i;
    public long e;

    static {
        z1.b$a item = new z1.b$a((kotlin.jvm.internal.h) null);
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
            boolean flag = object instanceof z1.b;
            if (flag) {
                z1.b item = (z1.b) object;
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

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        long value = this.e;
        Long item = Long.valueOf(value);
        view.f("time", item);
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
