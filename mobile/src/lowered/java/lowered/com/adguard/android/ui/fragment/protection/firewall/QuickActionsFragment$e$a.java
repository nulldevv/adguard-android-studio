package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) */
public final class QuickActionsFragment$e$a {
    /** LI2/W$f; */
    public Object e;
    /** Landroid/graphics/drawable/Drawable; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment; */
    public Object k;

    /** <init>(LI2/W$f;Landroid/graphics/drawable/Drawable;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a.d(arg1, arg2, arg3);
        return;
    }

    /** b(LL4/b;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a.e(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$info";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        arg1 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.J(arg1);
        arg3 = ((api.I2.QuickActionsViewModel$f) arg2).getActivity();
        iA2 = ((api.H.NetworkActivityEvent) arg3).b();
        arg2 = ((api.I2.QuickActionsViewModel$f) arg2).getFirewallState();
        ((api.I2.QuickActionsViewModel) arg1).q(iA2, arg2);
        return;
    }

    /** e(LL4/b;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    iA3 = api.e.f.Z0;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).e;
                    o1 = ((api.I2.QuickActionsViewModel$f) o0).getAppNames();
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ", ";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    ((api.android.widget.TextView) arg3).setText(o0);
                case 3:
                    iA3 = api.e.f.W0;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.ImageView.class);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).i;
                    ((api.android.widget.ImageView) arg3).setImageDrawable(o0);
                case 5:
                    iA3 = api.e.f.R6;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.ImageView.class);
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).j;
                    i1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o0).e();
                    ((api.android.widget.ImageView) arg3).setImageResource(i1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o0).c();
                    api.X4.ViewColorStrategyExtensions.g(arg3, o0);
                case 7:
                    iA3 = api.e.f.O2;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).j;
                    i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o0).d();
                    ((api.android.widget.TextView) arg3).setText(i0);
                case 9:
                    iA3 = api.e.f.S7;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).j;
                    i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o0).f();
                    ((api.android.widget.TextView) arg3).setText(i0);
                case 11:
                    iA3 = api.e.f.w9;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).e;
                    l1 = ((api.I2.QuickActionsViewModel$f) o1).getTimeStamp();
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.H(o0, l1);
                    ((api.android.widget.TextView) arg3).setText(o0);
                case 13:
                    iA3 = api.e.f.C1;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.Button.class);
                    if (arg3 == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).j;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).k;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).e;
                    o3 = ((api.android.view.View) arg3).getContext();
                    i4 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o0).a();
                    o3 = api.androidx.core.content.ContextCompat.getDrawable(o3, i4);
                    ((api.android.view.View) arg3).setBackground(o3);
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o0).c();
                    api.X4.ViewColorStrategyExtensions.d(arg3, o3);
                    i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a) o0).b();
                    ((api.android.widget.TextView) arg3).setText(i0);
                    o0 = api.i2.G.$allocate();
                    ((api.i2.G) o0).$init(o1, o2);
                    ((api.android.view.View) arg3).setOnClickListener(o0);
                case 15:
                    iA3 = api.e.f.N6;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 20; continue; }
                case 16:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).e;
                    iA3 = ((api.I2.QuickActionsViewModel$f) arg3).getNotificationEnabled();
                    if (iA3 != 0) { block = 18; continue; }
                case 17:
                    iA3 = 0;
                    arg3 = null;
                    block = 19; continue;
                case 18:
                    iA3 = 4;
                case 19:
                    ((api.android.widget.ImageView) arg1).setVisibility(iA3);
                case 20:
                    iA1 = api.e.f.K8;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    iA2 = api.e.h.h;
                    arg3 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a) arg3).$init(o0, o1);
                    arg2 = api.L4.PopupPackager$f.a(arg1, iA2, arg3);
                    arg3 = api.i2.H.$allocate();
                    ((api.i2.H) arg3).$init(arg2);
                    ((api.android.view.View) arg1).setOnClickListener(arg3);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
