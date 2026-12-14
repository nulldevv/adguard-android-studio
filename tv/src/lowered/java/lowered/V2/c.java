package lowered.V2;

/** V2.c */
public final class c {
    /** LF2/n; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F2.q.a;
        o1 = api.V2.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.V2.c.a = o0;
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.V2.c.a;
        return o0;
    }
}
