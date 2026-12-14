package m2;

/** CacheExpire.kt */
public final class b$d extends m2.b {
    public static final m2.b$d b;

    static {
        m2.b$d item = new m2.b$d();
        b = item;
    }

    public b$d() {
        super(120000L, (kotlin.jvm.internal.h) null);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof m2.b$d;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x4b8a8a80;
    }

    public String toString() {
        return "TwoMinutes";
    }
}
