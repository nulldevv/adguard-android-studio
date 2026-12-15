package lowered.o2;

/** LowLevelSettingActions.kt (o2.O$u$b$b) */
public final class LowLevelSettingActions$u$b$b {
    /** Lkotlin/jvm/internal/D; */
    public Object e;
    /** Lkotlin/jvm/internal/D; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingActions$u$b$b) self).e = arg1;
        ((api.o2.LowLevelSettingActions$u$b$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.o2.LowLevelSettingActions$u$b$b.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$hasUsageStatsPermission";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$hasScheduleExactAlarmsPermission";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    iA3 = api.e.f.e1;
                    arg4 = ((api.android.view.View) arg3).findViewById(iA3);
                    arg4 = bridge.Runtime.cast(arg4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    i0 = ((api.kotlin.jvm.internal.Ref$D) arg1).e;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg4).setStartIconCustomEnabled(o0);
                    api.kotlin.jvm.internal.Intrinsics.d(arg4);
                    iA0 = ((api.kotlin.jvm.internal.Ref$D) arg1).e;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.e.e.K0;
                    block = 3; continue;
                case 2:
                    iA0 = api.e.e.M0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    api.p5.StartImage$a.a(arg4, iA0, i0, i1, o2);
                    iA0 = api.e.f.P0;
                    arg1 = ((api.android.view.View) arg3).findViewById(iA0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    iA2 = ((api.kotlin.jvm.internal.Ref$D) arg2).e;
                    arg3 = api.java.lang.Boolean.valueOf(iA2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setStartIconCustomEnabled(arg3);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    iA1 = ((api.kotlin.jvm.internal.Ref$D) arg2).e;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.e.K0;
                    block = 6; continue;
                case 5:
                    iA1 = api.e.e.M0;
                case 6:
                    api.p5.StartImage$a.a(arg1, iA1, i0, i1, o2);
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.o2.LowLevelSettingActions$u$b$b) self).e;
        o1 = ((api.o2.LowLevelSettingActions$u$b$b) self).i;
        o2 = api.o2.T.$allocate();
        ((api.o2.T) o2).$init(o0, o1);
        ((api.E4.ActViewConfiguration$e) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.o2.LowLevelSettingActions$u$b$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
