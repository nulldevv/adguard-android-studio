package lowered.h;

/** AppsProvider.kt (h.d$c) */
public final class AppsProvider$c {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i6 = 0;
        o5 = "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V";
        i6 = 0;
        o6 = null;
        i1 = 1;
        o3 = api.h.AppsProvider.class;
        o4 = "onSystemLocaleChangedEvent";
        o0 = self;
        o2 = arg1;
        ((api.kotlin.jvm.internal.FunctionReferenceImpl) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** b(Lu1/f$b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "p0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.h.AppsProvider.class);
        api.h.AppsProvider.j(o0, arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.u1.SystemLocaleChangeReceiver$b.class);
        ((api.h.AppsProvider$c) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
