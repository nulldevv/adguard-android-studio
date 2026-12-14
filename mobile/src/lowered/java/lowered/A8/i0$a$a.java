package lowered.A8;

/** A8.i0$a$a */
public final class i0$a$a {
    /** Ljava/util/Map; */
    public Object d;
    public boolean e;

    /** <init>(Ljava/util/Map;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.A8.i0$a$a) self).d = arg1;
        ((api.A8.i0$a$a) self).e = arg2;
        ((api.A8.i0) self).$init();
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A8.i0$a$a) self).e;
        return i0;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.A8.i0$a$a) self).d;
        i0 = ((api.java.util.Map) o0).isEmpty();
        return i0;
    }

    /** k(LA8/h0;)LA8/l0; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.A8.i0$a$a) self).d;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.A8.l0.class);
        return arg1;
    }
}
