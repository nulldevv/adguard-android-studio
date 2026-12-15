package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$r) */
public final class UpdatesFragment$r {
    /** Landroid/view/View; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object i;

    /** <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).e;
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
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    api.com.adguard.android.ui.fragment.UpdatesFragment.D(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    o0 = "updateApplicationView";
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    arg1 = o1;
                case 7:
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    i3 = api.e.l.IE;
                    i8 = 0;
                    o8 = null;
                    o4 = new api.java.lang.Object[i8];
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    o3 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    o3 = ((api.androidx.fragment.app.Fragment) o3).getActivity();
                    i4 = api.e.b.H;
                    o2 = api.g.StringExtenstions.c(o2, o3, i4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary2(o2);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    arg1 = o1;
                case 9:
                    i2 = api.e.e.c1;
                    i3 = 2;
                    api.p5.StartImage$a.a(arg1, i2, i8, i3, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    arg1 = o1;
                case 11:
                    i2 = api.e.e.b3;
                    api.p5.EndImage$a.a(arg1, i2, i8, i3, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    arg1 = o1;
                case 13:
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$r$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$r$a) o0).$init(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setEndIconClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.O(arg1);
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    arg1 = "updateAppButton";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    block = 16; continue;
                case 15:
                    o1 = arg1;
                case 16:
                    iA1 = 8;
                    ((api.android.view.View) o1).setVisibility(iA1);
                    return;
            }
        }
    }
}
