package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) */
public final class TrackingProtectionFragment$e$a {
    public int e;
    public int i;
    /** [Ljava/lang/String; */
    public String[] j;
    public boolean k;
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;
    /** LX4/a; */
    public Object m;

    /** <init>(II[Ljava/lang/String;ZLkotlin/jvm/functions/Function1;LX4/a;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).m = arg6;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleTitle(iA1);
                    iA1 = api.e.b.t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleSummaryLinkColorByAttr(iA1);
                    arg1 = ((api.android.view.View) arg2).getContext();
                    arg3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    iA3 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).j;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf(o0, i1);
                    if (iA3 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf(o0, i1);
                    arg1 = ((api.android.content.Context) arg1).getString(iA3, o0);
                    iA3 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, iA3);
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleSummary(arg1);
                    arg1 = api.android.text.method.LinkMovementMethod.getInstance();
                    arg3 = "getInstance(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleSummaryMovementMethod(arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).k;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).l;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).w(iA1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).m;
                    api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
