package io.sentry;

/** DisabledQueue.java */
public final class q extends java.util.AbstractCollection implements java.util.Queue, java.io.Serializable {
    public q() {
        super();
    }

    public boolean add(Object object) {
        return false;
    }

    public void clear() {

    }

    public Object element() {
        return null;
    }

    public boolean isEmpty() {
        return false;
    }

    public java.util.Iterator iterator() {
        io.sentry.q$a item = new io.sentry.q$a(this);
        return item;
    }

    public boolean offer(Object object) {
        return false;
    }

    public Object peek() {
        return null;
    }

    public Object poll() {
        return null;
    }

    public Object remove() {
        java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException("queue is disabled");
        throw noSuchElementException;
    }

    public int size() {
        return 0;
    }
}
