package m2;

/** CacheExpire.kt */
public final class b$c extends m2.b {
    public static final m2.b$c b;

    static {
        m2.b$c item = new m2.b$c();
        b = item;
    }

    public b$c() {
        super(0L, (kotlin.jvm.internal.h) null);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof m2.b$c;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x28cd4fd4;
    }

    public String toString() {
        return "NoCache";
    }
}
