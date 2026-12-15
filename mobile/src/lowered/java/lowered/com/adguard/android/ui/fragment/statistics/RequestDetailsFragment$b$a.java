package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a) */
public final class RequestDetailsFragment$b$a {
    public String e;
    public String i;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a.c(arg1, arg2);
        return;
    }

    /** c(Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "$value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o1 = api.g5.Clipboard.a;
        o2 = ((api.android.view.View) arg2).getContext();
        o0 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o3 = arg2;
        o4 = arg1;
        api.g5.Clipboard.b(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a) self).i;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).s(arg1, arg3);
        iA1 = api.e.e.R0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a) self).i;
        arg3 = api.l2.e0.$allocate();
        ((api.l2.e0) arg3).$init(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
