package lowered.com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt (com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) */
public final class AdGuardVPNIntegrationFragment$g$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.AdGuardVPNIntegrationViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) self).i;
                    i3 = (o0 instanceof api.I2.AdGuardVPNIntegrationViewModel$b$a ? 1 : 0);
                    i4 = 1;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o3 = api.I2.AdGuardVPNIntegrationViewModel$b$b.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o3 = api.I2.AdGuardVPNIntegrationViewModel$b$c.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i3 = i4;
                    block = 9; continue;
                case 8:
                    o3 = api.I2.AdGuardVPNIntegrationViewModel$b$g.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                case 9:
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    o3 = api.I2.AdGuardVPNIntegrationViewModel$b$h.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i3 = (o0 instanceof api.I2.AdGuardVPNIntegrationViewModel$b$i ? 1 : 0);
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    i4 = 0;
                    o4 = null;
                    block = 20; continue;
                case 15:
                    o3 = api.I2.AdGuardVPNIntegrationViewModel$b$e.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    block = 20; continue;
                case 17:
                    o3 = api.I2.AdGuardVPNIntegrationViewModel$b$f.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o3 = api.I2.AdGuardVPNIntegrationViewModel$b$d.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 21; continue; }
                case 20:
                    ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c) o1).$init(o2, i4);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    return;
                case 21:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
