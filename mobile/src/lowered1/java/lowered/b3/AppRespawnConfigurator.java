package lowered.b3;

/** AppRespawnConfigurator.kt (b3.c) */
public final class AppRespawnConfigurator {

    /** <init>(Landroid/content/Context;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "App";
        ((api.v1.PlatformRespawnConfigurator) self).$init(context, threading, o0);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.v1.PlatformRespawnConfigurator) self).$parent$d();
        o0 = api.v3.d.a;
        o1 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.b3.AppRespawnConfigurator$a.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }
}
