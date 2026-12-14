package y1;

/** NativeStackEventsListener.kt */
public final class h$b {
    public long a;
    public long b;

    public h$b(long value, long value2) {
        this.a = value;
        this.b = value2;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.b;
    }

    public final long d() {
        return this.a;
    }

    public final void e(long value) {
        this.b = value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof y1.h$b;
            if (flag) {
                y1.h$b item = (y1.h$b) object;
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

    public final void f(long value) {
        this.a = value;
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
        long value = this.a;
        long value2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrafficStatistic(sent=");
        stringBuilder.append(value);
        stringBuilder.append(", received=");
        stringBuilder.append(value2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
