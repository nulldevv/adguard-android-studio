package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.p0 */
public final class p0 {
    /** Lcom/google/crypto/tink/shaded/protobuf/p0; */
    public static Object f;
    public int a;
    /** [I */
    public int[] b;
    /** [Ljava/lang/Object; */
    public Object[] c;
    public int d;
    public boolean e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p0.$allocate();
        i1 = 0;
        o1 = null;
        o2 = new int[i1];
        o3 = new api.java.lang.Object[i1];
        ((api.com.google.crypto.tink.shaded.protobuf.p0) o0).$init(i1, o2, o3, i1);
        api.com.google.crypto.tink.shaded.protobuf.p0.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = 8;
        o1 = new int[i0];
        o0 = new api.java.lang.Object[i0];
        i2 = 1;
        i3 = 0;
        o3 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).$init(i3, o1, o0, i2);
        return;
    }

    /** <init>(I[I[Ljava/lang/Object;Z)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).d = i0;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b = arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c = arg3;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).e = arg4;
        return;
    }

    /** c()Lcom/google/crypto/tink/shaded/protobuf/p0; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p0.f;
        return o0;
    }

    /** f([II)I */
    public static int f(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg2) { block = 3; continue; }
                case 2:
                    i0 = i0 * 31;
                    i2 = ((int[]) arg1)[i1];
                    i0 = i0 + i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** g([Ljava/lang/Object;I)I */
    public static int g(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg2) { block = 3; continue; }
                case 2:
                    i0 = i0 * 31;
                    o2 = ((Object[]) arg1)[i1];
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/p0;Lcom/google/crypto/tink/shaded/protobuf/p0;)Lcom/google/crypto/tink/shaded/protobuf/p0; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).a;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg2).a;
        i0 = i0 + i1;
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).b;
        o1 = api.java.util.Arrays.copyOf$4(o1, i0);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg2).b;
        i3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).a;
        i4 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg2).a;
        i5 = 0;
        o5 = null;
        api.java.lang.System.arraycopy(o2, i5, o1, i3, i4);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).c;
        o2 = api.java.util.Arrays.copyOf$2(o2, i0);
        o3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg2).c;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).a;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg2).a;
        api.java.lang.System.arraycopy(o3, i5, o2, iA0, iA1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.p0.$allocate();
        iA1 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).$init(i0, o1, o2, iA1);
        return arg1;
    }

    /** k()Lcom/google/crypto/tink/shaded/protobuf/p0; */
    public static Object k() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p0.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.p0) o0).$init();
        return o0;
    }

    /** l([Ljava/lang/Object;[Ljava/lang/Object;I)Z */
    public static int l(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= arg3) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((Object[]) arg2)[i1];
                    i2 = ((api.java.lang.Object) o2).$equals(o3);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** o([I[II)Z */
    public static int o(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= arg3) { block = 5; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    i3 = ((int[]) arg2)[i1];
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** q(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void q(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.u0.a(arg1);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.u0.b(arg1);
                    if (arg1 == 0) { block = 12; continue; }
                case 1:
                    i1 = 1;
                    if (arg1 == i1) { block = 11; continue; }
                case 2:
                    i1 = 2;
                    if (arg1 == i1) { block = 10; continue; }
                case 3:
                    i1 = 3;
                    if (arg1 == i1) { block = 7; continue; }
                case 4:
                    i1 = 5;
                    if (arg1 != i1) { block = 6; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    arg1 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).d(i0, arg1);
                    block = 13; continue;
                case 6:
                    oA0 = api.java.lang.RuntimeException.$allocate();
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.B.e();
                    ((api.java.lang.RuntimeException) oA0).$init$2(arg2);
                    throw (Throwable) oA0;
                case 7:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).k();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.v0$a.ASCENDING;
                    if (oA0 != o1) { block = 9; continue; }
                case 8:
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).v(i0);
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.p0.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) arg2).r(arg3);
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).H(i0);
                    block = 13; continue;
                case 9:
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).H(i0);
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.p0.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) arg2).r(arg3);
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).v(i0);
                    block = 13; continue;
                case 10:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.h.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).C(i0, arg2);
                    block = 13; continue;
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).j(i0, lA0);
                    block = 13; continue;
                case 12:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg3).r(i0, lA0);
                case 13:
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** b(I)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 <= i1) { block = 7; continue; }
                case 1:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    i2 = i1 / 2;
                    i1 = i1 + i2;
                    if (i1 >= arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = i1;
                case 4:
                    i1 = 8;
                    if (arg1 >= i1) { block = 6; continue; }
                case 5:
                    arg1 = i1;
                case 6:
                    o0 = api.java.util.Arrays.copyOf$4(o0, arg1);
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b = o0;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    oA1 = api.java.util.Arrays.copyOf$2(o0, arg1);
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c = oA1;
                case 7:
                    return;
            }
        }
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).d;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    if (i0 >= i2) { block = 17; continue; }
                case 4:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i2 = ((int[]) o2)[i0];
                    i3 = api.com.google.crypto.tink.shaded.protobuf.u0.a(i2);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.u0.b(i2);
                    if (i2 == 0) { block = 15; continue; }
                case 5:
                    i4 = 1;
                    if (i2 == i4) { block = 14; continue; }
                case 6:
                    i4 = 2;
                    if (i2 == i4) { block = 13; continue; }
                case 7:
                    i5 = 3;
                    if (i2 == i5) { block = 12; continue; }
                case 8:
                    i4 = 5;
                    if (i2 != i4) { block = 11; continue; }
                case 9:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.k.m(i3, i2);
                case 10:
                    i1 = i1 + i2;
                    block = 16; continue;
                case 11:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.B.e();
                    ((api.java.lang.IllegalStateException) o0).$init$2(o1);
                    throw (Throwable) o0;
                case 12:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.k.T(i3);
                    i2 = i2 * i4;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o3 = ((Object[]) o3)[i0];
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.p0.class);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) o3).d();
                    i2 = i2 + i3;
                    block = 10; continue;
                case 13:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.h.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.k.g(i3, o2);
                    block = 10; continue;
                case 14:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    l4 = ((api.java.lang.Long) o2).longValue();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.k.o(i3, l4);
                    block = 10; continue;
                case 15:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    l4 = ((api.java.lang.Long) o2).longValue();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.k.W(i3, l4);
                    block = 10; continue;
                case 16:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 17:
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) self).d = i1;
                    return i1;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).d;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    if (i0 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i2 = ((int[]) o2)[i0];
                    i2 = api.com.google.crypto.tink.shaded.protobuf.u0.a(i2);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o3 = ((Object[]) o3)[i0];
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.h.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.k.I(i2, o3);
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) self).d = i1;
                    return i1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.p0 ? 1 : 0);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.p0.class);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).a;
                    if (i2 != i3) { block = 11; continue; }
                case 7:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).b;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.p0.o(o3, o4, i2);
                    if (i2 == 0) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).c;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.p0.l(o2, arg1, i3);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    return i0;
                case 11:
                    return i1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).e = i0;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
        i1 = 527;
        i1 = i1 + i0;
        i1 = i1 * 31;
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
        i0 = api.com.google.crypto.tink.shaded.protobuf.p0.f(o2, i0);
        i1 = i1 + i0;
        i1 = i1 * 31;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
        i2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
        i0 = api.com.google.crypto.tink.shaded.protobuf.p0.g(o0, i2);
        i1 = i1 + i0;
        return i1;
    }

    /** i(Lcom/google/crypto/tink/shaded/protobuf/p0;)Lcom/google/crypto/tink/shaded/protobuf/p0; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.p0.c();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).a;
                    i0 = i0 + i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).b;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).a;
                    i5 = 0;
                    o5 = null;
                    api.java.lang.System.arraycopy(o1, i5, o2, i3, i4);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).c;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) arg1).a;
                    api.java.lang.System.arraycopy(o1, i5, o2, i3, iA1);
                    ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a = i0;
                    return self;
            }
        }
    }

    /** m(Ljava/lang/StringBuilder;I)V */
    public static void m(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i1 = ((int[]) o1)[i0];
                    i1 = api.com.google.crypto.tink.shaded.protobuf.u0.a(i1);
                    o1 = api.java.lang.String.valueOf$2(i1);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    api.com.google.crypto.tink.shaded.protobuf.U.d(arg1, arg2, o1, o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** n(ILjava/lang/Object;)V */
    public static void n(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a();
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
        i0 = i0 + 1;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
        ((int[]) o0)[i1] = arg1;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
        ((Object[]) oA1)[i1] = arg2;
        i1 = i1 + 1;
        ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a = i1;
        return;
    }

    /** p(Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.v0) arg1).k();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.v0$a.DESCENDING;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i1 = ((int[]) o1)[i0];
                    i1 = api.com.google.crypto.tink.shaded.protobuf.u0.a(i1);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg1).c(i1, o2);
                    i0 = i0 + -1;
                    block = 2; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i1 = ((int[]) o1)[i0];
                    i1 = api.com.google.crypto.tink.shaded.protobuf.u0.a(i1);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    ((api.com.google.crypto.tink.shaded.protobuf.v0) arg1).c(i1, o2);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** r(Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.v0) arg1).k();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.v0$a.ASCENDING;
                    if (o0 != o1) { block = 6; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    if (i0 >= i1) { block = 9; continue; }
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i1 = ((int[]) o1)[i0];
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    api.com.google.crypto.tink.shaded.protobuf.p0.q(i1, o2, arg1);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).a;
                    i0 = i0 + -1;
                case 7:
                    if (i0 < 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).b;
                    i1 = ((int[]) o1)[i0];
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.p0) self).c;
                    o2 = ((Object[]) o2)[i0];
                    api.com.google.crypto.tink.shaded.protobuf.p0.q(i1, o2, arg1);
                    i0 = i0 + -1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }
}
