package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) */
public final class AllowListFragment$f {
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment; */
    public Object j;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object l;

    /** <init>(Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.C5.OptionalHolder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.AllowListViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).e;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.I2.AllowListViewModel$b) o0).b();
                    api.X4.ViewColorStrategyExtensions.g(o1, o2);
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).i;
                    o2 = ((api.I2.AllowListViewModel$b) o0).b();
                    i3 = api.e.e.h3;
                    i4 = api.e.e.i3;
                    api.X4.ViewColorStrategyExtensions.i(o1, o2, i3, i4);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).i;
                    i2 = ((api.I2.AllowListViewModel$b) o0).a();
                    o3 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$b.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$b) o3).$init(o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o1).w(i2, o3);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).i;
                    o2 = "$switch";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = ((api.I2.AllowListViewModel$b) o0).b();
                    api.X4.ViewColorStrategyExtensions.h(o1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.F(o0);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.N4.RecyclerAssistant) o0).a();
                    return;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).k;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i1 = 0;
                    o1 = null;
                    o1 = new api.android.view.View[i1];
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.W4.ShadowExtensions$o.h(o2, o1, o4, i3, o4);
                    o1 = api.e7.Unit.a;
                    o1 = "also(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).l;
                    o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$c.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$c) o4).$init(o1);
                    o5 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$d.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$d) o5).$init(o1);
                    o6 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$e.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    o1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(o1);
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$e) o6).$init(o1);
                    o7 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$f.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    o1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(o1);
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$f) o7).$init(o1);
                    o8 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$g.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    o1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(o1);
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$g) o8).$init(o1);
                    o9 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$h.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$h) o9).$init(o1);
                    o10 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$a) o10).$init(o1);
                    o1 = o0;
                    o11 = arg1;
                    arg1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.J(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11);
                    api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.I(o0, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
