package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) */
public final class DnsFilterDetailsFragment$b$a {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment; */
    public Object e;
    /** LI2/t$b; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;LI2/t$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a.d(arg1, arg2);
        return;
    }

    /** b(LL4/b;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a.e(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.B(arg1);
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
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).e;
                    arg2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.A(arg2);
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).i;
                    arg3 = ((api.I2.DnsFilterDetailsViewModel$b) arg3).b();
                    arg3 = ((api.o1.DnsFilterWithMeta) arg3).a();
                    arg2 = ((api.I2.DnsFilterDetailsViewModel) arg2).j(arg3);
                    iA3 = api.e.f.n1;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).e;
                    o1 = api.h2.l.$allocate();
                    ((api.h2.l) o1).$init(o0);
                    ((api.android.view.View) arg3).setOnClickListener(o1);
                case 2:
                    iA3 = api.e.f.z9;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.android.widget.TextView) arg3).setText(arg2);
                case 5:
                    iA3 = api.e.f.A6;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg3).setMiddleTitle(arg2);
                    arg2 = ((api.I2.DnsFilterDetailsViewModel$b) o0).b();
                    arg2 = ((api.o1.DnsFilterWithMeta) arg2).c();
                    iA2 = ((api.o1.DnsFilterMeta) arg2).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg3).setCheckedQuietly(iA2);
                    arg2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$a) arg2).$init(o1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg3).setOnSwitchCheckedChangeListener(arg2);
                    arg2 = ((api.I2.DnsFilterDetailsViewModel$b) o0).a();
                    api.X4.ViewColorStrategyExtensions.h(arg3, arg2);
                case 7:
                    iA2 = api.e.f.b3;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    iA3 = 0;
                    arg3 = null;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 13; continue; }
                case 8:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).e;
                    o4 = ((api.I2.DnsFilterDetailsViewModel$b) o2).b();
                    o4 = ((api.o1.DnsFilterWithMeta) o4).a();
                    o4 = ((api.p1.Filter) o4).getDescription();
                    if (o4 == null) { block = 12; continue; }
                case 9:
                    i4 = ((api.java.lang.CharSequence) o4).length();
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    api.W4.VisibilityExtensions.c(arg2);
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.A(o3);
                    o2 = ((api.I2.DnsFilterDetailsViewModel$b) o2).b();
                    o2 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o2 = ((api.I2.DnsFilterDetailsViewModel) o3).i(o2);
                    ((api.android.widget.TextView) arg2).setText(o2);
                    block = 13; continue;
                case 12:
                    api.W4.VisibilityExtensions.b(arg2, i1, i0, arg3);
                case 13:
                    iA2 = api.e.f.i7;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    if (arg1 == null) { block = 17; continue; }
                case 14:
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).e;
                    i3 = ((api.I2.DnsFilterDetailsViewModel$b) arg2).k();
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    api.W4.VisibilityExtensions.b(arg1, i1, i0, arg3);
                    block = 17; continue;
                case 16:
                    api.W4.VisibilityExtensions.c(arg1);
                    iA3 = api.e.h.e;
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b) o0).$init(arg1, o2, arg2);
                    arg2 = api.L4.PopupPackager$f.a(arg1, iA3, o0);
                    arg3 = api.h2.m.$allocate();
                    ((api.h2.m) arg3).$init(arg2);
                    ((api.android.view.View) arg1).setOnClickListener(arg3);
                case 17:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
