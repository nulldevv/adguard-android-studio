package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$i$t) */
public final class HomeFragment$i$t {
    /** LC5/a; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$i; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object k;

    /** <init>(LC5/a;Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;LT0/i$c$e;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$i$t.b(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;LT0/i$c$e;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "this$1";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "$state";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    iA0 = ((api.I2.HomeViewModel) arg1).getPauseProtectionAvailable();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.T0.StateInfo$c$e) arg3).b();
                    arg3 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg2).getMainSwitch();
                    api.com.adguard.android.ui.fragment.HomeFragment$i.l(arg2, arg1, arg3);
                    block = 3; continue;
                case 2:
                    api.com.adguard.android.ui.fragment.HomeFragment$i.k(arg2);
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0;
        long l1 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).e;
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$m.class);
                    arg1 = ((api.I2.HomeViewModel$m) arg1).c();
                    arg1 = ((api.T0.StateInfo) arg1).e();
                    i1 = (arg1 instanceof api.T0.StateInfo$c$e ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.T0.StateInfo$c$e.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o1).w();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(o1);
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).k;
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o4 = api.P1.U.$allocate();
                    ((api.P1.U) o4).$init(o2, o3, arg1);
                    ((api.android.view.View) o1).setOnClickListener(o4);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$i.f(o1);
                    i2 = api.e.e.a2;
                    ((api.android.widget.ImageView) o1).setImageResource(i2);
                    o3 = api.h5.Animation.a;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) o1).getMainSwitch();
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$i.h(o2);
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o4 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(o4);
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o5 = api.com.adguard.android.ui.fragment.HomeFragment$i.f(o5);
                    i6 = 4;
                    o6 = new api.android.view.View[i6];
                    ((Object[]) o6)[i0] = o1;
                    i1 = 1;
                    ((Object[]) o6)[i1] = o2;
                    i1 = 2;
                    ((Object[]) o6)[i1] = o4;
                    i1 = 3;
                    ((Object[]) o6)[i1] = o5;
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    l1 = 0L;
                    o4 = o6;
                    l6 = l1;
                    api.h5.Animation.h(o3, o4, i5, l6, i8, o9);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$i.h(o1);
                    i2 = api.e.l.Dc;
                    ((api.android.widget.TextView) o1).setText(i2);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) o1).getMainSwitch();
                    o2 = api.l5.SwitchState$f.a;
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o3 = api.com.adguard.android.ui.fragment.HomeFragment$i.d(o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o1).u(o2, o3);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).j;
                    o1 = ((api.android.view.View) o1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = api.e.b.E;
                    i1 = api.y3.ColorExtensions.a(o1, i2);
                    o0 = api.y3.ColorExtensions.c(i1, i0);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o2 = api.F2.PauseCountdownTicker.$allocate();
                    o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$t$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).j;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$t$a) o3).$init(o4, o5, o0);
                    ((api.F2.PauseCountdownTicker) o2).$init(o3);
                    api.com.adguard.android.ui.fragment.HomeFragment$i.j(o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) self).i;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$i.e(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    l1 = ((api.T0.StateInfo$c$e) arg1).a();
                    ((api.F2.PauseCountdownTicker) o0).e(l1);
                case 7:
                    return;
            }
        }
    }
}
