package p336i6;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p326h6.Pow2;

/* JADX INFO: renamed from: i6.d, reason: use source file name */
/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SpscLinkedArrayQueue<T> implements SimpleQueue {

    /* JADX INFO: renamed from: p */
    public static final int f13931p = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: q */
    public static final Object f13932q = new Object();

    /* JADX INFO: renamed from: i */
    public int f13934i;

    /* JADX INFO: renamed from: j */
    public long f13935j;

    /* JADX INFO: renamed from: k */
    public final int f13936k;

    /* JADX INFO: renamed from: l */
    public AtomicReferenceArray<Object> f13937l;

    /* JADX INFO: renamed from: m */
    public final int f13938m;

    /* JADX INFO: renamed from: n */
    public AtomicReferenceArray<Object> f13939n;

    /* JADX INFO: renamed from: e */
    public final AtomicLong f13933e = new AtomicLong();

    /* JADX INFO: renamed from: o */
    public final AtomicLong f13940o = new AtomicLong();

    public SpscLinkedArrayQueue(int i9) {
        int iM15375a = Pow2.m15375a(Math.max(8, i9));
        int i10 = iM15375a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM15375a + 1);
        this.f13937l = atomicReferenceArray;
        this.f13936k = i10;
        m15634a(iM15375a);
        this.f13939n = atomicReferenceArray;
        this.f13938m = i10;
        this.f13935j = iM15375a - 2;
        m15644o(0L);
    }

    /* JADX INFO: renamed from: c */
    public static int m15631c(long j9, int i9) {
        return m15630b(((int) j9) & i9);
    }

    /* JADX INFO: renamed from: g */
    public static Object m15632g(AtomicReferenceArray<Object> atomicReferenceArray, int i9) {
        return atomicReferenceArray.get(i9);
    }

    /* JADX INFO: renamed from: m */
    public static void m15633m(AtomicReferenceArray<Object> atomicReferenceArray, int i9, Object obj) {
        atomicReferenceArray.lazySet(i9, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m15634a(int i9) {
        this.f13934i = Math.min(i9 / 4, f13931p);
    }

    @Override // p336i6.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m15635d() {
        return this.f13940o.get();
    }

    /* JADX INFO: renamed from: e */
    public final long m15636e() {
        return this.f13933e.get();
    }

    /* JADX INFO: renamed from: f */
    public final long m15637f() {
        return this.f13940o.get();
    }

    /* JADX INFO: renamed from: h */
    public final AtomicReferenceArray<Object> m15638h(AtomicReferenceArray<Object> atomicReferenceArray, int i9) {
        int iM15630b = m15630b(i9);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m15632g(atomicReferenceArray, iM15630b);
        m15633m(atomicReferenceArray, iM15630b, null);
        return atomicReferenceArray2;
    }

    /* JADX INFO: renamed from: i */
    public final long m15639i() {
        return this.f13933e.get();
    }

    @Override // p336i6.SimpleQueue
    public boolean isEmpty() {
        return m15639i() == m15637f();
    }

    /* JADX INFO: renamed from: j */
    public final T m15640j(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9) {
        this.f13939n = atomicReferenceArray;
        int iM15631c = m15631c(j9, i9);
        T t9 = (T) m15632g(atomicReferenceArray, iM15631c);
        if (t9 != null) {
            m15633m(atomicReferenceArray, iM15631c, null);
            m15642l(j9 + 1);
        }
        return t9;
    }

    /* JADX INFO: renamed from: k */
    public final void m15641k(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9, T t9, long j10) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f13937l = atomicReferenceArray2;
        this.f13935j = (j10 + j9) - 1;
        m15633m(atomicReferenceArray2, i9, t9);
        m15643n(atomicReferenceArray, atomicReferenceArray2);
        m15633m(atomicReferenceArray, i9, f13932q);
        m15644o(j9 + 1);
    }

    /* JADX INFO: renamed from: l */
    public final void m15642l(long j9) {
        this.f13940o.lazySet(j9);
    }

    /* JADX INFO: renamed from: n */
    public final void m15643n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m15633m(atomicReferenceArray, m15630b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* JADX INFO: renamed from: o */
    public final void m15644o(long j9) {
        this.f13933e.lazySet(j9);
    }

    @Override // p336i6.SimpleQueue
    public boolean offer(T t9) {
        if (t9 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f13937l;
        long jM15636e = m15636e();
        int i9 = this.f13936k;
        int iM15631c = m15631c(jM15636e, i9);
        if (jM15636e < this.f13935j) {
            return m15645p(atomicReferenceArray, t9, jM15636e, iM15631c);
        }
        long j9 = ((long) this.f13934i) + jM15636e;
        if (m15632g(atomicReferenceArray, m15631c(j9, i9)) == null) {
            this.f13935j = j9 - 1;
            return m15645p(atomicReferenceArray, t9, jM15636e, iM15631c);
        }
        if (m15632g(atomicReferenceArray, m15631c(1 + jM15636e, i9)) == null) {
            return m15645p(atomicReferenceArray, t9, jM15636e, iM15631c);
        }
        m15641k(atomicReferenceArray, jM15636e, iM15631c, t9, i9);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m15645p(AtomicReferenceArray<Object> atomicReferenceArray, T t9, long j9, int i9) {
        m15633m(atomicReferenceArray, i9, t9);
        m15644o(j9 + 1);
        return true;
    }

    @Override // p336i6.SimpleQueue
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f13939n;
        long jM15635d = m15635d();
        int i9 = this.f13938m;
        int iM15631c = m15631c(jM15635d, i9);
        T t9 = (T) m15632g(atomicReferenceArray, iM15631c);
        boolean z9 = t9 == f13932q;
        if (t9 == null || z9) {
            if (z9) {
                return m15640j(m15638h(atomicReferenceArray, i9 + 1), jM15635d, i9);
            }
            return null;
        }
        m15633m(atomicReferenceArray, iM15631c, null);
        m15642l(jM15635d + 1);
        return t9;
    }

    /* JADX INFO: renamed from: b */
    public static int m15630b(int i9) {
        return i9;
    }
}
