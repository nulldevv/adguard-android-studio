package lowered.G2;

/** G2.a$a */
public final class a$a {
    /** LG2/a$a$a; */
    public static Object j;
    public int a;
    /** Ljava/io/File; */
    public Object b;
    public String c;
    /** Lp2/O; */
    public Object d;
    /** Ljava/util/ArrayList; */
    public Object e;
    /** Ljava/io/OutputStream; */
    public Object f;
    public int g;
    public int h;
    /** LG2/a$a$b; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G2.a$a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G2.a$a$a) o0).$init(o1);
        api.G2.a$a.j = o0;
        return;
    }

    /** <init>(ILjava/io/File;Ljava/lang/String;LG2/b;Lp2/O;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "file";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G2.a$a) self).a = arg1;
        ((api.G2.a$a) self).b = arg2;
        ((api.G2.a$a) self).c = arg3;
        ((api.G2.a$a) self).d = arg5;
        oA1 = new api.G2.b[] {(api.G2.b) arg4};
        oA1 = api.n6.q.h(oA1);
        ((api.G2.a$a) self).e = oA1;
        oA1 = api.G2.a$a$b.$allocate();
        ((api.G2.a$a$b) oA1).$init(self);
        ((api.G2.a$a) self).i = oA1;
        return;
    }

    /** a(LG2/a$a;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.G2.a$a) arg1).l();
        return;
    }

    /** b(LG2/a$a;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.G2.a$a) arg1).h;
        return iA0;
    }

    /** c(LG2/a$a;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.G2.a$a) arg1).g;
        return iA0;
    }

    /** d(LG2/a$a;)LG2/a$a$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.G2.a$a) arg1).i;
        return arg1;
    }

    /** e(LG2/a$a;)Ljava/util/ArrayList; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.G2.a$a) arg1).e;
        return arg1;
    }

    /** f(LG2/a$a;)Ljava/io/OutputStream; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.G2.a$a) arg1).f;
        return arg1;
    }

    /** g(LG2/a$a;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G2.a$a) arg1).q(arg2, arg3, arg4);
        return;
    }

    /** h(LG2/a$a;I)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.G2.a$a) arg1).h = arg2;
        return;
    }

    /** i(LG2/a$a;I)V */
    public static void i(Object arg1, int arg2) throws Throwable {
        ((api.G2.a$a) arg1).g = arg2;
        return;
    }

    /** j(LG2/a$a;I)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.G2.a$a) arg1).r(arg2);
        return;
    }

    /** s(LG2/a$a;IILjava/lang/Object;)V */
    public static void s(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    ((api.G2.a$a) arg1).r(arg2);
                    return;
            }
        }
    }

    /** k(LG2/b;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.G2.a$a) self).e;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.G2.a$a) self).f;
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = "stream";
                        api.kotlin.jvm.internal.p.w(o0);
                        i0 = 0;
                        o0 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.G2.a.a;
                    o1 = api.G2.a$a$c.$allocate();
                    o2 = api.G2.a.a();
                    ((api.G2.a$a$c) o1).$init(o2);
                    o2 = ((api.G2.a$a) self).b;
                    o2 = ((api.java.io.File) o2).getAbsolutePath();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to close output stream for file ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.G2.a.d(o0, self, o1, o2);
                case 5:
                    return;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.FileOutputStream.$allocate();
                    o1 = ((api.G2.a$a) self).b;
                    ((api.java.io.FileOutputStream) o0).$init(o1);
                    o0 = api.io.sentry.instrumentation.file.l$b.a(o0, o1);
                    ((api.G2.a$a) self).f = o0;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        api.G2.a$a.s(self, i2, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    ((api.G2.a$a) self).l();
                    throw (Throwable) o0;
            }
        }
    }

    /** n()Ljava/io/File; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G2.a$a) self).b;
        return o0;
    }

    /** o()I */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G2.a$a) self).a;
        return i0;
    }

    /** p()Ljava/lang/String; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G2.a$a) self).c;
        return o0;
    }

    /** q(Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V */
    public static void q(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.G2.b.class);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o0, arg3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** r(I)V */
    public static void r(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G2.a$a) self).d;
        o1 = api.G2.a$a$d.$allocate();
        ((api.G2.a$a$d) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
