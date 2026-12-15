package lowered.com.adguard.android.service;

/** StartOnBootService.kt (com.adguard.android.service.StartOnBootService$c) */
public final class StartOnBootService$c {
    /** Lcom/adguard/android/service/StartOnBootService$c; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.StartOnBootService$c.$allocate();
        ((api.com.adguard.android.service.StartOnBootService$c) o0).$init();
        api.com.adguard.android.service.StartOnBootService$c.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(LJ4/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.J4.NotificationBuilderPackager) arg1).p();
        i1 = api.e.l.Za;
        arg2 = ((api.android.content.Context) arg2).getString(i1);
        o1 = "getString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o1);
        ((api.i5.TextHolder) o0).h(arg2);
        iA2 = api.e.e.z;
        ((api.J4.NotificationBuilderPackager) arg1).w(iA2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J4.NotificationBuilderPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.com.adguard.android.service.StartOnBootService$c) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
