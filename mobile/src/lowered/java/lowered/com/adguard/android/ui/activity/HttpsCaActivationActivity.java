package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.HttpsCaActivationActivity */
public final class HttpsCaActivationActivity {
    /** Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a; */
    public static Object x;
    public boolean v;
    public boolean w;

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
        ((api.Z4.e) self).$init(i0);
        return;
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.app.Activity) self).setResult(i0);
        ((api.Z4.l) self).$parent$L();
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "outState";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "curtailed";
        i1 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).v;
        ((api.android.os.BaseBundle) arg1).putBoolean(o0, i1);
        o0 = "started_from_main";
        i1 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).w;
        ((api.android.os.BaseBundle) arg1).putBoolean(o0, i1);
        ((api.androidx.activity.ComponentActivity) self).$parent$onSaveInstanceState(arg1);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Z4.e) self).$parent$r(arg1);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o1 = "curtailed";
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.content.Intent) o0).getBooleanExtra(o1, i2);
                    block = 5; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.os.BaseBundle) arg1).getBoolean(o1, i2);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).v = i0;
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o1 = "started_from_main";
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i2 = ((api.android.content.Intent) o0).getBooleanExtra(o1, i2);
                    block = 9; continue;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    i2 = ((api.android.os.BaseBundle) arg1).getBoolean(o1, i2);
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
                    ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).w = i0;
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o2 = "cert_type";
                    o0 = ((api.android.content.Intent) o0).getSerializableExtra(o2);
                    ((api.android.os.Bundle) o1).putSerializable(o2, o0);
                    o0 = o1;
                case 14:
                    if (arg1 != null) { block = 22; continue; }
                case 15:
                    iA1 = api.e.f.P6;
                    arg1 = api.androidx.navigation.ActivityKt.findNavController(self, iA1);
                    o1 = ((api.androidx.navigation.NavController) arg1).getNavInflater();
                    i2 = api.e.i.b;
                    o1 = ((api.androidx.navigation.NavInflater) o1).inflate(i2);
                    i2 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).v;
                    if (i2 != 0) { block = 20; continue; }
                case 16:
                    i2 = ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity) self).w;
                    if (i2 != 0) { block = 19; continue; }
                case 17:
                    o2 = api.k3.a.a;
                    i2 = ((api.k3.a) o2).g();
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
                    ((api.androidx.navigation.NavController) arg1).setGraph(o1, o0);
                case 22:
                    return;
            }
        }
    }
}
