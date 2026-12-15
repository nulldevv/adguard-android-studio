package lowered.o2;

/** GeneralSettingActions.kt (o2.v$c) */
public final class GeneralSettingActions$c {
    /** Lcom/adguard/android/storage/Theme; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Lo2/z0; */
    public Object l;
    /** Landroid/app/Activity; */
    public Object m;
    public boolean n;
    /** Lm3/e; */
    public Object o;

    /** <init>(Lcom/adguard/android/storage/Theme;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Landroid/view/View;Lo2/z0;Landroid/app/Activity;ZLm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.o2.GeneralSettingActions$c) self).e = arg1;
        ((api.o2.GeneralSettingActions$c) self).i = arg2;
        ((api.o2.GeneralSettingActions$c) self).j = arg3;
        ((api.o2.GeneralSettingActions$c) self).k = arg4;
        ((api.o2.GeneralSettingActions$c) self).l = arg5;
        ((api.o2.GeneralSettingActions$c) self).m = arg6;
        ((api.o2.GeneralSettingActions$c) self).n = arg7;
        ((api.o2.GeneralSettingActions$c) self).o = arg8;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lo2/z0;Landroid/app/Activity;Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;Lm3/e;)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        api.o2.GeneralSettingActions$c.e(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** b(Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Landroid/view/View;Lo2/z0;Landroid/app/Activity;ZLcom/adguard/android/storage/Theme;Lm3/e;Ly4/b;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        api.o2.GeneralSettingActions$c.d(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** d(Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Landroid/view/View;Lo2/z0;Landroid/app/Activity;ZLcom/adguard/android/storage/Theme;Lm3/e;Ly4/b;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0;
        long lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$newTheme";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$onThemeApplied";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$sourceView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$host";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "$currentTheme";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    o0 = "$bus";
                    api.kotlin.jvm.internal.Intrinsics.g(arg8, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg9, o0);
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.storage.Theme.class);
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o3);
                    arg1 = api.o2.x.$allocate();
                    o0 = arg1;
                    o1 = arg4;
                    o2 = arg5;
                    i4 = arg6;
                    o5 = arg7;
                    o6 = arg8;
                    ((api.o2.x) o0).$init(o1, o2, o3, i4, o5, o6);
                    lA3 = 300L;
                    ((api.android.view.View) arg3).postDelayed(arg1, lA3);
                case 2:
                    return;
            }
        }
    }

    /** e(Lo2/z0;Landroid/app/Activity;Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;Lm3/e;)V */
    public static void e(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$host";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$currentTheme";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "$bus";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    arg1 = ((api.o2.SettingHost) arg1).i();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i8 = 96;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = arg2;
                    o1 = arg3;
                    i2 = arg4;
                    o3 = arg5;
                    i4 = arg4;
                    o5 = arg6;
                    api.D2.MobileThemeChange.c(o0, o1, i2, o3, i4, o5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** c(LC4/k;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i1 = 0, i9 = 0;
        o0 = "$this$singleChoiceDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = api.e.l.x4;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = api.o2.GeneralSettingActions$c$a.$allocate();
        o1 = ((api.o2.GeneralSettingActions$c) self).e;
        o2 = ((api.o2.GeneralSettingActions$c) self).i;
        ((api.o2.GeneralSettingActions$c$a) o0).$init(o1, o2);
        ((api.C4.SingleChoiceDialogPackager$k) arg1).A(o0);
        o4 = ((api.o2.GeneralSettingActions$c) self).i;
        o5 = ((api.o2.GeneralSettingActions$c) self).j;
        o6 = ((api.o2.GeneralSettingActions$c) self).k;
        o7 = ((api.o2.GeneralSettingActions$c) self).l;
        o8 = ((api.o2.GeneralSettingActions$c) self).m;
        i9 = ((api.o2.GeneralSettingActions$c) self).n;
        o10 = ((api.o2.GeneralSettingActions$c) self).e;
        o11 = ((api.o2.GeneralSettingActions$c) self).o;
        o0 = api.o2.w.$allocate();
        o3 = o0;
        ((api.o2.w) o3).$init(o4, o5, o6, o7, o8, i9, o10, o11);
        ((api.C4.AbstractDialogPackager) arg1).w(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.SingleChoiceDialogPackager$k.class);
        ((api.o2.GeneralSettingActions$c) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
