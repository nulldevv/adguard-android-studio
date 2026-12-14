package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.OnboardingActivity */
public final class OnboardingActivity {
    /** Lcom/adguard/android/ui/activity/OnboardingActivity$a; */
    public static Object w;
    /** Le7/g; */
    public Object v;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.OnboardingActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.OnboardingActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.OnboardingActivity.w = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.e.i.e;
        i1 = 0;
        o1 = null;
        i2 = 2;
        i3 = 0;
        o3 = null;
        ((api.Z4.l) self).$init(i0, i1, i2, o3);
        o0 = api.com.adguard.android.ui.activity.OnboardingActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.OnboardingActivity$c) o0).$init(o3);
        o1 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o2 = api.com.adguard.android.ui.viewmodel.onboarding.a.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o4 = api.com.adguard.android.ui.activity.OnboardingActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.OnboardingActivity$d) o4).$init(self);
        o5 = api.com.adguard.android.ui.activity.OnboardingActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.OnboardingActivity$e) o5).$init(o3, self);
        ((api.androidx.lifecycle.ViewModelLazy) o1).$init(o2, o4, o0, o5);
        ((api.com.adguard.android.ui.activity.OnboardingActivity) self).v = o1;
        return;
    }

    /** Q(I)V */
    public static void Q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.l) self).K();
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o1 = ((api.androidx.navigation.NavController) o0).getNavInflater();
                    oA1 = ((api.androidx.navigation.NavInflater) o1).inflate(arg1);
                    o1 = ((api.com.adguard.android.ui.activity.OnboardingActivity) self).R();
                    o1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) o1).w();
                    o2 = api.com.adguard.android.ui.activity.OnboardingActivity$b.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    if (i1 == i2) { block = 7; continue; }
                case 2:
                    i2 = 2;
                    if (i1 == i2) { block = 6; continue; }
                case 3:
                    i2 = 3;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i1 = api.e.f.d7;
                    block = 8; continue;
                case 5:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
                case 6:
                    i1 = api.e.f.c7;
                    block = 8; continue;
                case 7:
                    i1 = api.e.f.d7;
                case 8:
                    ((api.androidx.navigation.NavGraph) oA1).setStartDestination(i1);
                    ((api.androidx.navigation.NavController) o0).setGraph(oA1);
                case 9:
                    return;
            }
        }
    }

    /** R()Lcom/adguard/android/ui/viewmodel/onboarding/a; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.OnboardingActivity) self).v;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.onboarding.a.class);
        return o0;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        ((api.T4.d) self).$parent$r(arg1);
        arg1 = ((api.com.adguard.android.ui.activity.OnboardingActivity) self).R();
        o0 = ((api.android.app.Activity) self).getIntent();
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
        i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy) o1).getCode();
        o2 = "display_strategy_code";
        i0 = ((api.android.content.Intent) o0).getIntExtra(o2, i1);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).S(i0);
        arg1 = ((api.com.adguard.android.ui.activity.OnboardingActivity) self).R();
        o0 = ((api.android.app.Activity) self).getIntent();
        o1 = "navigated_from_preferences";
        i2 = 0;
        o2 = null;
        i0 = ((api.android.content.Intent) o0).getBooleanExtra(o1, i2);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).N(i0);
        iA1 = api.e.g.O4;
        ((api.T4.d) self).setContentView(iA1);
        return;
    }
}
