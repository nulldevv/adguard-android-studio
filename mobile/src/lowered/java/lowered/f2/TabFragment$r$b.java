package lowered.f2;

/** TabFragment.kt (f2.L$r$b) */
public final class TabFragment$r$b {
    /** LM4/e; */
    public Object e;
    /** Lf2/L; */
    public Object i;

    /** <init>(LM4/e;Lf2/L;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$r$b) self).e = arg1;
        ((api.f2.TabFragment$r$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM4/e;Lf2/L;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.TabFragment$r$b.c(arg1, arg2, arg3);
        return;
    }

    /** c(LM4/e;Lf2/L;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "$this_popupRecycler";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        arg3 = api.f2.TabFragment$r$b$a.$allocate();
        ((api.f2.TabFragment$r$b$a) arg3).$init(arg2);
        ((api.M4.PopupRecyclerPackager$e) arg1).f(arg3);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "$this$constructITI";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.l.Uz;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitle(i0);
        i0 = api.e.l.Vz;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary(i0);
        i0 = api.e.e.D2;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.p5.StartImage$a.a(arg1, i0, i3, i1, o2);
        o0 = ((api.f2.TabFragment$r$b) self).e;
        o1 = ((api.f2.TabFragment$r$b) self).i;
        o2 = api.f2.Q.$allocate();
        ((api.f2.Q) o2).$init(o0, o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.f2.TabFragment$r$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
