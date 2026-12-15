package lowered.com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt (com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) */
public final class AnnoyancesBlockingFragment$d {
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Landroid/widget/TextView; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object l;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object n;

    /** <init>(Landroid/widget/ImageView;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = ((api.C5.OptionalHolder) arg1).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.AnnoyanceBlockingViewModel$a.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).e;
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i4 = api.e.e.b0;
                    ((api.android.widget.ImageView) o3).setImageResource(i4);
                    o4 = ((api.I2.AnnoyanceBlockingViewModel$a) o2).h();
                    api.X4.ViewColorStrategyExtensions.g(o3, o4);
                case 4:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).i;
                    if (o3 == null) { block = 10; continue; }
                case 5:
                    i4 = ((api.I2.AnnoyanceBlockingViewModel$a) o2).a();
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    i4 = ((api.I2.AnnoyanceBlockingViewModel$a) o2).j();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    api.W4.VisibilityExtensions.c(o3);
                    block = 10; continue;
                case 9:
                    i4 = 0;
                    o4 = null;
                    api.W4.VisibilityExtensions.b(o3, i0, i1, o4);
                case 10:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).j;
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    o4 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).k;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).i;
                    o6 = ((api.I2.AnnoyanceBlockingViewModel$a) o2).h();
                    api.X4.ViewColorStrategyExtensions.h(o3, o6);
                    i6 = ((api.I2.AnnoyanceBlockingViewModel$a) o2).a();
                    o7 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d$a) o7).$init(o4, o5, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o3).w(i6, o7);
                case 12:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).k;
                    o2 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.D(o2);
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    ((api.N4.RecyclerAssistant) o2).a();
                    return;
                case 14:
                    o3 = api.h5.Animation.a;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).l;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o2).e();
                    o4 = api.e7.Unit.a;
                    o4 = new api.android.view.View[i1];
                    ((Object[]) o4)[i0] = o2;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).m;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).n;
                    i6 = 2;
                    o6 = new api.android.view.View[i6];
                    ((Object[]) o6)[i0] = o2;
                    ((Object[]) o6)[i1] = o5;
                    i9 = 26;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    api.h5.Animation.r(o3, o4, i5, o6, i7, o8, i9, o10);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).m;
                    o2 = "$recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    arg1 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.H(o0, o1, arg1);
                    api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.G(o0, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
