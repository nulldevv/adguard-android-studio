package p306f6;

import java.util.concurrent.atomic.AtomicReference;
import p336i6.SimpleQueue;

/* JADX INFO: renamed from: f6.a, reason: use source file name */
/* JADX INFO: compiled from: MpscLinkedQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MpscLinkedQueue<T> implements SimpleQueue {

    /* JADX INFO: renamed from: e */
    public final AtomicReference<a<T>> f13227e = new AtomicReference<>();

    /* JADX INFO: renamed from: i */
    public final AtomicReference<a<T>> f13228i = new AtomicReference<>();

    /* JADX INFO: renamed from: f6.a$a */
    /* JADX INFO: compiled from: MpscLinkedQueue.java */
    public static final class a<E> extends AtomicReference<a<E>> {

        /* JADX INFO: renamed from: e */
        public E f13229e;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public E m14929a() {
            E eM14930b = m14930b();
            m14933e(null);
            return eM14930b;
        }

        /* JADX INFO: renamed from: b */
        public E m14930b() {
            return this.f13229e;
        }

        /* JADX INFO: renamed from: c */
        public a<E> m14931c() {
            return get();
        }

        /* JADX INFO: renamed from: d */
        public void m14932d(a<E> aVar) {
            lazySet(aVar);
        }

        /* JADX INFO: renamed from: e */
        public void m14933e(E e9) {
            this.f13229e = e9;
        }

        public a(E e9) {
            m14933e(e9);
        }
    }

    public MpscLinkedQueue() {
        a<T> aVar = new a<>();
        m14927d(aVar);
        m14928e(aVar);
    }

    /* JADX INFO: renamed from: a */
    public a<T> m14924a() {
        return this.f13228i.get();
    }

    /* JADX INFO: renamed from: b */
    public a<T> m14925b() {
        return this.f13228i.get();
    }

    /* JADX INFO: renamed from: c */
    public a<T> m14926c() {
        return this.f13227e.get();
    }

    @Override // p336i6.SimpleQueue
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    /* JADX INFO: renamed from: d */
    public void m14927d(a<T> aVar) {
        this.f13228i.lazySet(aVar);
    }

    /* JADX INFO: renamed from: e */
    public a<T> m14928e(a<T> aVar) {
        return this.f13227e.getAndSet(aVar);
    }

    @Override // p336i6.SimpleQueue
    public boolean isEmpty() {
        return m14925b() == m14926c();
    }

    @Override // p336i6.SimpleQueue
    public boolean offer(T t9) {
        if (t9 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>(t9);
        m14928e(aVar).m14932d(aVar);
        return true;
    }

    @Override // p336i6.SimpleQueue
    public T poll() {
        a<T> aVarM14931c;
        a<T> aVarM14924a = m14924a();
        a<T> aVarM14931c2 = aVarM14924a.m14931c();
        if (aVarM14931c2 != null) {
            T tM14929a = aVarM14931c2.m14929a();
            m14927d(aVarM14931c2);
            return tM14929a;
        }
        if (aVarM14924a == m14926c()) {
            return null;
        }
        do {
            aVarM14931c = aVarM14924a.m14931c();
        } while (aVarM14931c == null);
        T tM14929a2 = aVarM14931c.m14929a();
        m14927d(aVarM14931c);
        return tM14929a2;
    }
}
