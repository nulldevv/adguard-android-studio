package lowered.e;

/** AdguardApplication.kt (e.a) */
public final class AdguardApplication {
    /** Lm6/g; */
    public static Object processThreading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.e.AdguardApplication$a.e;
        o0 = api.m6.h.a(o0);
        api.e.AdguardApplication.processThreading = o0;
        return;
    }

    /** a()Lp2/l; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.e.AdguardApplication.getProcessThreading();
        return o0;
    }

    /** b()Lp2/l; */
    public static Object getProcessThreading() throws Throwable {
        Object o0 = null;
        o0 = api.e.AdguardApplication.processThreading;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.DefaultThreading$l.class);
        return o0;
    }
}
