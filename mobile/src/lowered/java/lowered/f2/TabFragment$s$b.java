package lowered.f2;

/** TabFragment.kt (f2.L$s$b) */
public final class TabFragment$s$b {
    /** Landroid/view/View; */
    public Object e;
    /** LM4/e; */
    public Object i;
    /** Lf2/L; */
    public Object j;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object k;

    /** <init>(Landroid/view/View;LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$s$b) self).e = arg1;
        ((api.f2.TabFragment$s$b) self).i = arg2;
        ((api.f2.TabFragment$s$b) self).j = arg3;
        ((api.f2.TabFragment$s$b) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.TabFragment$s$b.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "$this_popupRecycler";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    ((api.M4.PopupRecyclerPackager$e) arg1).e();
                    arg1 = api.f2.TabFragment.n0(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.k(arg2, arg3, arg1);
                    return;
            }
        }
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "$this$constructITI";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.l.aA;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitle(i0);
        o0 = ((api.f2.TabFragment$s$b) self).e;
        o0 = ((api.android.view.View) o0).getContext();
        i1 = api.e.e.J2;
        o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.p5.StartImage$a.b(arg1, o0, i3, i1, o2);
        o0 = ((api.f2.TabFragment$s$b) self).i;
        o1 = ((api.f2.TabFragment$s$b) self).j;
        o2 = ((api.f2.TabFragment$s$b) self).k;
        o3 = api.f2.T.$allocate();
        ((api.f2.T) o3).$init(o0, o1, o2);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.f2.TabFragment$s$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
