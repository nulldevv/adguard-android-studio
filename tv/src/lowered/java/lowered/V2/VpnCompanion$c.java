package lowered.V2;

/** VpnCompanion.kt (V2.c) */
public final class VpnCompanion$c {
    /** LF2/n; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.V2.VpnCompanion$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.V2.VpnCompanion$c.LOG = o0;
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.V2.VpnCompanion$c.LOG;
        return o0;
    }
}
