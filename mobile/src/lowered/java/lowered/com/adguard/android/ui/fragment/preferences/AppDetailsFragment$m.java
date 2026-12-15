package lowered.com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) */
public final class AppDetailsFragment$m {
    /** Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment; */
    public Object e;
    /** LI2/i$c; */
    public Object i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object k;
    /** Landroid/view/View; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;LI2/i$c;Lkotlin/jvm/internal/G;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = api.e.l.W1;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.C4.AbstractDialogPackager) arg1).o();
        o1 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).j;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$a) o1).$init(o2, o3, o4);
        ((api.C4.MessageViewPackager$f) o0).j(o1);
        o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$b.$allocate();
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).k;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).l;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).j;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$b) o0).$init(o1, o2, o3);
        ((api.C4.DefaultDialogPackager$b) arg1).A(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
