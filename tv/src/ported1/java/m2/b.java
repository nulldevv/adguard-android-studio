package m2;

/** CacheExpire.kt */
public abstract class b {
    public final long a;

    public b(long value) {
        this.a = value;
    }

    public b(long value, kotlin.jvm.internal.h item) {
        this(value);
    }

    public final long a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof m2.b;
            if (flag) {
                long value = this.a;
                m2.b item = (m2.b) object;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long value = this.a;
        return Long.hashCode(value);
    }
}
