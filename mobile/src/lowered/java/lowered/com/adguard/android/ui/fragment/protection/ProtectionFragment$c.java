package lowered.com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt (com.adguard.android.ui.fragment.protection.ProtectionFragment$c) */
public final class ProtectionFragment$c {
    /** Lcom/adguard/android/ui/fragment/protection/ProtectionFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.G(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).setMiddleNote(o0);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.G(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.H(o1);
                    i1 = ((api.I2.ProtectionViewModel) o1).getStealthModeEnabled();
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c$a) o2).$init(o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).u(i1, o2);
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.A(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).setMiddleNote(o0);
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.A(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.H(o0);
                    i0 = ((api.I2.ProtectionViewModel) o0).getBrowsingSecurityEnabled();
                    o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c$b.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c$b) o1).$init(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).u(i0, o1);
                case 8:
                    o3 = api.h5.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.D(arg1);
                    i0 = 1;
                    o4 = new api.android.view.View[i0];
                    i0 = 0;
                    o0 = null;
                    ((Object[]) o4)[i0] = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.E(arg1);
                    o6 = new api.android.view.View[] {(api.android.view.View) arg1};
                    o8 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c$c.$allocate();
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c$c) o8).$init(arg1);
                    i5 = 1;
                    i7 = 1;
                    ((api.h5.Animation) o3).o(o4, i5, o6, i7, o8);
                    return;
            }
        }
    }
}
