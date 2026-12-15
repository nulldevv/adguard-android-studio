package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** FragmentViewModelLazy.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$o) */
public final class TrackingProtectionProtectAgainstDpiFragment$o {
    /** Le7/g; */
    public Object e;

    /** <init>(Le7/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Landroidx/lifecycle/ViewModelStore; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$o) self).e;
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.access$viewModels$lambda$u002d1(o0);
        o0 = ((api.androidx.lifecycle.ViewModelStoreOwner) o0).getViewModelStore();
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$o) self).invoke();
        return o0;
    }
}
