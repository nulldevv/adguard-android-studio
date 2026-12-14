package lowered.e;

/** e.a */
public final class a {
    /** Le7/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.e.a$a.e;
        o0 = api.e7.h.b(o0);
        api.e.a.a = o0;
        return;
    }

    /** a()Lm3/m; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.e.a.b();
        return o0;
    }

    /** b()Lm3/m; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.e.a.a;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.m.class);
        return o0;
    }
}
