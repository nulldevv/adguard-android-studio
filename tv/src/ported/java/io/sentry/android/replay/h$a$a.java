package io.sentry.android.replay;

/** Comparisons.kt */
public final class h$a$a implements java.util.Comparator {
    public h$a$a() {}

    public final int compare(Object object, Object object2) {
        io.sentry.android.replay.i item = (io.sentry.android.replay.i) object;
        long value = item.c();
        Long item2 = Long.valueOf(value);
        io.sentry.android.replay.i item3 = (io.sentry.android.replay.i) object2;
        long value2 = item3.c();
        Long item4 = Long.valueOf(value2);
        return q6.a.d((Comparable) item2, (Comparable) item4);
    }
}
