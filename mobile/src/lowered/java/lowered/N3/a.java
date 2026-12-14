package lowered.N3;

/** N3.a */
public final class a {
    /** LN3/a; */
    public static Object a;
    /** LC3/n; */
    public static Object b;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N3.a.$allocate();
        ((api.N3.a) o0).$init();
        api.N3.a.a = o0;
        o0 = api.C3.q.a;
        o1 = api.N3.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.N3.a.b = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        i1 = 1100;
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init(i1);
        api.N3.a.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(I)Z */
    public static int a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N3.a.c;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
                    if (arg1 < i0) { block = 23; continue; }
                case 1:
                    i0 = 49151;
                    if (arg1 > i0) { block = 23; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        o1 = api.java.net.ServerSocket.$allocate();
                        ((api.java.net.ServerSocket) o1).$init(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    i2 = 1;
                case 5:
                    try {
                        ((api.java.net.ServerSocket) o1).setReuseAddress(i2);
                        o3 = api.java.net.DatagramSocket.$allocate();
                        ((api.java.net.DatagramSocket) o3).$init(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        ((api.java.net.DatagramSocket) o3).setReuseAddress(i2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    ((api.java.net.DatagramSocket) o3).close();
                    api.x3.f.a(o1);
                    return i2;
                case 8:
                    oA1 = caughtError;
                    o0 = o3;
                    block = 13; continue;
                case 9:
                    o0 = o3;
                    block = 18; continue;
                case 10:
                    oA1 = caughtError;
                    block = 13; continue;
                case 11:
                    oA1 = caughtError;
                    o1 = o0;
                    block = 13; continue;
                case 12:
                    o1 = o0;
                    block = 18; continue;
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.java.net.DatagramSocket) o0).close();
                case 15:
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    api.x3.f.a(o1);
                case 17:
                    throw (Throwable) oA1;
                case 18:
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.java.net.DatagramSocket) o0).close();
                case 20:
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    api.x3.f.a(o1);
                case 22:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 23:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid start currentMinPort: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.N3.a.c;
                        i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
                        i1 = ((api.N3.a) self).c(i1);
                        i2 = i1 + 1;
                        ((api.java.util.concurrent.atomic.AtomicInteger) o0).set(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i1;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(I)I */
    public static int c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.N3.a.c;
                        i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
                        if (arg1 < i0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i0 = 49151;
                        if (arg1 > i0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i0 = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i1 = 49152;
                        if (i0 >= i1) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i1 = ((api.N3.a) self).a(i0);
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o1 = api.N3.a.b;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "getNextAvailable(";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        oA1 = ") -> ";
                        ((api.java.lang.StringBuilder) o2).append(oA1);
                        ((api.java.lang.StringBuilder) o2).append(i0);
                        oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).info(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 8:
                    oA1 = caughtError;
                    block = 12; continue;
                case 9:
                    i0 = i0 + 1;
                    block = 4; continue;
                case 10:
                    try {
                        o0 = api.java.util.NoSuchElementException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Could not find an available port above ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.util.NoSuchElementException) o0).$init(oA1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "From port number not in valid range: ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                        o0 = api.java.lang.IllegalArgumentException.$allocate();
                        oA1 = ((api.java.lang.Object) oA1).$toString();
                        ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
