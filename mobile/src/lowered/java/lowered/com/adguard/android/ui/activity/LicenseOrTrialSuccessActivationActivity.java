package lowered.com.adguard.android.ui.activity;

/** LicenseOrTrialSuccessActivationActivity.kt (com.adguard.android.ui.activity.LicenseOrTrialSuccessActivationActivity) */
public final class LicenseOrTrialSuccessActivationActivity {
    public boolean shouldConfigureEdgeToEdge;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.e.i.c;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.Z4.NavigationFragmentActivity) self).$init(i0, i3, i1, o2);
        return;
    }

    /** D()Z */
    public static int getShouldConfigureEdgeToEdge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialSuccessActivationActivity) self).shouldConfigureEdgeToEdge;
        return i0;
    }

    /** finish()V */
    public static void finish(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.android.app.Activity) self).$parent$finish();
        i0 = 0;
        o0 = null;
        i1 = 0x10a0001;
        ((api.android.app.Activity) self).overridePendingTransition(i0, i1);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
        iA1 = api.e.g.d;
        ((api.T4.SymbioticActivity) self).setContentView(iA1);
        iA1 = 0x10a0000;
        i0 = 0;
        o0 = null;
        ((api.android.app.Activity) self).overridePendingTransition(iA1, i0);
        return;
    }
}
