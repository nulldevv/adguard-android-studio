package io.sentry;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: io.sentry.S2, reason: use source file name */
/* JADX INFO: compiled from: SynchronizedCollection.java */
/* JADX INFO: loaded from: classes2.dex */
public class SynchronizedCollection<E> implements Collection<E>, Serializable {

    /* JADX INFO: renamed from: e */
    public final Collection<E> f14237e;

    /* JADX INFO: renamed from: i */
    public final Object f14238i;

    public SynchronizedCollection(Collection<E> collection) {
        if (collection == null) {
            throw new NullPointerException("Collection must not be null.");
        }
        this.f14237e = collection;
        this.f14238i = this;
    }

    /* JADX INFO: renamed from: a */
    public Collection<E> mo16176a() {
        return this.f14237e;
    }

    @Override // java.util.Collection
    public boolean add(E e9) {
        boolean zAdd;
        synchronized (this.f14238i) {
            zAdd = mo16176a().add(e9);
        }
        return zAdd;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        boolean zAddAll;
        synchronized (this.f14238i) {
            zAddAll = mo16176a().addAll(collection);
        }
        return zAddAll;
    }

    @Override // java.util.Collection
    public void clear() {
        synchronized (this.f14238i) {
            mo16176a().clear();
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        boolean zContains;
        synchronized (this.f14238i) {
            zContains = mo16176a().contains(obj);
        }
        return zContains;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        boolean zContainsAll;
        synchronized (this.f14238i) {
            zContainsAll = mo16176a().containsAll(collection);
        }
        return zContainsAll;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f14238i) {
            zIsEmpty = mo16176a().isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return mo16176a().iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove;
        synchronized (this.f14238i) {
            zRemove = mo16176a().remove(obj);
        }
        return zRemove;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll;
        synchronized (this.f14238i) {
            zRemoveAll = mo16176a().removeAll(collection);
        }
        return zRemoveAll;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll;
        synchronized (this.f14238i) {
            zRetainAll = mo16176a().retainAll(collection);
        }
        return zRetainAll;
    }

    @Override // java.util.Collection
    public int size() {
        int size;
        synchronized (this.f14238i) {
            size = mo16176a().size();
        }
        return size;
    }

    public String toString() {
        String string;
        synchronized (this.f14238i) {
            string = mo16176a().toString();
        }
        return string;
    }
}
