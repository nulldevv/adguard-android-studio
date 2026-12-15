package lowered.m1;

/** PlatformRespawnConfigurator.kt (m1.e) */
public final class PlatformRespawnConfigurator {

    /** <init>(Landroid/content/Context;Lp2/M;Ljava/lang/String;)V */
    public static void initialize(Object self, Object context, Object threading, Object name) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        ((api.m1.BaseRespawnConfigurator) self).$init(context, threading, name);
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/M;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = "base";
                case 2:
                    ((api.m1.PlatformRespawnConfigurator) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.m1.BaseRespawnConfigurator) self).$parent$d();
        o0 = api.y2.d.a;
        o1 = ((api.Z2.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.m1.PlatformRespawnConfigurator$a.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.y2.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }
}
