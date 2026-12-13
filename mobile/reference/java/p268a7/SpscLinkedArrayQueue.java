package p268a7;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p257Z6.Pow2;

/* JADX INFO: renamed from: a7.d, reason: use source file name */
/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SpscLinkedArrayQueue<T> implements SimpleQueue {

    /* JADX INFO: renamed from: p */
    public static final int f12924p = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: q */
    public static final Object f12925q = new Object();

    /* JADX INFO: renamed from: i */
    public int f12927i;

    /* JADX INFO: renamed from: j */
    public long f12928j;

    /* JADX INFO: renamed from: k */
    public final int f12929k;

    /* JADX INFO: renamed from: l */
    public AtomicReferenceArray<Object> f12930l;

    /* JADX INFO: renamed from: m */
    public final int f12931m;

    /* JADX INFO: renamed from: n */
    public AtomicReferenceArray<Object> f12932n;

    /* JADX INFO: renamed from: e */
    public final AtomicLong f12926e = new AtomicLong();

    /* JADX INFO: renamed from: o */
    public final AtomicLong f12933o = new AtomicLong();

    public SpscLinkedArrayQueue(int i10) {
        int iM14095a = Pow2.m14095a(Math.max(8, i10));
        int i11 = iM14095a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM14095a + 1);
        this.f12930l = atomicReferenceArray;
        this.f12929k = i11;
        m14399a(iM14095a);
        this.f12932n = atomicReferenceArray;
        this.f12931m = i11;
        this.f12928j = iM14095a - 2;
        m14409o(0L);
    }

    /* JADX INFO: renamed from: c */
    public static int m14396c(long j10, int i10) {
        return m14395b(((int) j10) & i10);
    }

    /* JADX INFO: renamed from: g */
    public static Object m14397g(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        return atomicReferenceArray.get(i10);
    }

    /* JADX INFO: renamed from: m */
    public static void m14398m(AtomicReferenceArray<Object> atomicReferenceArray, int i10, Object obj) {
        atomicReferenceArray.lazySet(i10, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m14399a(int i10) {
        this.f12927i = Math.min(i10 / 4, f12924p);
    }

    @Override // p268a7.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m14400d() {
        return this.f12933o.get();
    }

    /* JADX INFO: renamed from: e */
    public final long m14401e() {
        return this.f12926e.get();
    }

    /* JADX INFO: renamed from: f */
    public final long m14402f() {
        return this.f12933o.get();
    }

    /* JADX INFO: renamed from: h */
    public final AtomicReferenceArray<Object> m14403h(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        int iM14395b = m14395b(i10);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m14397g(atomicReferenceArray, iM14395b);
        m14398m(atomicReferenceArray, iM14395b, null);
        return atomicReferenceArray2;
    }

    /* JADX INFO: renamed from: i */
    public final long m14404i() {
        return this.f12926e.get();
    }

    @Override // p268a7.SimpleQueue
    public boolean isEmpty() {
        return m14404i() == m14402f();
    }

    /* JADX INFO: renamed from: j */
    public final T m14405j(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f12932n = atomicReferenceArray;
        int iM14396c = m14396c(j10, i10);
        T t10 = (T) m14397g(atomicReferenceArray, iM14396c);
        if (t10 != null) {
            m14398m(atomicReferenceArray, iM14396c, null);
            m14407l(j10 + 1);
        }
        return t10;
    }

    /* JADX INFO: renamed from: k */
    public final void m14406k(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10, T t10, long j11) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f12930l = atomicReferenceArray2;
        this.f12928j = (j11 + j10) - 1;
        m14398m(atomicReferenceArray2, i10, t10);
        m14408n(atomicReferenceArray, atomicReferenceArray2);
        m14398m(atomicReferenceArray, i10, f12925q);
        m14409o(j10 + 1);
    }

    /* JADX INFO: renamed from: l */
    public final void m14407l(long j10) {
        this.f12933o.lazySet(j10);
    }

    /* JADX INFO: renamed from: n */
    public final void m14408n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m14398m(atomicReferenceArray, m14395b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* JADX INFO: renamed from: o */
    public final void m14409o(long j10) {
        this.f12926e.lazySet(j10);
    }

    @Override // p268a7.SimpleQueue
    public boolean offer(T t10) {
        if (t10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f12930l;
        long jM14401e = m14401e();
        int i10 = this.f12929k;
        int iM14396c = m14396c(jM14401e, i10);
        if (jM14401e < this.f12928j) {
            return m14410p(atomicReferenceArray, t10, jM14401e, iM14396c);
        }
        long j10 = ((long) this.f12927i) + jM14401e;
        if (m14397g(atomicReferenceArray, m14396c(j10, i10)) == null) {
            this.f12928j = j10 - 1;
            return m14410p(atomicReferenceArray, t10, jM14401e, iM14396c);
        }
        if (m14397g(atomicReferenceArray, m14396c(1 + jM14401e, i10)) == null) {
            return m14410p(atomicReferenceArray, t10, jM14401e, iM14396c);
        }
        m14406k(atomicReferenceArray, jM14401e, iM14396c, t10, i10);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m14410p(AtomicReferenceArray<Object> atomicReferenceArray, T t10, long j10, int i10) {
        m14398m(atomicReferenceArray, i10, t10);
        m14409o(j10 + 1);
        return true;
    }

    @Override // p268a7.SimpleQueue
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f12932n;
        long jM14400d = m14400d();
        int i10 = this.f12931m;
        int iM14396c = m14396c(jM14400d, i10);
        T t10 = (T) m14397g(atomicReferenceArray, iM14396c);
        boolean z9 = t10 == f12925q;
        if (t10 == null || z9) {
            if (z9) {
                return m14405j(m14403h(atomicReferenceArray, i10 + 1), jM14400d, i10);
            }
            return null;
        }
        m14398m(atomicReferenceArray, iM14396c, null);
        m14407l(jM14400d + 1);
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public static int m14395b(int i10) {
        return i10;
    }
}
