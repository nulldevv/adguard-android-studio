package lowered.F;

/** F.y$b */
public final class y$b {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i6 = 0;
        o5 = "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V";
        i6 = 0;
        o6 = null;
        i1 = 1;
        o3 = api.F.y.class;
        o4 = "onAppsListChangedEvent";
        o0 = self;
        o2 = arg1;
        ((api.kotlin.jvm.internal.n) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h.d$e.class);
        ((api.F.y$b) self).t(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** t(Lh/d$e;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "p0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.F.y.class);
        api.F.y.i2(o0, arg1);
        return;
    }
}
