package io.sentry;

/** DisabledQueue.java */
public class q$a implements java.util.Iterator {
    public final io.sentry.q e;

    public q$a(io.sentry.q item) {
        this.e = item;
    }

    public boolean hasNext() {
        return false;
    }

    public Object next() {
        java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
        throw noSuchElementException;
    }

    public void remove() {
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }
}
