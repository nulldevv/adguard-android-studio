package lowered.com.adguard.android.ui.activity;

/** PromoActivity.kt (com.adguard.android.ui.activity.PromoActivity) */
public final class PromoActivity {
    /** Lcom/adguard/android/ui/activity/PromoActivity$a; */
    public static Object t;
    public boolean shouldConfigureEdgeToEdge;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.PromoActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.PromoActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.PromoActivity.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.T4.SymbioticActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.PromoActivity$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.PromoActivity$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.PromoActivity) self).bus = o0;
        o0 = api.com.adguard.android.ui.activity.PromoActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.PromoActivity$c) o0).$init(o1);
        o2 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o3 = api.I2.PromoViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.activity.PromoActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.PromoActivity$d) o4).$init(self);
        o5 = api.com.adguard.android.ui.activity.PromoActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.PromoActivity$e) o5).$init(o1, self);
        ((api.androidx.lifecycle.ViewModelLazy) o2).$init(o3, o4, o0, o5);
        ((api.com.adguard.android.ui.activity.PromoActivity) self).s = o2;
        return;
    }

    /** B()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PromoActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** J()LI2/T; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PromoActivity) self).s;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.PromoViewModel.class);
        return o0;
    }

    /** D()Z */
    public static int getShouldConfigureEdgeToEdge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.activity.PromoActivity) self).shouldConfigureEdgeToEdge;
        return i0;
    }

    /** I()Lz/e; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.SellingScreen;
        return o0;
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.d(self, arg1, arg2, arg3);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PromoActivity) self).I();
        return o0;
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

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.b(self, arg1, arg2);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
        api.g.ActivityExtensions.a(self);
        iA1 = api.e.g.g;
        ((api.T4.SymbioticActivity) self).setContentView(iA1);
        o2 = ((api.com.adguard.android.ui.activity.PromoActivity) self).getBus();
        i4 = 2;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = self;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.e(o0, o1, o2, o3, i4, o5);
        savedInstanceState = ((api.com.adguard.android.ui.activity.PromoActivity) self).getVm();
        i0 = 0;
        o0 = null;
        i1 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, savedInstanceState, o0, i1, o0);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$v();
                    o0 = ((api.com.adguard.android.ui.activity.PromoActivity) self).getVm();
                    ((api.I2.PromoViewModel) o0).s();
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o1 = "promo_shown";
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.android.content.Intent) o0).getBooleanExtra(o1, i2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.activity.PromoActivity) self).getVm();
                    ((api.I2.PromoViewModel) o0).v();
                case 2:
                    return;
            }
        }
    }
}
