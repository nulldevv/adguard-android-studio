package lowered.h;

/** h.e$e$a */
public final class e$e$a {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i6 = 0;
        o5 = "onInternetStateChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V";
        i6 = 0;
        o6 = null;
        i1 = 1;
        o3 = api.h.e$e.class;
        o4 = "onInternetStateChanged";
        o0 = self;
        o2 = arg1;
        ((api.kotlin.jvm.internal.n) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.g.class);
        ((api.h.e$e$a) self).t(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** t(LI2/g;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "p0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.h.e$e.class);
        api.h.e$e.f(o0, arg1);
        return;
    }
}
