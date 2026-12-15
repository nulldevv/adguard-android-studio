package lowered.com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt (com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) */
public final class ProtectionStateForegroundService$h {
    /** Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService; */
    public Object e;
    /** Lcom/adguard/android/service/protectionstate/c; */
    public Object i;
    /** Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b; */
    public Object j;
    /** Lg1/a$a; */
    public Object k;

    /** <init>(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;Lg1/a$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).e = arg1;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).i = arg2;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).j = arg3;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).k = arg4;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LJ4/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).e;
                    o1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).i;
                    o2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).j;
                    api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.j(o0, arg1, arg2, o1, o2);
                    o3 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).e;
                    o6 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).i;
                    o7 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).j;
                    o8 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).k;
                    o4 = arg1;
                    o5 = arg2;
                    api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.f(o3, o4, o5, o6, o7, o8);
                    o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).e;
                    o1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).i;
                    o2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).j;
                    api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.a(o0, arg1, arg2, o1, o2);
                    o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).e;
                    o1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).i;
                    api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.g(o0, arg1, arg2, o1);
                    arg2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).i;
                    o0 = api.com.adguard.android.service.protectionstate.State$i.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.service.protectionstate.State$c.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA2 = api.e.e.A;
                    block = 13; continue;
                case 4:
                    o0 = api.com.adguard.android.service.protectionstate.State$h.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.com.adguard.android.service.protectionstate.State$f.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA2 = api.e.e.C;
                    block = 13; continue;
                case 8:
                    i0 = (arg2 instanceof api.com.adguard.android.service.protectionstate.State$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA2 = api.e.e.D;
                    block = 13; continue;
                case 10:
                    o0 = api.com.adguard.android.service.protectionstate.State$d.e;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    iA2 = api.e.e.E;
                    block = 13; continue;
                case 12:
                    iA2 = api.e.e.z;
                case 13:
                    ((api.J4.NotificationBuilderPackager) arg1).w(iA2);
                    arg2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).e;
                    o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).i;
                    o1 = ((api.J4.NotificationBuilderPackager) arg1).h();
                    api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.i(arg2, o0, o1);
                    arg2 = api.k3.AndroidVersion.a;
                    iA2 = ((api.k3.AndroidVersion) arg2).isAndroidTOrNewer();
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    iA2 = 1;
                    ((api.J4.NotificationBuilderPackager) arg1).v(iA2);
                case 15:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J4.NotificationBuilderPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
