package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$i$q) */
public final class HomeFragment$i$q {
    /** Lcom/adguard/android/ui/fragment/HomeFragment$i; */
    public Object e;
    /** LC5/a; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment$i;LC5/a;Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$i$q.b(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.android.ui.fragment.HomeFragment$i.k(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l4 = 0L, l8 = 0L;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).w();
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(arg1);
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        o1 = api.P1.Q.$allocate();
        ((api.P1.Q) o1).$init(o0);
        ((api.android.view.View) arg1).setOnClickListener(o1);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment$i.f(arg1);
        i0 = api.e.e.Z1;
        ((api.android.widget.ImageView) arg1).setImageResource(i0);
        o1 = api.h5.Animation.a;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).getMainSwitch();
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i.h(o0);
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(o2);
        o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i.f(o3);
        i4 = 4;
        o4 = new api.android.view.View[i4];
        i5 = 0;
        o5 = null;
        ((Object[]) o4)[i5] = arg1;
        iA1 = 1;
        ((Object[]) o4)[iA1] = o0;
        iA1 = 2;
        ((Object[]) o4)[iA1] = o2;
        iA1 = 3;
        ((Object[]) o4)[iA1] = o3;
        i6 = 6;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        l8 = 0L;
        o2 = o4;
        l4 = l8;
        api.h5.Animation.h(o1, o2, i3, l4, i6, o7);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment$i.h(arg1);
        i0 = api.e.l.Bc;
        ((api.android.widget.TextView) arg1).setText(i0);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(arg1);
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).i;
        o1 = ((api.C5.Holder) o1).a();
        o1 = bridge.Runtime.cast(o1, api.I2.HomeViewModel$m.class);
        i1 = ((api.I2.HomeViewModel$m) o1).b();
        api.com.adguard.android.ui.fragment.HomeFragment$i.m(arg1, o0, i1);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).getMainSwitch();
        o0 = api.l5.SwitchState$e.a;
        o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).e;
        o1 = api.com.adguard.android.ui.fragment.HomeFragment$i.d(o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).u(o0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) self).j;
        arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
        ((api.I2.HomeViewModel) arg1).r0();
        return;
    }
}
