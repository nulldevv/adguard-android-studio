package p237X6;

import java.util.concurrent.atomic.AtomicReference;
import p268a7.SimpleQueue;

/* JADX INFO: renamed from: X6.a, reason: use source file name */
/* JADX INFO: compiled from: MpscLinkedQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MpscLinkedQueue<T> implements SimpleQueue {

    /* JADX INFO: renamed from: e */
    public final AtomicReference<a<T>> f12219e = new AtomicReference<>();

    /* JADX INFO: renamed from: i */
    public final AtomicReference<a<T>> f12220i = new AtomicReference<>();

    /* JADX INFO: renamed from: X6.a$a */
    /* JADX INFO: compiled from: MpscLinkedQueue.java */
    public static final class a<E> extends AtomicReference<a<E>> {

        /* JADX INFO: renamed from: e */
        public E f12221e;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public E m13570a() {
            E eM13571b = m13571b();
            m13574e(null);
            return eM13571b;
        }

        /* JADX INFO: renamed from: b */
        public E m13571b() {
            return this.f12221e;
        }

        /* JADX INFO: renamed from: c */
        public a<E> m13572c() {
            return get();
        }

        /* JADX INFO: renamed from: d */
        public void m13573d(a<E> aVar) {
            lazySet(aVar);
        }

        /* JADX INFO: renamed from: e */
        public void m13574e(E e10) {
            this.f12221e = e10;
        }

        public a(E e10) {
            m13574e(e10);
        }
    }

    public MpscLinkedQueue() {
        a<T> aVar = new a<>();
        m13568d(aVar);
        m13569e(aVar);
    }

    /* JADX INFO: renamed from: a */
    public a<T> m13565a() {
        return this.f12220i.get();
    }

    /* JADX INFO: renamed from: b */
    public a<T> m13566b() {
        return this.f12220i.get();
    }

    /* JADX INFO: renamed from: c */
    public a<T> m13567c() {
        return this.f12219e.get();
    }

    @Override // p268a7.SimpleQueue
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13568d(a<T> aVar) {
        this.f12220i.lazySet(aVar);
    }

    /* JADX INFO: renamed from: e */
    public a<T> m13569e(a<T> aVar) {
        return this.f12219e.getAndSet(aVar);
    }

    @Override // p268a7.SimpleQueue
    public boolean isEmpty() {
        return m13566b() == m13567c();
    }

    @Override // p268a7.SimpleQueue
    public boolean offer(T t10) {
        if (t10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>(t10);
        m13569e(aVar).m13573d(aVar);
        return true;
    }

    @Override // p268a7.SimpleQueue
    public T poll() {
        a<T> aVarM13572c;
        a<T> aVarM13565a = m13565a();
        a<T> aVarM13572c2 = aVarM13565a.m13572c();
        if (aVarM13572c2 != null) {
            T tM13570a = aVarM13572c2.m13570a();
            m13568d(aVarM13572c2);
            return tM13570a;
        }
        if (aVarM13565a == m13567c()) {
            return null;
        }
        do {
            aVarM13572c = aVarM13565a.m13572c();
        } while (aVarM13572c == null);
        T tM13570a2 = aVarM13572c.m13570a();
        m13568d(aVarM13572c);
        return tM13570a2;
    }
}
