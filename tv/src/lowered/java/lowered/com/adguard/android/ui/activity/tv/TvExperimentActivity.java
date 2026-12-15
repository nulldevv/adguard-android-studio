package lowered.com.adguard.android.ui.activity.tv;

/** TvExperimentActivity.kt (com.adguard.android.ui.activity.tv.TvExperimentActivity) */
public final class TvExperimentActivity {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.Q3.SymbioticActivity) self).$init();
        return;
    }

    /** A(Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;)V */
    public static void A(Object arg1) throws Throwable {
        api.com.adguard.android.ui.activity.tv.TvExperimentActivity.B(arg1);
        return;
    }

    /** B(Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;)V */
    public static void B(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.com.adguard.android.ui.activity.tv.TvExperimentActivity) arg1).C();
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o2 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
        o0 = "<get-lifecycle>(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
        i3 = api.e.g.C;
        i4 = api.e.e.N1;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = "test";
        o1 = self;
        api.G3.TvDialog$d.c(o0, o1, o2, i3, i4, o5, o6);
        return;
    }

    /** k(Landroid/os/Bundle;)V */
    public static void k(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l1 = 0L;
        ((api.Q3.SymbioticActivity) self).$parent$k(savedInstanceState);
        iA1 = api.e.f.d0;
        ((api.Q3.SymbioticActivity) self).setContentView(iA1);
        iA1 = api.e.e.C1;
        savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.class);
        i0 = api.e.e.X0;
        o0 = api.androidx.navigation.ActivityKt.findNavController(self, i0);
        i1 = api.e.g.C;
        ((api.androidx.navigation.NavController) o0).setGraph(i1);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) savedInstanceState).x(o0);
        ((api.android.view.View) savedInstanceState).requestFocus();
        savedInstanceState = api.android.os.Handler.$allocate();
        o0 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) savedInstanceState).$init(o0);
        o0 = api.E1.a.$allocate();
        ((api.E1.a) o0).$init(self);
        l1 = 3000L;
        ((api.android.os.Handler) savedInstanceState).postDelayed(o0, l1);
        return;
    }
}
