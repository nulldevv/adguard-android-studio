package io.sentry.rrweb;

import io.sentry.rrweb.c;
import io.sentry.util.p;

/** RRWebEvent.java */
public abstract class b {
    public c e;
    public long i;

    public b() {
        this(c.Custom);
    }

    public b(c c4) {
        this.e = c4;
        this.i = System.currentTimeMillis();
    }

    public static c a(b b4) {
        return b4.e;
    }

    public static c b(b b4, c c4) {
        b4.e = c4;
        return c4;
    }

    public static long c(b b4) {
        return b4.i;
    }

    public static long d(b b4, long l3) {
        b4.i = l3;
        return l3;
    }

    public long e() {
        return this.i;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return true;
        }
        if (!(object instanceof b)) {
            return false;
        }
        object = (b)object;
        if (this.i != ((b)object).i || this.e != ((b)object).e) {
            bl = false;
        }
        return bl;
    }

    public void f(long l3) {
        this.i = l3;
    }

    public int hashCode() {
        return p.b((Object[])new Object[]{this.e, this.i});
    }
}
