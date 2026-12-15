package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$i$r) */
public final class HomeFragment$i$r {
    /** LC5/a; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$i; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object k;

    /** <init>(LC5/a;Landroid/view/View;Lcom/adguard/android/ui/fragment/HomeFragment$i;Lcom/adguard/android/ui/fragment/HomeFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$i$r.b(arg1, arg2);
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
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, iA1 = 0;
        long l4 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).e;
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$m.class);
                    arg1 = ((api.I2.HomeViewModel$m) arg1).d();
                    i1 = (arg1 instanceof api.I2.HomeViewModel$o$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.HomeViewModel$o$b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.I2.HomeViewModel$o$b) arg1).a();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.java.lang.Integer) arg1).intValue();
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).i;
                    o2 = ((api.android.view.View) o2).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i4 = api.e.b.t;
                    i2 = api.y3.ColorExtensions.a(o2, i4);
                    o2 = api.y3.ColorExtensions.c(i2, i0);
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o4).w();
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o4 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(o4);
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o6 = api.P1.S.$allocate();
                    ((api.P1.S) o6).$init(o5);
                    ((api.android.view.View) o4).setOnClickListener(o6);
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o4 = api.com.adguard.android.ui.fragment.HomeFragment$i.f(o4);
                    i5 = api.e.e.Z1;
                    ((api.android.widget.ImageView) o4).setImageResource(i5);
                    o6 = api.h5.Animation.a;
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) o4).getMainSwitch();
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o5 = api.com.adguard.android.ui.fragment.HomeFragment$i.h(o5);
                    o7 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o7 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(o7);
                    o8 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o8 = api.com.adguard.android.ui.fragment.HomeFragment$i.f(o8);
                    i9 = 4;
                    o9 = new api.android.view.View[i9];
                    ((Object[]) o9)[i0] = o4;
                    i0 = 1;
                    ((Object[]) o9)[i0] = o5;
                    i0 = 2;
                    ((Object[]) o9)[i0] = o7;
                    i0 = 3;
                    ((Object[]) o9)[i0] = o8;
                    i11 = 6;
                    i12 = 0;
                    o12 = null;
                    i8 = 0;
                    o8 = null;
                    l4 = 0L;
                    o7 = o9;
                    l9 = l4;
                    api.h5.Animation.h(o6, o7, i8, l9, i11, o12);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$i.h(o0);
                    i4 = api.e.l.Bc;
                    ((api.android.widget.TextView) o0).setText(i4);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(o0);
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).i;
                    o4 = ((api.android.view.View) o4).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    i3 = api.e.j.e;
                    i5 = api.e.l.Y3;
                    o6 = "showPromoActivity";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o2, (api.java.lang.Object) o6};
                    arg1 = api.y3.StringExtensions.d(o4, i3, i1, i5, arg1);
                    ((api.android.widget.TextView) o0).setText(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$i.g(arg1);
                    o0 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).i;
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$i$r$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).k;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$r$a) o2).$init(o3);
                    o2 = api.e7.Tuples$t.a(o6, o2);
                    o2 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o2};
                    ((api.j5.CustomizableLinkMovementMethod) o0).$init(o1, o2);
                    ((api.android.widget.TextView) arg1).setMovementMethod(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).getMainSwitch();
                    o0 = api.l5.SwitchState$e.a;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).j;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$i.d(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).u(o0, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) self).k;
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    ((api.I2.HomeViewModel) arg1).r0();
                case 6:
                    return;
            }
        }
    }
}
