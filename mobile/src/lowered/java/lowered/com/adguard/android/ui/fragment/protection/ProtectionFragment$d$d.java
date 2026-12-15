package lowered.com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt (com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) */
public final class ProtectionFragment$d$d {
    /** Lcom/adguard/android/ui/fragment/protection/ProtectionFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) self).e;
        o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.H(o0);
        o1 = api.z.EventName.PurchaseClick;
        o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) self).e;
        o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) o2).R();
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o3 = api.g5.Navigation.a;
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) self).i;
        o4 = ((api.android.view.View) o0).getContext();
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) o1).R();
        o6 = api.x3.BundleExtensions.i(o0, o1);
        i10 = 56;
        i11 = 0;
        o11 = null;
        o5 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        api.g5.Navigation.x(o3, o4, o5, o6, o7, o8, i9, i10, o11);
        return;
    }
}
