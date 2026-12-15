package lowered.f2;

/** TabFragment.kt (f2.L$c$a$a) */
public final class TabFragment$c$a$a {
    /** Lf2/L; */
    public Object e;
    public String i;
    /** Landroid/view/View; */
    public Object j;
    /** LM4/e; */
    public Object k;

    /** <init>(Lf2/L;Ljava/lang/String;Landroid/view/View;LM4/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$c$a$a) self).e = arg1;
        ((api.f2.TabFragment$c$a$a) self).i = arg2;
        ((api.f2.TabFragment$c$a$a) self).j = arg3;
        ((api.f2.TabFragment$c$a$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM4/e;Lf2/L;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.TabFragment$c$a$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(LM4/e;Lf2/L;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "$this_popupRecycler";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$url";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        ((api.M4.PopupRecyclerPackager$e) arg1).e();
        arg1 = ((api.f2.BrowserSearchClearableFragment) arg2).getVm();
        arg2 = ((api.f2.TabFragment) arg2).getSessionId();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).t0(arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "$this$constructITI";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.f2.TabFragment$c$a$a) self).e;
        o1 = ((api.f2.TabFragment$c$a$a) self).i;
        o0 = api.f2.TabFragment.q0(o0, o1, o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitle(o0);
        o0 = ((api.f2.TabFragment$c$a$a) self).j;
        o0 = ((api.android.view.View) o0).getContext();
        i1 = api.e.e.f3;
        o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.p5.StartImage$a.b(arg1, o0, i3, i1, o2);
        o0 = ((api.f2.TabFragment$c$a$a) self).k;
        o1 = ((api.f2.TabFragment$c$a$a) self).e;
        o2 = ((api.f2.TabFragment$c$a$a) self).i;
        o3 = api.f2.M.$allocate();
        ((api.f2.M) o3).$init(o0, o1, o2);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.f2.TabFragment$c$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
