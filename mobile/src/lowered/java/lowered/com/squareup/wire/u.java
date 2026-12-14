package lowered.com.squareup.wire;

/** com.squareup.wire.u */
public final class u {
    /** Lcom/squareup/wire/u$a; */
    public static Object b;
    /** LZ8/c; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.squareup.wire.u$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.u$a) o0).$init(o1);
        api.com.squareup.wire.u.b = o0;
        return;
    }

    /** <init>(LZ8/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.squareup.wire.u) self).a = arg1;
        return;
    }

    /** a(LZ8/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.squareup.wire.u) self).a;
        ((api.Z8.c) o0).K0(arg1);
        return;
    }

    /** b(I)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.u) self).a;
        ((api.Z8.c) o0).H(arg1);
        return;
    }

    /** c(J)V */
    public static void c(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.u) self).a;
        ((api.Z8.c) o0).C(arg1);
        return;
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.squareup.wire.u) self).g(arg1);
                    block = 3; continue;
                case 2:
                    l0 = (long) arg1;
                    ((api.com.squareup.wire.u) self).h(l0);
                case 3:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.squareup.wire.u) self).a;
        ((api.Z8.c) o0).b0(arg1);
        return;
    }

    /** f(ILcom/squareup/wire/d;)V */
    public static void f(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.com.squareup.wire.u.b;
        arg1 = ((api.com.squareup.wire.u$a) o0).f(arg1, arg2);
        ((api.com.squareup.wire.u) self).g(arg1);
        return;
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & -128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.u) self).a;
                    i1 = arg1 & 127;
                    i1 = i1 | 128;
                    ((api.Z8.c) o0).J(i1);
                    arg1 = arg1 >>> 7;
                    block = 0; continue;
                case 2:
                    o0 = ((api.com.squareup.wire.u) self).a;
                    ((api.Z8.c) o0).J(arg1);
                    return;
            }
        }
    }

    /** h(J)V */
    public static void h(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -128L;
                    l0 = l0 & arg1;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.u) self).a;
                    i1 = (int) arg1;
                    i1 = i1 & 127;
                    i1 = i1 | 128;
                    ((api.Z8.c) o0).J(i1);
                    i0 = 7;
                    arg1 = arg1 >>> i0;
                    block = 0; continue;
                case 2:
                    o0 = ((api.com.squareup.wire.u) self).a;
                    iA1 = (int) arg1;
                    ((api.Z8.c) o0).J(iA1);
                    return;
            }
        }
    }
}
