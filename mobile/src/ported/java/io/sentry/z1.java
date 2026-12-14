package io.sentry;

/** SentryDate.java */
public abstract class z1 implements Comparable {
    public z1() {}

    public int c(io.sentry.z1 item) {
        long value = this.j();
        Long item2 = Long.valueOf(value);
        long value2 = item.j();
        Long item3 = Long.valueOf(value2);
        return item2.compareTo(item3);
    }

    public int compareTo(Object object) {
        io.sentry.z1 item = (io.sentry.z1) object;
        return this.c(item);
    }

    public long d(io.sentry.z1 item) {
        long value = this.j();
        long value2 = item.j();
        return (value - value2);
    }

    public final boolean e(io.sentry.z1 item) {
        long value = this.d(item);
        int value2 = Long.compare(value, 0L);
        if (value2 <= 0) {
            return false;
        }
        return true;
    }

    public final boolean f(io.sentry.z1 item) {
        long value = this.d(item);
        int value2 = Long.compare(value, 0L);
        if (value2 >= 0) {
            return false;
        }
        return true;
    }

    public long i(io.sentry.z1 item) {
        if (item == null) {
            return this.j();
        }
        int value = this.c(item);
        if (value >= 0) {
            return this.j();
        }
        return item.j();
    }

    public abstract long j();
}
