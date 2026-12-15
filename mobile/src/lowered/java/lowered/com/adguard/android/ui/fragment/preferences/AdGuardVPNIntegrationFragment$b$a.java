package lowered.com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt (com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b$a) */
public final class AdGuardVPNIntegrationFragment$b$a {
    /** LI2/e$b; */
    public Object e;

    /** <init>(LI2/e$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b$a) self).e = arg1;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg2 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setEnabled(iA1);
        arg2 = api.b2.AdGuardVPNIntegrationSupport.a;
        arg1 = ((api.android.view.View) arg1).getContext();
        o0 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.b2.AdGuardVPNIntegrationSupport) arg2).a(arg1);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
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
                    iA1 = api.e.e.O;
                    iA3 = 0;
                    arg3 = null;
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    api.p5.StartImage$a.a(arg2, iA1, iA3, i0, o1);
                    iA1 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg2, iA1, iA3, i0, o1);
                    iA1 = api.e.l.ch;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b$a) self).e;
                    i0 = (arg1 instanceof api.I2.AdGuardVPNIntegrationViewModel$b$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i0 = (arg1 instanceof api.I2.AdGuardVPNIntegrationViewModel$b$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i0 = (arg1 instanceof api.I2.AdGuardVPNIntegrationViewModel$b$h ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = (arg1 instanceof api.I2.AdGuardVPNIntegrationViewModel$b$i ? 1 : 0);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setEnabled(iA3);
                    block = 9; continue;
                case 8:
                    arg1 = api.W1.o.$allocate();
                    ((api.W1.o) arg1).$init(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg1);
                case 9:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
