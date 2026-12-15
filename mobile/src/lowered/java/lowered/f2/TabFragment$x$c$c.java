package lowered.f2;

/** TabFragment.kt (f2.L$x$c$c) */
public final class TabFragment$x$c$c {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    public String i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;
    /** Lkotlin/jvm/internal/G; */
    public Object k;
    /** Landroid/graphics/drawable/Drawable; */
    public Object l;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object m;

    /** <init>(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$x$c$c) self).e = arg1;
        ((api.f2.TabFragment$x$c$c) self).i = arg2;
        ((api.f2.TabFragment$x$c$c) self).j = arg3;
        ((api.f2.TabFragment$x$c$c) self).k = arg4;
        ((api.f2.TabFragment$x$c$c) self).l = arg5;
        ((api.f2.TabFragment$x$c$c) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        api.f2.TabFragment$x$c$c.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$domain";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$shortcutNameInput";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$iconView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg8, o0);
                    iA7 = api.e.f.d6;
                    arg8 = ((api.android.view.View) arg7).findViewById(iA7);
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = arg8;
                    arg8 = bridge.Runtime.cast(arg8, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg8 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg8).setText(arg2);
                case 2:
                    arg2 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    iA7 = 1;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) arg2).setImportantForAccessibility(iA7);
                case 4:
                    arg2 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).getEditTextView();
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
                case 8:
                    ((api.kotlin.jvm.internal.Ref$G) arg3).e = arg2;
                    if (arg2 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    ((api.android.view.View) arg2).setImportantForAccessibility(iA7);
                case 11:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg3).e;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    ((api.android.view.View) arg1).setFocusable(iA7);
                case 14:
                    iA0 = api.e.f.R9;
                    arg1 = ((api.android.view.View) arg7).findViewById(iA0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    arg2 = api.f2.TabFragment$x$c$c$a.$allocate();
                    ((api.f2.TabFragment$x$c$c$a) arg2).$init(arg4, arg5, arg6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg1).t(iA7, arg2);
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o2 = ((api.f2.TabFragment$x$c$c) self).e;
        o3 = ((api.f2.TabFragment$x$c$c) self).i;
        o4 = ((api.f2.TabFragment$x$c$c) self).j;
        o5 = ((api.f2.TabFragment$x$c$c) self).k;
        o6 = ((api.f2.TabFragment$x$c$c) self).l;
        o7 = ((api.f2.TabFragment$x$c$c) self).m;
        o0 = api.f2.c0.$allocate();
        o1 = o0;
        ((api.f2.c0) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.E4.ActViewConfiguration$e) arg1).a(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.f2.TabFragment$x$c$c) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
