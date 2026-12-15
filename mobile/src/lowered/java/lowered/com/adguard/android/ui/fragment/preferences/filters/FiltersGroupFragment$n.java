package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) */
public final class FiltersGroupFragment$n {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object e;
    public String i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;IILandroid/content/Intent;Landroid/content/Context;Ly4/p;)V */
    public static void a(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n.d(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** b(Ly4/p;Lg5/b$a;Ly4/o;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n.e(arg1, arg2, arg3);
        return;
    }

    /** d(Lkotlin/jvm/internal/G;IILandroid/content/Intent;Landroid/content/Context;Ly4/p;)V */
    public static void d(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$textSetter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 3>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    arg5 = "<anonymous parameter 4>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, arg5);
                    iA4 = -1;
                    if (arg3 != iA4) { block = 8; continue; }
                case 1:
                    if (arg4 == null) { block = 3; continue; }
                case 2:
                    oA2 = ((api.android.content.Intent) arg4).getData();
                    block = 4; continue;
                case 3:
                    arg3 = 0;
                    oA2 = null;
                case 4:
                    if (oA2 == null) { block = 8; continue; }
                case 5:
                    arg3 = 25;
                    if (arg2 != arg3) { block = 8; continue; }
                case 6:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.functions.Function1.class);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    oA1 = ((api.android.content.Intent) arg4).getData();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA1);
                case 8:
                    return;
            }
        }
    }

    /** e(Ly4/p;Lg5/b$a;Ly4/o;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "requestResult";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    arg2 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$d.a;
                    iA2 = ((api.java.lang.Enum) arg3).ordinal();
                    iA1 = ((int[]) arg2)[iA2];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 4; continue; }
                case 1:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    iA1 = api.e.l.i8;
                    iA2 = api.e.l.W;
                    i0 = api.e.l.S5;
                    api.g.DialogExtensions.a(arg1, iA1, iA2, i0);
                    block = 5; continue;
                case 4:
                    iA1 = 25;
                    ((api.y4.SceneDialog$p) arg1).h(iA1);
                case 5:
                    return;
            }
        }
    }

    /** c(LC4/h;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i0 = 0, i7 = 0, i8 = 0;
        o0 = "$this$sceneDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = ((api.C4.SceneDialogPackager$h) arg1).e();
        i8 = ((api.C4.SceneDialogPackager$h) arg1).e();
        o9 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o9).$init();
        o3 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o3).$init();
        o1 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).e;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$a) o1).$init(o2, i0);
        ((api.C4.SceneDialogPackager$h) arg1).j(o1);
        o1 = api.X1.l.$allocate();
        ((api.X1.l) o1).$init(o3);
        ((api.C4.SceneDialogPackager$h) arg1).f(o1);
        o1 = api.X1.m.$allocate();
        ((api.X1.m) o1).$init();
        ((api.C4.SceneDialogPackager$h) arg1).h(o1);
        o10 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).i;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).j;
        o1 = o10;
        o5 = o9;
        i7 = i8;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b) o1).$init(o2, o3, o4, o5, o6, i7);
        o1 = "Import a filter";
        ((api.C4.SceneDialogPackager$h) arg1).a(i0, o1, o10);
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c.$allocate();
        o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).e;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).k;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c) o0).$init(o9, o1, o2);
        o1 = "New custom filter";
        ((api.C4.SceneDialogPackager$h) arg1).a(i8, o1, o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.SceneDialogPackager$h.class);
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
