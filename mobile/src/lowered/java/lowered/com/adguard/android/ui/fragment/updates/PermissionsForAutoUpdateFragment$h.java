package lowered.com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt (com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) */
public final class PermissionsForAutoUpdateFragment$h {
    /** Landroid/widget/LinearLayout; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment; */
    public Object i;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object j;

    /** <init>(Landroid/widget/LinearLayout;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).e;
        ((api.android.view.ViewGroup) arg1).removeAllViews();
        o0 = api.h5.Animation.a;
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).i;
        arg1 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.F(arg1);
        i1 = 1;
        o2 = new api.android.view.View[i1];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = arg1;
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).e;
        o4 = new api.android.view.View[i1];
        ((Object[]) o4)[i3] = arg1;
        o5 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h$a.$allocate();
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).i;
        ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h$a) o5).$init(arg1);
        i6 = 10;
        i7 = 0;
        o7 = null;
        iA1 = 0;
        arg1 = null;
        i8 = 0;
        o8 = null;
        o1 = o2;
        i2 = iA1;
        o3 = o4;
        i4 = i8;
        api.h5.Animation.r(o0, o1, i2, o3, i4, o5, i6, o7);
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).e;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).i;
        i1 = api.e.g.S3;
        o2 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).j;
        o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.Alarm;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.H(o0, i1, o2, o3);
        ((api.android.view.ViewGroup) arg1).addView(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).e;
        o0 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).i;
        i1 = api.e.g.T3;
        o2 = ((api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h) self).j;
        o3 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a.Battery;
        o0 = api.com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.H(o0, i1, o2, o3);
        ((api.android.view.ViewGroup) arg1).addView(o0);
        return;
    }
}
