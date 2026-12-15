package lowered.e;

/** AdguardApplication.kt (e.a) */
public final class AdguardApplication {
    /** Le7/g; */
    public static Object processThreading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.e.AdguardApplication$a.e;
        o0 = api.e7.h.b(o0);
        api.e.AdguardApplication.processThreading = o0;
        return;
    }

    /** a()Lm3/m; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.e.AdguardApplication.getProcessThreading();
        return o0;
    }

    /** b()Lm3/m; */
    public static Object getProcessThreading() throws Throwable {
        Object o0 = null;
        o0 = api.e.AdguardApplication.processThreading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.DefaultThreading$m.class);
        return o0;
    }
}
