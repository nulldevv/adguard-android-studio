package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) */
public final class SecurityCertificateFragment$c$a {
    /** LS2/i$d; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object i;

    /** <init>(LS2/i$d;Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.b0(arg1);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) self).e;
                    iA3 = (arg2 instanceof api.S2.SecurityCertificateViewModel$d$b ? 1 : 0);
                    if (iA3 == 0) { block = 3; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.S2.SecurityCertificateViewModel$d$b.class);
                    iA2 = ((api.S2.SecurityCertificateViewModel$d$b) arg2).e();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    iA2 = 1;
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    iA3 = api.e.f.m9;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 == null) { block = 9; continue; }
                case 5:
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    iA2 = api.e.l.Pr;
                    block = 8; continue;
                case 7:
                    iA2 = api.e.l.Qr;
                case 8:
                    ((api.android.widget.TextView) arg3).setText(iA2);
                case 9:
                    iA2 = api.e.f.n1;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) self).i;
                    o0 = api.Z1.w.$allocate();
                    ((api.Z1.w) o0).$init(arg3);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 11:
                    iA2 = api.e.f.i7;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    if (arg2 == null) { block = 13; continue; }
                case 12:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) self).e;
                    api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.j0(arg3, arg2, o0);
                case 13:
                    iA2 = api.e.f.V5;
                    ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
