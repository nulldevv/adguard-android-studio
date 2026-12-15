package lowered.f2;

/** TabFragment.kt (f2.L$s$c) */
public final class TabFragment$s$c {
    /** Landroid/view/View; */
    public Object e;
    /** LM4/e; */
    public Object i;
    /** Lf2/L; */
    public Object j;
    /** Ls1/d; */
    public Object k;

    /** <init>(Landroid/view/View;LM4/e;Lf2/L;Ls1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$s$c) self).e = arg1;
        ((api.f2.TabFragment$s$c) self).i = arg2;
        ((api.f2.TabFragment$s$c) self).j = arg3;
        ((api.f2.TabFragment$s$c) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM4/e;Lf2/L;Ls1/d;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.TabFragment$s$c.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(LM4/e;Lf2/L;Ls1/d;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "$this_popupRecycler";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$tab";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.M4.PopupRecyclerPackager$e) arg1).e();
        api.kotlin.jvm.internal.Intrinsics.d(arg4);
        api.f2.TabFragment.I0(arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "$this$constructITI";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.l.Tz;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitle(i0);
        o0 = ((api.f2.TabFragment$s$c) self).e;
        o0 = ((api.android.view.View) o0).getContext();
        i1 = api.e.e.K2;
        o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.p5.StartImage$a.b(arg1, o0, i3, i1, o2);
        o0 = ((api.f2.TabFragment$s$c) self).i;
        o1 = ((api.f2.TabFragment$s$c) self).j;
        o2 = ((api.f2.TabFragment$s$c) self).k;
        o3 = api.f2.U.$allocate();
        ((api.f2.U) o3).$init(o0, o1, o2);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.f2.TabFragment$s$c) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
