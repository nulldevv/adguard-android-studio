package lowered.e;

/** e.a */
public final class a {
    /** Lm6/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.e.a$a.e;
        o0 = api.m6.h.a(o0);
        api.e.a.a = o0;
        return;
    }

    /** a()Lp2/l; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.e.a.b();
        return o0;
    }

    /** b()Lp2/l; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.e.a.a;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.l.class);
        return o0;
    }
}
