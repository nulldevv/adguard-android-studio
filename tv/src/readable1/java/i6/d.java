package i6;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/** SpscLinkedArrayQueue.java */
public final class d implements c {
    public static final int p = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    public static final Object q = new Object();
    public final AtomicLong e = new AtomicLong();
    public int i;
    public long j;
    public final int k;
    public AtomicReferenceArray l;
    public final int m;
    public AtomicReferenceArray n;
    public final AtomicLong o = new AtomicLong();

    public d(int number) {
        int number2 = h6.d.a(Math.max(8, number));
        number = number2 - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(number2 + 1);
        this.l = atomicReferenceArray;
        this.k = number;
        this.a(number2);
        this.n = atomicReferenceArray;
        this.m = number;
        this.j = number2 - 2;
        this.o(0L);
    }

    public static int b(int number) {
        return number;
    }

    public static int c(long number, int number2) {
        return b((int)number & number2);
    }

    public static Object g(AtomicReferenceArray atomicReferenceArray, int number) {
        return atomicReferenceArray.get(number);
    }

    public static void m(AtomicReferenceArray atomicReferenceArray, int number, Object value) {
        atomicReferenceArray.lazySet(number, value);
    }

    public final void a(int number) {
        this.i = Math.min(number / 4, p);
    }

    public void clear() {
        while (this.poll() != null || !this.isEmpty()) {
        }
    }

    public final long d() {
        return this.o.get();
    }

    public final long e() {
        return this.e.get();
    }

    public final long f() {
        return this.o.get();
    }

    public final AtomicReferenceArray h(AtomicReferenceArray atomicReferenceArray, int number) {
        number = b(number);
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray)g(atomicReferenceArray, number);
        m(atomicReferenceArray, number, null);
        return atomicReferenceArray2;
    }

    public final long i() {
        return this.e.get();
    }

    public boolean isEmpty() {
        boolean flag = this.i() == this.f();

        return flag;
    }

    public final Object j(AtomicReferenceArray atomicReferenceArray, long number, int number2) {
        this.n = atomicReferenceArray;
        number2 = c(number, number2);
        Object value = g(atomicReferenceArray, number2);
        if (value != null) {
            m(atomicReferenceArray, number2, null);
            this.l(number + 1L);
        }

        return value;
    }

    public final void k(AtomicReferenceArray atomicReferenceArray, long number, int number2, Object value, long number3) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.l = atomicReferenceArray2;
        this.j = number3 + number - 1L;
        m(atomicReferenceArray2, number2, value);
        this.n(atomicReferenceArray, atomicReferenceArray2);
        m(atomicReferenceArray, number2, q);
        this.o(number + 1L);
    }

    public final void l(long number) {
        this.o.lazySet(number);
    }

    public final void n(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        m(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    public final void o(long number) {
        this.e.lazySet(number);
    }

    public boolean offer(Object value) {
        if (value != null) {
            AtomicReferenceArray atomicReferenceArray = this.l;
            long number = this.e();
            int number2 = this.k;
            int number3 = c(number, number2);
            if (number < this.j) {
                return this.p(atomicReferenceArray, value, number, number3);
            } else {
                long number4 = this.i + number;
                if (g(atomicReferenceArray, c(number4, number2)) == null) {
                    this.j = number4 - 1L;
                    return this.p(atomicReferenceArray, value, number, number3);
                } else if (g(atomicReferenceArray, c(1L + number, number2)) == null) {
                    return this.p(atomicReferenceArray, value, number, number3);
                } else {
                    this.k(atomicReferenceArray, number, number3, value, number2);
                    return true;
                }
            }
        } else {
            throw new NullPointerException("Null is not a valid element");
        }
    }

    public final boolean p(AtomicReferenceArray atomicReferenceArray, Object value, long number, int number2) {
        m(atomicReferenceArray, number2, value);
        this.o(number + 1L);
        return true;
    }

    public Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.n;
        long number = this.d();
        int number2 = this.m;
        int number3 = c(number, number2);
        Object value = g(atomicReferenceArray, number3);
        boolean flag = value == q;

        if (value != null && !flag) {
            m(atomicReferenceArray, number3, null);
            this.l(number + 1L);
            return value;
        } else {
            return flag ? this.j(this.h(atomicReferenceArray, number2 + 1), number, number2) : null;
        }
    }
}
