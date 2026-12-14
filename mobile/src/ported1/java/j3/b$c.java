package j3;

/** CacheExpire.kt */
public final class b$c extends j3.b {
    public static final j3.b$c b;

    static {
        j3.b$c item = new j3.b$c();
        b = item;
    }

    public b$c() {
        super(0L, (kotlin.jvm.internal.h) null);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof j3.b$c;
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
