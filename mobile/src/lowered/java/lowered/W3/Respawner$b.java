package lowered.W3;

/** Respawner.kt (W3.f$b) */
public final class Respawner$b {
    /** Ljava/lang/Throwable; */
    public Object e;

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W3.Respawner$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.W3.Respawner$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W3.Respawner$b) self).e;
        o0 = api.m3.ReportedFailures$G.b(o0);
        throw (Throwable) o0;
    }
}
