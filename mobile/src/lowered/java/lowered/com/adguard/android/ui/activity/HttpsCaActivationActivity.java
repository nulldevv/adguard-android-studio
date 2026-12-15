package lowered.com.adguard.android.ui.activity;

/** HttpsCaActivationActivity.kt (com.adguard.android.ui.activity.HttpsCaActivationActivity) */
public final class HttpsCaActivationActivity {
    /** Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a; */
    public static Object x;
    public boolean curtailed;
    public boolean startFromMain;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.HttpsCaActivationActivity.x = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.i.b;
        ((api.Z4.DefaultNavigationFragmentActivity) self).$init(i0);
        return;
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.app.Activity) self).setResult(i0);
        ((api.Z4.NavigationFragmentActivity) self).$parent$L();
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "outState";
        api.kotlin.jvm.internal.Intrinsics.g(outState, o0);
        o0 = "curtailed";
        i1 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).curtailed;
        ((api.android.os.BaseBundle) outState).putBoolean(o0, i1);
        o0 = "started_from_main";
        i1 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).startFromMain;
        ((api.android.os.BaseBundle) outState).putBoolean(o0, i1);
        ((api.androidx.activity.ComponentActivity) self).$parent$onSaveInstanceState(outState);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Z4.DefaultNavigationFragmentActivity) self).$parent$r(savedInstanceState);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o1 = "curtailed";
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.content.Intent) o0).getBooleanExtra(o1, i2);
                    block = 5; continue;
                case 2:
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.os.BaseBundle) savedInstanceState).getBoolean(o1, i2);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).curtailed = i0;
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o1 = "started_from_main";
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i2 = ((api.android.content.Intent) o0).getBooleanExtra(o1, i2);
                    block = 9; continue;
                case 7:
                    if (savedInstanceState == null) { block = 9; continue; }
                case 8:
                    i2 = ((api.android.os.BaseBundle) savedInstanceState).getBoolean(o1, i2);
                case 9:
                    i0 = 0;
                    o0 = null;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o1 = o0;
                    block = 12; continue;
                case 11:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                case 12:
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    i0 = 1;
                    ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).startFromMain = i0;
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o2 = "cert_type";
                    o0 = ((api.android.content.Intent) o0).getSerializableExtra(o2);
                    ((api.android.os.Bundle) o1).putSerializable(o2, o0);
                    o0 = o1;
                case 14:
                    if (savedInstanceState != null) { block = 22; continue; }
                case 15:
                    iA1 = api.e.f.P6;
                    savedInstanceState = api.androidx.navigation.ActivityKt.findNavController(self, iA1);
                    o1 = ((api.androidx.navigation.NavController) savedInstanceState).getNavInflater();
                    i2 = api.e.i.b;
                    o1 = ((api.androidx.navigation.NavInflater) o1).inflate(i2);
                    i2 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).curtailed;
                    if (i2 != 0) { block = 20; continue; }
                case 16:
                    i2 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).startFromMain;
                    if (i2 != 0) { block = 19; continue; }
                case 17:
                    o2 = api.k3.AndroidVersion.a;
                    i2 = ((api.k3.AndroidVersion) o2).isAndroidROrNewer();
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i2 = api.e.f.S5;
                    block = 21; continue;
                case 20:
                    i2 = api.e.f.T5;
                case 21:
                    ((api.androidx.navigation.NavGraph) o1).setStartDestination(i2);
                    ((api.androidx.navigation.NavController) savedInstanceState).setGraph(o1, o0);
                case 22:
                    return;
            }
        }
    }
}
