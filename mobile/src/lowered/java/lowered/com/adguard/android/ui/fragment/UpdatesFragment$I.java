package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$I) */
public final class UpdatesFragment$I {
    /** Landroid/view/View; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object i;

    /** <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$I) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$I) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.adguard.android.ui.fragment.UpdatesFragment$I.c(arg1);
        return;
    }

    /** c(Landroid/view/View;)V */
    public static void c(Object arg1) throws Throwable {
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$I) self).e;
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$I) self).i;
                    api.com.adguard.android.ui.fragment.UpdatesFragment.D(o1, o0);
                    i0 = api.e.l.FE;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary(i0);
                    i0 = api.e.e.K0;
                    i1 = 0;
                    o1 = null;
                    i3 = 2;
                    api.p5.StartImage$a.a(arg1, i0, i1, i3, o2);
                    i0 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setEndIconVisibility(i0);
                    o0 = api.P1.a1.$allocate();
                    ((api.P1.a1) o0).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$I) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
