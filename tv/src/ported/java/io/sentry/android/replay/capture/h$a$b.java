package io.sentry.android.replay.capture;

/** Comparisons.kt */
public final class h$a$b implements java.util.Comparator {
    public h$a$b() {}

    public final int compare(Object object, Object object2) {
        io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
        long value = item.e();
        Long item2 = Long.valueOf(value);
        io.sentry.rrweb.b item3 = (io.sentry.rrweb.b) object2;
        long value2 = item3.e();
        Long item4 = Long.valueOf(value2);
        return q6.a.d((Comparable) item2, (Comparable) item4);
    }
}
