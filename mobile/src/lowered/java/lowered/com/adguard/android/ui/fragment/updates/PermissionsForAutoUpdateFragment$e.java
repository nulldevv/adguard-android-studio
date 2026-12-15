package lowered.com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt (com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e) */
public final class PermissionsForAutoUpdateFragment$e {
    /** Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e) self).e;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.G(o0);
        i1 = 1;
        i2 = 0;
        o2 = null;
        l3 = 0L;
        api.I2.PermissionsForAutoUpdateViewModel.f(o0, l3, i1, o2);
        o0 = api.a5.Snack$h.$allocate();
        o1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e) self).i;
        ((api.a5.Snack$h) o0).$init(o1);
        i1 = api.e.l.Lg;
        ((api.a5.AbstractSnackBuilder) o0).r(i1);
        return;
    }
}
