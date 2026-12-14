package lowered.y2;

/** y2.d */
public final class d {
    /** Ly2/d; */
    public static Object a;
    /** Ly2/i; */
    public static Object b;
    public static String c;
    /** Ljava/util/HashMap; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.y2.d.$allocate();
        ((api.y2.d) o0).$init();
        api.y2.d.a = o0;
        o0 = api.y2.i.$allocate();
        ((api.y2.i) o0).$init();
        api.y2.d.b = o0;
        o0 = "root";
        api.y2.d.c = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.y2.d.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ly2/d;Ljava/lang/String;)Ly2/l; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.y2.d) arg1).e(arg2);
        return arg1;
    }

    /** h(Ly2/d;Ly2/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;ILjava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object oA3 = null;
        int iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA3 = null;
                case 4:
                    ((api.y2.d) arg1).g(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.y2.d) self).d();
        o1 = api.y2.d$a.$allocate();
        ((api.y2.d$a) o1).$init(arg2, arg1);
        arg1 = api.y2.j.a(o0, self, o1);
        return arg1;
    }

    /** c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.y2.d) self).d();
        o1 = api.y2.d$b.$allocate();
        ((api.y2.d$b) o1).$init(arg2, arg1);
        arg1 = api.y2.j.a(o0, self, o1);
        return arg1;
    }

    /** d()Ly2/h; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y2.d.b;
        o0 = ((api.y2.i) o0).a();
        return o0;
    }

    /** e(Ljava/lang/String;)Ly2/l; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.y2.d) self).j(arg1);
                    o0 = api.y2.d.d;
                    o1 = ((api.java.util.Map) o0).get(arg1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.y2.l.$allocate();
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    ((api.y2.l) o1).$init(arg1, o2);
                    ((api.java.util.Map) o0).put(arg1, o1);
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.y2.l.class);
                    return o1;
            }
        }
    }

    /** f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.y2.d) self).d();
        o1 = api.y2.d$c.$allocate();
        ((api.y2.d$c) o1).$init(arg2, arg1);
        arg1 = api.y2.j.a(o0, self, o1);
        return arg1;
    }

    /** g(Ly2/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V */
    public static void g(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = api.y2.e.$allocate();
        ((api.y2.e) o0).$init();
        ((api.kotlin.jvm.functions.Function2) arg4).invoke(o0, arg1);
        arg1 = ((api.y2.d) self).d();
        arg4 = api.y2.d$d.$allocate();
        ((api.y2.d$d) arg4).$init(arg2, o0, arg3);
        api.y2.j.a(arg1, self, arg4);
        return;
    }

    /** i(Ly2/h;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "runtime";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.y2.d.b;
        ((api.y2.i) o0).b(arg1);
        return;
    }

    /** j(Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.y2.d.c;
                case 2:
                    return arg1;
            }
        }
    }
}
