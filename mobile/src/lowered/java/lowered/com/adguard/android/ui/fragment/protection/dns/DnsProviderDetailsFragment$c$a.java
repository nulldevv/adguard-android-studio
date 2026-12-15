package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) */
public final class DnsProviderDetailsFragment$c$a {
    public String e;
    public String i;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment; */
    public Object j;
    public int k;
    /** LX4/a; */
    public Object l;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;ILX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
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
                    iA2 = api.e.f.n1;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).j;
                    o0 = api.h2.F.$allocate();
                    ((api.h2.F) o0).$init(arg3);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 2:
                    iA2 = api.e.f.z9;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).e;
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 5:
                    iA2 = api.e.f.m9;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).i;
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 8:
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).j;
                    arg2 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.z(arg2);
                    iA3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).k;
                    iA2 = ((api.L2.DnsProviderDetailsViewModel) arg2).i(iA3);
                    if (iA2 == 0) { block = 14; continue; }
                case 9:
                    iA2 = api.e.f.G7;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 14; continue; }
                case 10:
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).l;
                    arg3 = ((api.android.view.View) arg1).getContext();
                    i0 = api.e.e.j;
                    arg3 = api.androidx.core.content.ContextCompat.getDrawable(arg3, i0);
                    if (arg3 == null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    arg2 = api.X4.ViewColorStrategyExtensions.f(arg3, arg2);
                    block = 13; continue;
                case 12:
                    iA2 = 0;
                    arg2 = null;
                case 13:
                    ((api.android.widget.ImageView) arg1).setImageDrawable(arg2);
                case 14:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
