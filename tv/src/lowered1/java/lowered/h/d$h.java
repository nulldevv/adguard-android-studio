package lowered.h;

/** h.d$h */
public final class d$h {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i6 = 0;
        o5 = "getApps()Lcom/adguard/android/management/AppsProvider$ManagedApps;";
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        o3 = api.h.d.class;
        o4 = "getApps";
        o0 = self;
        o2 = arg1;
        ((api.kotlin.jvm.internal.n) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h.d$h) self).t();
        return o0;
    }

    /** t()Lh/d$g; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.h.d.class);
        o0 = api.h.d.b(o0);
        return o0;
    }
}
