package lowered.M;

/** M.h */
public final class h {
    /** LM/h$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Lr4/b; */
    public Object a;
    /** LX3/c; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M.h$a) o0).$init(o1);
        api.M.h.c = o0;
        o0 = api.C3.q.a;
        o1 = api.M.h.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.M.h.d = o0;
        return;
    }

    /** <init>(Lr4/b;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M.h) self).a = arg1;
        ((api.M.h) self).b = arg2;
        return;
    }

    /** b(LM/h;)LX3/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.M.h) arg1).b;
        return arg1;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.M.h.d;
        return o0;
    }

    /** d(LM/h;LN/a;Ljava/lang/String;Lk0/b;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.M.h) arg1).e(arg2, arg3, arg4);
        return;
    }

    /** a(Ll4/c;Landroid/net/Uri;LQ/d;Ljava/util/List;)Ljava/lang/Integer; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fsAdapter";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "extension";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "terminals";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = api.M.h$b.a;
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 1;
                    if (iA3 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA3 != i0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.M.h) self).a;
                    arg1 = ((api.r4.b) arg3).a(arg1);
                    arg3 = api.M.h.d;
                    o0 = api.M.h$d.$allocate();
                    ((api.M.h$d) o0).$init(self, arg4);
                    arg1 = api.l0.b.a(arg1, arg3, arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    block = 14; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.l4.c) arg1).c(arg2);
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 13; continue; }
                case 5:
                    try {
                        arg3 = api.N8.d.b;
                        arg4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) arg4).$init(arg1, arg3);
                        arg3 = api.q7.o.f(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    api.q7.c.a(arg1, arg2);
                    if (arg3 == null) { block = 13; continue; }
                case 7:
                    arg1 = ((api.M.h) self).b;
                    arg4 = api.M.h$c.e;
                    arg1 = ((api.X3.c) arg1).a(arg3, arg4);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    arg1 = api.M.h.d;
                    arg3 = "SchemeVersion not found for given json";
                    ((api.C3.n) arg1).error(arg3);
                    block = 13; continue;
                case 10:
                    arg2 = caughtError;
                case 11:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    arg3 = caughtError;
                    api.q7.c.a(arg1, arg2);
                    throw (Throwable) arg3;
                case 13:
                    arg1 = arg2;
                case 14:
                    return arg1;
            }
        }
    }

    /** e(LN/a;Ljava/lang/String;Lk0/b;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.M.h.d;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Manifest V2 found but can\'t be deserialized, json:\n ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) arg1).warn(arg2);
                    return;
                case 2:
                    arg2 = "Name";
                    o0 = "Value";
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) arg2, (api.java.lang.String) o0};
                    arg2 = api.f7.q.p(arg2);
                    o0 = api.M.h$e.e;
                    o1 = api.M.h$f.$allocate();
                    ((api.M.h$f) o1).$init(arg3, arg1);
                    api.U3.f.a(arg2, o0, o1);
                    return;
            }
        }
    }
}
