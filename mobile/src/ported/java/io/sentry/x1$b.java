package io.sentry;

/** SentryClient.java */
public final class x1$b implements java.util.Comparator {
    public x1$b() {}

    public x1$b(io.sentry.x1$a item) {
        this();
    }

    public int a(io.sentry.e item, io.sentry.e item2) {
        java.util.Date date = item.k();
        java.util.Date date2 = item2.k();
        return date.compareTo(date2);
    }

    public int compare(Object object, Object object2) {
        io.sentry.e item = (io.sentry.e) object;
        io.sentry.e item2 = (io.sentry.e) object2;
        return this.a(item, item2);
    }
}
