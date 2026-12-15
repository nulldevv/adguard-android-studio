package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** FragmentViewModelLazy.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$p) */
public final class TrackingProtectionProtectAgainstDpiFragment$p {
    /** Lt7/a; */
    public Object e;
    /** Le7/g; */
    public Object i;

    /** <init>(Lt7/a;Le7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$p) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$p) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$p) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.viewmodel.CreationExtras.class);
                    if (o0 != null) { block = 8; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$p) self).i;
                    o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.access$viewModels$lambda$u002d1(o0);
                    i1 = (o0 instanceof api.androidx.lifecycle.HasDefaultViewModelProviderFactory ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.HasDefaultViewModelProviderFactory.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.lifecycle.HasDefaultViewModelProviderFactory) o0).getDefaultViewModelCreationExtras();
                    block = 8; continue;
                case 7:
                    o0 = api.androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
                case 8:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$p) self).invoke();
        return o0;
    }
}
