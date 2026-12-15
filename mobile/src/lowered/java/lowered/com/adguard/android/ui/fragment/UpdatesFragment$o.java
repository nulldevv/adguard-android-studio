package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$o) */
public final class UpdatesFragment$o {
    /** Landroid/view/View; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object i;

    /** <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).e;
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).i;
                    api.com.adguard.android.ui.fragment.UpdatesFragment.D(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    o0 = "updateApplicationView";
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    arg1 = o1;
                case 7:
                    i2 = api.e.l.gE;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary(i2);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    arg1 = o1;
                case 9:
                    i2 = api.e.e.K0;
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    api.p5.StartImage$a.a(arg1, i2, i3, i4, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    arg1 = o1;
                case 11:
                    i0 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setEndIconVisibility(i0);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.O(arg1);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    arg1 = "updateAppButton";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    block = 14; continue;
                case 13:
                    o1 = arg1;
                case 14:
                    ((api.android.view.View) o1).setVisibility(i0);
                    return;
            }
        }
    }
}
