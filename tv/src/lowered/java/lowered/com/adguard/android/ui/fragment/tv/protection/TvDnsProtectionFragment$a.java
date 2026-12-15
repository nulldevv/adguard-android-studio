package lowered.com.adguard.android.ui.fragment.tv.protection;

/** TvDnsProtectionFragment.kt (com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) */
public final class TvDnsProtectionFragment$a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object e;
    /** Landroid/widget/ScrollView; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS; */
    public Object l;
    /** Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment; */
    public Object m;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/widget/ScrollView;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a.e(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a.d(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, arg1);
                    i4 = api.e.g.G;
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    arg1 = "tv_user_filter_mode";
                    o0 = api.c2.UserFilterType.DnsFilter;
                    ((api.android.os.Bundle) o6).putSerializable(arg1, o0);
                    arg1 = api.m6.Unit.a;
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    o1 = "DNS user rules";
                    i5 = 0;
                    o5 = null;
                    o7 = arg2;
                    api.G3.TvDialog$d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** e(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 1;
        api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment.y(arg1, o0, arg2, i1, o0);
        return;
    }

    /** c(Lb2/v$b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o1 = api.d4.Animation.a;
        o2 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).e;
        o0 = "$progress";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
        o3 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).i;
        o0 = "$scrollView";
        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        api.d4.Animation.o(o1, o2, o3, o4, i5, o6);
        i0 = ((api.b2.TvDnsProtectionViewModel$b) arg1).b();
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).j;
        i2 = api.e.e.n0;
        o1 = ((api.android.view.View) o1).findViewById(i2);
        o2 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).m;
        o3 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).k;
        o4 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).l;
        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$a) o5).$init(o2, o3, o4);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) o1).k(i0, o5);
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).k;
        o2 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).m;
        api.kotlin.jvm.internal.Intrinsics.c(o1);
        i3 = ((api.b2.TvDnsProtectionViewModel$b) arg1).a();
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$b) o4).$init(o2);
        api.U3.ViewColorStrategyExtensions.c(o1, i3, i0, o4);
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).l;
        o2 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).m;
        api.kotlin.jvm.internal.Intrinsics.c(o1);
        i3 = ((api.b2.TvDnsProtectionViewModel$b) arg1).c();
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$c) o4).$init(o2);
        api.U3.ViewColorStrategyExtensions.c(o1, i3, i0, o4);
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).j;
        i1 = api.e.e.s0;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).m;
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o2 = api.K1.c.$allocate();
        ((api.K1.c) o2).$init(o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(o2);
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).j;
        i1 = api.e.e.o0;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).m;
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        api.kotlin.jvm.internal.Intrinsics.c(o0);
        arg1 = ((api.b2.TvDnsProtectionViewModel$b) arg1).d();
        api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment.p(o1, o0, arg1);
        arg1 = api.K1.d.$allocate();
        ((api.K1.d) arg1).$init(o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.b2.TvDnsProtectionViewModel$b.class);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a) self).c(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
