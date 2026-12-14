package lowered.o2;

/** o2.h0 */
public final class h0 {
    /** LC3/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.o2.f0.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.o2.h0.a = o0;
        return;
    }

    /** a()LC3/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.o2.h0.a;
        return o0;
    }
}
