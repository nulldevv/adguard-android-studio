package lowered.c1;

/** c1.i */
public final class i {
    /** Lc1/i$a; */
    public static Object e;
    /** LF2/n; */
    public Object a;
    /** LB6/a; */
    public Object b;
    /** Lm2/a; */
    public Object c;
    /** Lm2/a; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.c1.i$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.c1.i$a) o0).$init(o1);
        api.c1.i.e = o0;
        return;
    }

    /** <init>(LF2/n;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "log";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "ip6tablesExecutableFileCode";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c1.i) self).a = arg1;
        ((api.c1.i) self).b = arg2;
        arg1 = api.m2.a.$allocate();
        arg2 = api.m2.b$b.b;
        o5 = api.c1.i$b.$allocate();
        ((api.c1.i$b) o5).$init(self);
        i6 = 6;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        o2 = arg2;
        ((api.m2.a) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.c1.i) self).c = arg1;
        arg1 = api.m2.a.$allocate();
        o4 = api.c1.i$c.$allocate();
        ((api.c1.i$c) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = arg1;
        o1 = arg2;
        ((api.m2.a) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.c1.i) self).d = arg1;
        return;
    }

    /** a(Lc1/i;)LB6/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.c1.i) arg1).b;
        return arg1;
    }

    /** b(Lc1/i;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.c1.i) arg1).e();
        return arg1;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.i) self).a;
                    o1 = "Request \'check whether ip6tables has a nat table\' received";
                    ((api.F2.n) o0).info(o1);
                    o0 = ((api.c1.i) self).c;
                    o0 = ((api.m2.a) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.c1.i) self).a;
                    o2 = "The \'ip6tables\' file is not found, can\'t check";
                    ((api.F2.n) o0).error(o2);
                    return i1;
                case 2:
                    o2 = api.E4.e.a;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " -t nat -L >> /dev/null 2>&1; echo $?";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = ((api.E4.e) o2).b(o0);
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = "\n";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = "0";
                    i0 = api.V7.o.K(o0, o4, i1, i2, o3);
                    return i0;
            }
        }
    }

    /** d()Lm2/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c1.i) self).c;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = "/system/bin/ip";
                    ((api.java.io.File) o0).$init(o1);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.java.io.File) o0).getAbsolutePath();
                    return o0;
            }
        }
    }

    /** f()Lm2/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c1.i) self).d;
        return o0;
    }

    /** g(Ljava/lang/String;LB6/a;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initialFilePath";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "getByteArrayToCopy";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg2 = ((api.B6.a) arg2).invoke();
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.c1.i) self).a;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Byte Array is empty, can\'t to copy it to the \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\' path";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) arg2).warn(arg1);
                    return o2;
                case 4:
                    o1 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) o1).$init(o0);
                    o0 = api.io.sentry.instrumentation.file.l$b.a(o1, o0);
                case 5:
                    try {
                        ((api.java.io.FileOutputStream) o0).write(arg2);
                        ((api.java.io.OutputStream) o0).flush();
                        arg2 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    api.y6.c.a(o0, o2);
                    return arg1;
                case 7:
                    arg1 = caughtError;
                case 8:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    arg2 = caughtError;
                    api.y6.c.a(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
