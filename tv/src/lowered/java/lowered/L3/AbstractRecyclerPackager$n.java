package lowered.L3;

/** AbstractRecyclerPackager.kt (L3.a$n) */
public final class AbstractRecyclerPackager$n {
    /** LO3/a; */
    public Object e;

    /** <init>(LO3/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.L3.AbstractRecyclerPackager$n) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L3.AbstractRecyclerPackager$n) self).e;
        ((api.O3.EventsBundle) o0).b();
        return;
    }
}
