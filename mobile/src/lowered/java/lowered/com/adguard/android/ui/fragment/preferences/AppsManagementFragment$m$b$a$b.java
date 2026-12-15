package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a$b) */
public final class AppsManagementFragment$m$b$a$b {
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a$b) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ly4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a$b.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ly4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.y4.DialogInterface) arg2).dismiss();
        o1 = api.g5.Navigation.a;
        o2 = ((api.androidx.fragment.app.Fragment) arg1).getContext();
        arg2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) arg2).$init();
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).m0();
        o4 = api.x3.BundleExtensions.i(arg2, arg1);
        i8 = 56;
        i9 = 0;
        o9 = null;
        o3 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        api.g5.Navigation.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
        return;
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "$this$neutral";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.Vi;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a$b) self).e;
        o1 = api.W1.J.$allocate();
        ((api.W1.J) o1).$init(o0);
        ((api.E4.ActButtons$i) arg1).d(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
