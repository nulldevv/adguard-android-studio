package lowered.S3;

/** S3.c */
public final class c {
    /** LC3/n; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.C3.q.a;
        o1 = api.S3.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.S3.c.a = o0;
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.S3.c.a;
        return o0;
    }
}
