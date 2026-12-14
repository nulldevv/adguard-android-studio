package lowered.k0;

/** k0.a */
public abstract class a {
    /** Lk0/a$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    public int a;
    /** Ln4/n; */
    public Object b;

    /** c(Landroid/net/Uri;)LL/j; */
    public abstract Object c(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.a$a) o0).$init(o1);
        api.k0.a.c = o0;
        o0 = api.C3.q.a;
        o1 = api.k0.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.k0.a.d = o0;
        return;
    }

    /** <init>(ILn4/n;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "point";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k0.a) self).a = arg1;
        ((api.k0.a) self).b = arg2;
        return;
    }

    /** a(Landroid/net/Uri;)LL/j; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.k0.a.d;
                case 1:
                    try {
                        arg1 = ((api.k0.a) self).c(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    i1 = ((api.k0.a) self).getId();
                    o2 = ((api.k0.a) self).b();
                    i2 = ((api.n4.n) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The error occurred while loading the cross dimensional ImpEx space, Terminal ID: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o1 = ", Timeline point ID: ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o0).error(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** b()Ln4/n; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k0.a) self).b;
        return o0;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;Ll4/c;)Z */
    public static int d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "path";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "content";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "fsAdapter";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = ((api.l4.c) arg3).s();
                    arg1 = ((api.l4.e) o0).b(arg1);
                    i0 = ((api.l4.c) arg3).o(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.l4.c) arg3).g(arg1);
                case 2:
                    iA1 = ((api.l4.c) arg3).j(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k0.a) self).a;
        return i0;
    }
}
