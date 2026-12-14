package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.HttpsCaInstallationActivity */
public final class HttpsCaInstallationActivity {
    /** Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$a; */
    public static Object l;
    /** LC3/a; */
    public static Object m;
    /** Le7/g; */
    public Object e;
    /** Le7/g; */
    public Object i;
    /** Le7/g; */
    public Object j;
    /** LJ/q; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.l = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).e = o0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).i = o0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).j = o0;
        o0 = api.J.q.Personal;
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).k = o0;
        return;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onActivityResult(arg1, arg2, arg3);
                    iA3 = 123;
                    if (arg1 != iA3) { block = 3; continue; }
                case 1:
                    arg1 = -1;
                    if (arg2 != arg1) { block = 3; continue; }
                case 2:
                    oA2 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).q();
                    arg3 = api.J.d.a;
                    o0 = api.J.d.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    ((api.m3.e) oA2).a(o0, arg3);
                    oA2 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).r();
                    iA3 = 1;
                    ((api.J.i) oA2).R7(iA3);
                    ((api.android.app.Activity) self).setResult(arg1);
                case 3:
                    ((api.android.app.Activity) self).finish();
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(arg1);
                    arg1 = ((api.android.app.Activity) self).getIntent();
                    o0 = "cert_type";
                    arg1 = ((api.android.content.Intent) arg1).getSerializableExtra(o0);
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = (arg1 instanceof api.J.q ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.J.q.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.J.q.Personal;
                case 6:
                    ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).k = arg1;
                case 7:
                    try {
                        arg1 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).r();
                        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).k;
                        arg1 = ((api.J.i) arg1).V7(o0);
                        if (arg1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg1 = api.java.lang.Throwable.$allocate();
                        o0 = "Intent must not be null";
                        ((api.java.lang.Throwable) arg1).$init(o0);
                        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).t(arg1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        i0 = 123;
                        ((api.androidx.activity.ComponentActivity) self).startActivityForResult(arg1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).t(arg1);
                case 13:
                    return;
            }
        }
    }

    /** q()Lm3/e; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** r()LJ/i; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).e;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J.i.class);
        return o0;
    }

    /** s()LG0/c; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).i;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G0.c.class);
        return o0;
    }

    /** t(Ljava/lang/Throwable;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.m;
        o1 = "Failed to install HTTPS CA";
        ((api.C3.a) o0).warn(o1, arg1);
        arg1 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).s();
        i0 = api.e.l.Td;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.G0.c.P(arg1, i0, i3, i1, o2);
        ((api.android.app.Activity) self).finish();
        return;
    }
}
