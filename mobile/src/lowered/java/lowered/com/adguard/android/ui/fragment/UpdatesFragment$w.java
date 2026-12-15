package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$w) */
public final class UpdatesFragment$w {
    /** Landroid/view/View; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object i;

    /** <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$w) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$w) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.UpdatesFragment$w.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.k5;
        i0 = api.e.f.v4;
        arg2 = new int[] {iA1, i0};
        i0 = api.e.f.u4;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).j0();
        o1 = api.x3.BundleExtensions.i(o1, o2);
        i2 = api.e.f.A5;
        o1 = api.x3.BundleExtensions.h(o1, i2);
        api.com.adguard.android.ui.fragment.UpdatesFragment.W(arg1, arg2, i0, o1);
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
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$w) self).e;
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
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$w) self).i;
                    api.com.adguard.android.ui.fragment.UpdatesFragment.D(o1, o0);
                    i0 = api.e.l.mE;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary(i0);
                    i0 = api.e.e.d1;
                    i1 = 0;
                    o1 = null;
                    i3 = 2;
                    api.p5.StartImage$a.a(arg1, i0, i1, i3, o2);
                    i0 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setEndIconVisibility(i0);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$w) self).i;
                    o1 = api.P1.P0.$allocate();
                    ((api.P1.P0) o1).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$w) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
