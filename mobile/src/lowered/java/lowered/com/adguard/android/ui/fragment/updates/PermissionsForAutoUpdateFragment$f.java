package lowered.com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt (com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) */
public final class PermissionsForAutoUpdateFragment$f {
    /** Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Landroid/app/Activity; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/view/View;Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l1 = 0L;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).e;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.G(o0);
        l1 = 0L;
        i3 = 1;
        i4 = 0;
        o4 = null;
        api.I2.PermissionsForAutoUpdateViewModel.f(o0, l1, i3, o4);
        o0 = api.a5.Snack$h.$allocate();
        o1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).i;
        ((api.a5.Snack$h) o0).$init(o1);
        i1 = api.e.e.d1;
        i2 = 2;
        i3 = 0;
        o3 = null;
        o0 = api.a5.SnackMessageBuilder$a.b(o0, i1, i3, i2, o4);
        o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
        o4 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).e;
        i5 = api.e.l.Rg;
        o6 = new api.java.lang.Object[i3];
        i8 = 4;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o4, i5, o6, o7, i8, o9);
        o2 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f$a.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).j;
        o4 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f) self).e;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f$a) o2).$init(o3, o4);
        o0 = ((api.a5.DefaultSnackBuilder) o0).E(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
        i1 = api.e.l.Qg;
        o0 = ((api.a5.AbstractSnackBuilder) o0).r(i1);
        o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
        ((api.a5.AbstractSnackBuilder) o0).y();
        return;
    }
}
