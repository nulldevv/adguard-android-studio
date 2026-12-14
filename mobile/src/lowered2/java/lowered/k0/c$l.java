package lowered.k0;

/** k0.c$l */
public final class c$l {
    /** Lk0/c$l; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.k0.c$l.$allocate();
        ((api.k0.c$l) o0).$init();
        api.k0.c$l.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "it";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.adguard.android.timevariance.timeline_type.N85.a.j;
        arg1 = ((api.c4.a) arg1).o(o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.timevariance.timeline_type.N85.a.class);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.a.class);
        arg1 = ((api.k0.c$l) self).a(arg1);
        return arg1;
    }
}
