package lowered.u9;

/** Header.java (u9.E) */
public final class Header {
    /** Ljava/util/Random; */
    public static Object k;
    public int e;
    public int i;
    /** [I */
    public int[] j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Random.$allocate();
        ((api.java.util.Random) o0).$init();
        api.u9.Header.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.u9.Header) self).i();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.u9.Header) self).i();
        ((api.u9.Header) self).m(arg1);
        return;
    }

    /** <init>(Lu9/s;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.DNSInput) arg1).h();
                    ((api.u9.Header) self).$init(i0);
                    i0 = ((api.u9.DNSInput) arg1).h();
                    ((api.u9.Header) self).i = i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.u9.Header) self).j;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((api.u9.DNSInput) arg1).h();
                    ((int[]) o1)[i0] = i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u9.Header.q(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "invalid flag bit ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append$2(arg1);
                    oA0 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(IIZ)I */
    public static int k(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.u9.Header.a(arg2);
                    i0 = 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 15 - arg2;
                    arg2 = i0 << arg2;
                    arg1 = arg1 | arg2;
                    return arg1;
                case 2:
                    arg2 = 15 - arg2;
                    arg2 = i0 << arg2;
                    arg2 = ~arg2;
                    arg1 = arg1 & arg2;
                    return arg1;
            }
        }
    }

    /** q(I)Z */
    public static int q(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = 15;
                    if (arg1 > i0) { block = 4; continue; }
                case 2:
                    arg1 = api.u9.Flags.a(arg1);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** b(I)I */
    public static int b(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.u9.Header) self).j;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** c(I)Z */
    public static int c(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.u9.Header.a(arg1);
                    i0 = ((api.u9.Header) self).i;
                    arg1 = 15 - arg1;
                    i1 = 1;
                    arg1 = i1 << arg1;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        o0 = api.u9.Header.$allocate();
        ((api.u9.Header) o0).$init();
        i1 = ((api.u9.Header) self).e;
        ((api.u9.Header) o0).e = i1;
        i1 = ((api.u9.Header) self).i;
        ((api.u9.Header) o0).i = i1;
        o1 = ((api.u9.Header) self).j;
        o2 = ((api.u9.Header) o0).j;
        i3 = java.lang.reflect.Array.getLength(o1);
        i4 = 0;
        o4 = null;
        api.java.lang.System.arraycopy(o1, i4, o2, i4, i3);
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u9.Header) self).i;
        return i0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.Header) self).e;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        i0 = ((api.u9.Header) self).e;
                        if (i0 >= 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.u9.Header.k;
                        i1 = 65535;
                        i0 = ((api.java.util.Random) o0).nextInt(i1);
                        ((api.u9.Header) self).e = i0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.u9.Header) self).e;
                        bridge.Runtime.unlock(self);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u9.Header) self).i;
        i0 = i0 >> 11;
        i0 = i0 & 15;
        return i0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u9.Header) self).i;
        i0 = i0 & 15;
        return i0;
    }

    /** h(I)V */
    public static void h(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.Header) self).j;
                    i1 = ((int[]) o0)[arg1];
                    i2 = 65535;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    i1 = i1 + 1;
                    ((int[]) o0)[arg1] = i1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "DNS section count cannot be incremented";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 4;
        o0 = new int[i0];
        ((api.u9.Header) self).j = o0;
        i0 = 0;
        o0 = null;
        ((api.u9.Header) self).i = i0;
        i0 = -1;
        ((api.u9.Header) self).e = i0;
        return;
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 16;
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    i2 = api.u9.Header.q(i1);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.u9.Header) self).c(i1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = api.u9.Flags.b(i1);
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    o2 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        api.u9.Header.a(arg1);
        i0 = ((api.u9.Header) self).i;
        i1 = 1;
        arg1 = api.u9.Header.k(i0, arg1, i1);
        ((api.u9.Header) self).i = arg1;
        return;
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = 65535;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    ((api.u9.Header) self).e = arg1;
                    return;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "DNS message ID ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append$2(arg1);
                    oA1 = " is out of range";
                    ((api.java.lang.StringBuffer) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** n(I)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = 15;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    i0 = ((api.u9.Header) self).i;
                    i1 = 34815;
                    i0 = i0 & i1;
                    arg1 = arg1 << 11;
                    arg1 = arg1 | i0;
                    ((api.u9.Header) self).i = arg1;
                    return;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "DNS Opcode ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append$2(arg1);
                    oA1 = "is out of range";
                    ((api.java.lang.StringBuffer) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** o(I)Ljava/lang/String; */
    public static Object o(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ";; ->>HEADER<<- ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "opcode: ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    i2 = ((api.u9.Header) self).f();
                    o2 = api.u9.Opcode.a(i2);
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = ", status: ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    oA1 = api.u9.Rcode.b(arg1);
                    ((api.java.lang.StringBuffer) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(oA1);
                    oA1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) oA1).$init();
                    o1 = ", id: ";
                    ((api.java.lang.StringBuffer) oA1).append(o1);
                    i1 = ((api.u9.Header) self).e();
                    ((api.java.lang.StringBuffer) oA1).append$2(i1);
                    oA1 = ((api.java.lang.StringBuffer) oA1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(oA1);
                    oA1 = "\n";
                    ((api.java.lang.StringBuffer) o0).append(oA1);
                    oA1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) oA1).$init();
                    o1 = ";; flags: ";
                    ((api.java.lang.StringBuffer) oA1).append(o1);
                    o1 = ((api.u9.Header) self).j();
                    ((api.java.lang.StringBuffer) oA1).append(o1);
                    oA1 = ((api.java.lang.StringBuffer) oA1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(oA1);
                    oA1 = "; ";
                    ((api.java.lang.StringBuffer) o0).append(oA1);
                    arg1 = 0;
                    oA1 = null;
                case 1:
                    i1 = 4;
                    if (arg1 >= i1) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = api.u9.Section.b(arg1);
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o2 = ": ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    i2 = ((api.u9.Header) self).b(arg1);
                    ((api.java.lang.StringBuffer) o1).append$2(i2);
                    o2 = " ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    arg1 = arg1 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.java.lang.StringBuffer) o0).$toString();
                    return oA1;
            }
        }
    }

    /** p(Lu9/u;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.Header) self).e();
                    ((api.u9.DNSOutput) arg1).i(i0);
                    i0 = ((api.u9.Header) self).i;
                    ((api.u9.DNSOutput) arg1).i(i0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.u9.Header) self).j;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    i1 = ((int[]) o1)[i0];
                    ((api.u9.DNSOutput) arg1).i(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.u9.Header) self).g();
        o0 = ((api.u9.Header) self).o(i0);
        return o0;
    }
}
