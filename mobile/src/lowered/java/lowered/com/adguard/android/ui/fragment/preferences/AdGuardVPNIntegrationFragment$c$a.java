package lowered.com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt (com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a) */
public final class AdGuardVPNIntegrationFragment$c$a {
    public boolean e;
    /** Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment; */
    public Object i;

    /** <init>(ZLcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a) self).i = arg2;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA1 = api.e.f.V5;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    iA3 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a) self).e;
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    iA3 = api.e.e.L;
                    block = 4; continue;
                case 3:
                    iA3 = api.e.e.K;
                case 4:
                    ((api.android.widget.ImageView) arg1).setImageResource(iA3);
                case 5:
                    iA1 = api.e.f.n1;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a) self).i;
                    o0 = api.W1.p.$allocate();
                    ((api.W1.p) o0).$init(arg3);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                case 7:
                    iA1 = api.e.f.z9;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    iA3 = api.e.l.Yg;
                    ((api.android.widget.TextView) arg1).setText(iA3);
                case 9:
                    iA1 = api.e.f.m9;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    iA2 = api.e.l.Xg;
                    ((api.android.widget.TextView) arg1).setText(iA2);
                case 11:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
