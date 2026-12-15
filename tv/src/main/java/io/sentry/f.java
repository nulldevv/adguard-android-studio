package io.sentry;

import io.sentry.f$a;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/** CircularFifoQueue.java */
public final class f extends AbstractCollection implements Queue,
Serializable {
    public transient Object[] e;
    public transient int i = 0;
    public transient int j = 0;
    public transient boolean k = false;
    public final int l;

    public f() {
        this(32);
    }

    public f(int n3) {
        if (n3 > 0) {
            Object[] objectArray = new Object[n3];
            this.e = objectArray;
            this.l = objectArray.length;
            return;
        }
        throw new IllegalArgumentException("The size must be greater than 0");
    }

    public static int a(f f3) {
        return f3.i;
    }

    public static boolean b(f f3) {
        return f3.k;
    }

    public static boolean c(f f3, boolean bl) {
        f3.k = bl;
        return bl;
    }

    public static int d(f f3) {
        return f3.j;
    }

    public static int e(f f3, int n3) {
        f3.j = n3;
        return n3;
    }

    public static int g(f f3, int n3) {
        return f3.p(n3);
    }

    public static Object[] h(f f3) {
        return f3.e;
    }

    public static int j(f f3) {
        return f3.l;
    }

    public static int k(f f3, int n3) {
        return f3.l(n3);
    }

    public boolean add(Object object) {
        if (object != null) {
            int n3;
            if (this.q()) {
                this.remove();
            }
            Object[] objectArray = this.e;
            int n4 = this.j;
            this.j = n3 = n4 + 1;
            objectArray[n4] = object;
            if (n3 >= this.l) {
                this.j = 0;
            }
            if (this.j == this.i) {
                this.k = true;
            }
            return true;
        }
        throw new NullPointerException("Attempted to add null object to queue");
    }

    public void clear() {
        this.k = false;
        this.i = 0;
        this.j = 0;
        Arrays.fill(this.e, null);
    }

    public Object element() {
        if (!this.isEmpty()) {
            return this.peek();
        }
        throw new NoSuchElementException("queue is empty");
    }

    public boolean isEmpty() {
        boolean bl = this.size() == 0;
        return bl;
    }

    public Iterator iterator() {
        return new f$a(this);
    }

    public final int l(int n3) {
        int n4;
        n3 = n4 = n3 - 1;
        if (n4 < 0) {
            n3 = this.l - 1;
        }
        return n3;
    }

    public boolean offer(Object object) {
        return this.add(object);
    }

    public final int p(int n3) {
        int n4;
        n3 = n4 = n3 + 1;
        if (n4 >= this.l) {
            n3 = 0;
        }
        return n3;
    }

    public Object peek() {
        if (this.isEmpty()) {
            return null;
        }
        return this.e[this.i];
    }

    public Object poll() {
        if (this.isEmpty()) {
            return null;
        }
        return this.remove();
    }

    public boolean q() {
        boolean bl = this.size() == this.l;
        return bl;
    }

    public Object remove() {
        if (!this.isEmpty()) {
            Object[] objectArray = this.e;
            int n3 = this.i;
            Object object = objectArray[n3];
            if (object != null) {
                int n4;
                this.i = n4 = n3 + 1;
                objectArray[n3] = null;
                if (n4 >= this.l) {
                    this.i = 0;
                }
                this.k = false;
            }
            return object;
        }
        throw new NoSuchElementException("queue is empty");
    }

    public int size() {
        int n3 = this.j;
        int n4 = this.i;
        n4 = n3 < n4 ? this.l - n4 + n3 : (n3 == n4 ? (this.k ? this.l : 0) : n3 - n4);
        return n4;
    }
}
