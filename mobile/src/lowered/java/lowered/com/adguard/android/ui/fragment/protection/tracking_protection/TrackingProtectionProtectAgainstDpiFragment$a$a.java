package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionProtectAgainstDpiFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) */
public final class TrackingProtectionProtectAgainstDpiFragment$a$a {
    public int e;
    public int i;
    public int j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** LI2/a0$b; */
    public Object l;
    /** Lkotlin/jvm/functions/Function1; */
    public Object m;
    /** LX4/a; */
    public Object n;
    /** Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment; */
    public Object o;

    /** <init>(IIILkotlin/jvm/functions/Function1;LI2/a0$b;Lkotlin/jvm/functions/Function1;LX4/a;Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).o = arg8;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$bindViewHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA1 = api.e.f.z9;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    iA3 = api.e.f.m9;
                    arg3 = ((api.android.view.View) arg2).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    i0 = api.e.f.A6;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    i1 = api.e.f.n1;
                    o1 = ((api.android.view.View) arg2).findViewById(i1);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).o;
                    o3 = api.k2.c.$allocate();
                    ((api.k2.c) o3).$init(o2);
                    ((api.android.view.View) o1).setOnClickListener(o3);
                    arg2 = ((api.android.view.View) arg2).getContext();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).e;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.android.widget.TextView) arg1).setText(o1);
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).i;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    ((api.android.widget.TextView) arg3).setText(arg1);
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).j;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).setMiddleTitle(arg1);
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).k;
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).l;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).m;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).w(iA1, arg2);
                case 10:
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).n;
                    api.X4.ViewColorStrategyExtensions.h(o0, arg1);
                case 12:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
