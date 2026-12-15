package io.sentry;

import java.util.Date;

/** SentryNanotimeDate.java */
public final class k2 extends z1 {
    public final Date e;
    public final long i;

    public k2() {
        this(j.c(), System.nanoTime());
    }

    public k2(Date date, long number) {
        this.e = date;
        this.i = number;
    }

    public int c(z1 value) {
        if (value instanceof k2) {
            k2 value2 = (k2)value;
            long time = this.e.getTime();
            long time2 = value2.e.getTime();
            return time == time2 ? Long.valueOf(this.i).compareTo(value2.i) : Long.valueOf(time).compareTo(time2);
        } else {
            return super.c(value);
        }
    }

    public int compareTo(Object value) {
        return this.c((z1)value);
    }

    public long d(z1 value) {
        if (value instanceof k2) {
            k2 value2 = (k2)value;
            return this.i - value2.i;
        } else {
            return super.d(value);
        }
    }

    public long i(z1 value) {
        if (value != null && value instanceof k2) {
            k2 value2 = (k2)value;
            return this.c(value) < 0 ? this.k(this, value2) : this.k(value2, this);
        } else {
            return super.i(value);
        }
    }

    public long j() {
        return j.a(this.e);
    }

    public final long k(k2 value, k2 value2) {
        long number = value2.i;
        long number2 = value.i;
        return value.j() + (number - number2);
    }
}
