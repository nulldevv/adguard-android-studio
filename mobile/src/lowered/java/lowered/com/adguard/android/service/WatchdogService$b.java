package lowered.com.adguard.android.service;

/** com.adguard.android.service.WatchdogService$b */
public final class WatchdogService$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.WatchdogService.class;
        o0 = api.kotlin.jvm.internal.H.b(o0);
        ((api.d4.a) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService$b) self).$init();
        return;
    }

    /** l(Lcom/adguard/android/service/WatchdogService$b;)Ljava/lang/String; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).a();
        return arg1;
    }

    /** m(Lcom/adguard/android/service/WatchdogService$b;)Ljava/lang/String; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).b();
        return arg1;
    }

    /** n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.d4.a) arg1).d();
        return arg1;
    }

    /** k(Landroid/content/Context;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.d4.a) self).b();
        ((api.d4.a) self).g(arg1, o0);
        return;
    }

    /** o(ZZZZ)Lcom/adguard/android/service/WatchdogService$c; */
    public static Object o(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 4; continue; }
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.adguard.android.service.WatchdogService$c.ResetAlarm;
                    block = 10; continue;
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    oA1 = api.com.adguard.android.service.WatchdogService$c.StopWatch;
                    block = 10; continue;
                case 6:
                    if (arg2 == 0) { block = 9; continue; }
                case 7:
                    if (arg4 == 0) { block = 9; continue; }
                case 8:
                    oA1 = api.com.adguard.android.service.WatchdogService$c.RestoreProtection;
                    block = 10; continue;
                case 9:
                    oA1 = api.com.adguard.android.service.WatchdogService$c.DoNotRestore;
                case 10:
                    return oA1;
            }
        }
    }
}
