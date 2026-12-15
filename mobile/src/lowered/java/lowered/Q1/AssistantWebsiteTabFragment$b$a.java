package lowered.Q1;

/** AssistantWebsiteTabFragment.kt (Q1.p$b$a) */
public final class AssistantWebsiteTabFragment$b$a {
    /** LI2/m$c; */
    public Object e;
    /** LQ1/p; */
    public Object i;

    /** <init>(LI2/m$c;LQ1/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e = arg1;
        ((api.Q1.AssistantWebsiteTabFragment$b$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LQ1/p;LI2/m$c;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.Q1.AssistantWebsiteTabFragment$b$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(LQ1/p;LI2/m$c;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "$website";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg3 = api.Q1.AssistantWebsiteTabFragment.y(arg1);
                    ((api.I2.AssistantViewModel) arg3).setSelectedWebsite(arg2);
                    iA1 = api.e.f.C;
                    arg3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg3).$init();
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getArguments();
                    o1 = "navigate strategy";
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.android.os.Bundle) arg3).putSerializable(o1, o0);
                    o0 = api.e7.Unit.a;
                    api.Q1.AssistantWebsiteTabFragment.z(arg1, iA1, arg3);
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA3 = 0;
        long l2 = 0L;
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
                    arg1 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e;
                    arg1 = ((api.I2.AssistantViewModel$c) arg1).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
                    o0 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).i;
                    arg1 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e;
                    iA1 = ((api.I2.AssistantViewModel$c) arg1).a();
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = api.e.l.l3;
                case 2:
                    i1 = iA1;
                    block = 4; continue;
                case 3:
                    iA1 = api.e.l.e3;
                    block = 2; continue;
                case 4:
                    arg1 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).i;
                    arg3 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e;
                    l2 = ((api.I2.AssistantViewModel$c) arg3).e();
                    arg1 = ((api.Q1.AssistantFragment) arg1).x(l2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(arg1);
                    arg1 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e;
                    iA1 = ((api.I2.AssistantViewModel$c) arg1).a();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.e.b.G;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.b.t;
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummaryColorByAttr(iA1);
                    iA1 = api.e.e.j0;
                    iA3 = 2;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
                    arg1 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).i;
                    arg1 = api.Q1.AssistantWebsiteTabFragment.y(arg1);
                    arg3 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e;
                    arg3 = ((api.I2.AssistantViewModel$c) arg3).d();
                    o0 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e;
                    o0 = ((api.I2.AssistantViewModel$c) o0).b();
                    o1 = api.Q1.AssistantWebsiteTabFragment$b$a$a.$allocate();
                    ((api.Q1.AssistantWebsiteTabFragment$b$a$a) o1).$init(arg2);
                    ((api.I2.AssistantViewModel) arg1).E(arg3, o0, o1);
                    arg1 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).i;
                    arg3 = ((api.Q1.AssistantWebsiteTabFragment$b$a) self).e;
                    o0 = api.Q1.q.$allocate();
                    ((api.Q1.q) o0).$init(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.Q1.AssistantWebsiteTabFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
