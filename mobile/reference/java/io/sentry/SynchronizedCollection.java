package io.sentry;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: io.sentry.S2, reason: use source file name */
/* JADX INFO: compiled from: SynchronizedCollection.java */
/* JADX INFO: loaded from: classes3.dex */
public class SynchronizedCollection<E> implements Collection<E>, Serializable {

    /* JADX INFO: renamed from: e */
    public final Collection<E> f34089e;

    /* JADX INFO: renamed from: i */
    public final Object f34090i;

    public SynchronizedCollection(Collection<E> collection) {
        if (collection == null) {
            throw new NullPointerException("Collection must not be null.");
        }
        this.f34089e = collection;
        this.f34090i = this;
    }

    /* JADX INFO: renamed from: a */
    public Collection<E> mo30356a() {
        return this.f34089e;
    }

    @Override // java.util.Collection
    public boolean add(E e10) {
        boolean zAdd;
        synchronized (this.f34090i) {
            zAdd = mo30356a().add(e10);
        }
        return zAdd;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        boolean zAddAll;
        synchronized (this.f34090i) {
            zAddAll = mo30356a().addAll(collection);
        }
        return zAddAll;
    }

    @Override // java.util.Collection
    public void clear() {
        synchronized (this.f34090i) {
            mo30356a().clear();
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        boolean zContains;
        synchronized (this.f34090i) {
            zContains = mo30356a().contains(obj);
        }
        return zContains;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        boolean zContainsAll;
        synchronized (this.f34090i) {
            zContainsAll = mo30356a().containsAll(collection);
        }
        return zContainsAll;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f34090i) {
            zIsEmpty = mo30356a().isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return mo30356a().iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove;
        synchronized (this.f34090i) {
            zRemove = mo30356a().remove(obj);
        }
        return zRemove;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll;
        synchronized (this.f34090i) {
            zRemoveAll = mo30356a().removeAll(collection);
        }
        return zRemoveAll;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll;
        synchronized (this.f34090i) {
            zRetainAll = mo30356a().retainAll(collection);
        }
        return zRetainAll;
    }

    @Override // java.util.Collection
    public int size() {
        int size;
        synchronized (this.f34090i) {
            size = mo30356a().size();
        }
        return size;
    }

    public String toString() {
        String string;
        synchronized (this.f34090i) {
            string = mo30356a().toString();
        }
        return string;
    }
}
