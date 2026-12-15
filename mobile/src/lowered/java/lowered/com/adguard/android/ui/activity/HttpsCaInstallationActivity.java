package lowered.com.adguard.android.ui.activity;

/** HttpsCaInstallationActivity.kt (com.adguard.android.ui.activity.HttpsCaInstallationActivity) */
public final class HttpsCaInstallationActivity {
    /** Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$a; */
    public static Object l;
    /** LC3/a; */
    public static Object m;
    /** Le7/g; */
    public Object httpsFilteringManager;
    /** Le7/g; */
    public Object notificationManager;
    /** Le7/g; */
    public Object bus;
    /** LJ/q; */
    public Object securityCaType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.l = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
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
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).httpsFilteringManager = o0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).notificationManager = o0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).bus = o0;
        o0 = api.J.SecurityCertificateType.Personal;
        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).securityCaType = o0;
        return;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onActivityResult(requestCode, resultCode, data);
                    iA3 = 123;
                    if (requestCode != iA3) { block = 3; continue; }
                case 1:
                    requestCode = -1;
                    if (resultCode != requestCode) { block = 3; continue; }
                case 2:
                    oA2 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).getBus();
                    data = api.J.CheckHttpsCaEvent.a;
                    o0 = api.J.CheckHttpsCaEvent.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) oA2).a(o0, data);
                    oA2 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).getHttpsFilteringManager();
                    iA3 = 1;
                    ((api.J.HttpsFilteringManager) oA2).R7(iA3);
                    ((api.android.app.Activity) self).setResult(requestCode);
                case 3:
                    ((api.android.app.Activity) self).finish();
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(savedInstanceState);
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    o0 = "cert_type";
                    savedInstanceState = ((api.android.content.Intent) savedInstanceState).getSerializableExtra(o0);
                    if (savedInstanceState == null) { block = 7; continue; }
                case 1:
                    i0 = (savedInstanceState instanceof api.J.SecurityCertificateType ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.J.SecurityCertificateType.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    savedInstanceState = null;
                case 4:
                    if (savedInstanceState != null) { block = 6; continue; }
                case 5:
                    savedInstanceState = api.J.SecurityCertificateType.Personal;
                case 6:
                    ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).securityCaType = savedInstanceState;
                case 7:
                    try {
                        savedInstanceState = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).getHttpsFilteringManager();
                        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).securityCaType;
                        savedInstanceState = ((api.J.HttpsFilteringManager) savedInstanceState).V7(o0);
                        if (savedInstanceState != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        savedInstanceState = api.java.lang.Throwable.$allocate();
                        o0 = "Intent must not be null";
                        ((api.java.lang.Throwable) savedInstanceState).$init(o0);
                        ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).t(savedInstanceState);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        savedInstanceState = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        i0 = 123;
                        ((api.androidx.activity.ComponentActivity) self).startActivityForResult(savedInstanceState, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).t(savedInstanceState);
                case 13:
                    return;
            }
        }
    }

    /** q()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** r()LJ/i; */
    public static Object getHttpsFilteringManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).httpsFilteringManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J.HttpsFilteringManager.class);
        return o0;
    }

    /** s()LG0/c; */
    public static Object getNotificationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).notificationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G0.NotificationManager.class);
        return o0;
    }

    /** t(Ljava/lang/Throwable;)V */
    public static void t(Object self, Object throwable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.m;
        o1 = "Failed to install HTTPS CA";
        ((api.C3.AsyncLoggerDecorator) o0).warn(o1, throwable);
        throwable = ((api.com.adguard.android.ui.activity.HttpsCaInstallationActivity) self).getNotificationManager();
        i0 = api.e.l.Td;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.G0.NotificationManager.P(throwable, i0, i3, i1, o2);
        ((api.android.app.Activity) self).finish();
        return;
    }
}
