package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) */
public final class HttpsInstallCAFragment$a {
    /** LI2/I$a; */
    public Object tooltipType;
    public boolean expanded;
    /** Lt7/a; */
    public Object onHeaderClick;
    public String settingsLabelIdentifier;

    /** <init>(LI2/I$a;ZLt7/a;Ljava/lang/String;)V */
    public static void initialize(Object self, Object tooltipType, int expanded, Object onHeaderClick, Object settingsLabelIdentifier) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "tooltipType";
        api.kotlin.jvm.internal.Intrinsics.g(tooltipType, o0);
        o0 = "onHeaderClick";
        api.kotlin.jvm.internal.Intrinsics.g(onHeaderClick, o0);
        o0 = "settingsLabelIdentifier";
        api.kotlin.jvm.internal.Intrinsics.g(settingsLabelIdentifier, o0);
        i2 = api.e.g.O2;
        o3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) o3).$init(settingsLabelIdentifier, expanded, onHeaderClick, tooltipType);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$b.e;
        o6 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$c) o6).$init(tooltipType, expanded);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).tooltipType = tooltipType;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).expanded = expanded;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).onHeaderClick = onHeaderClick;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).settingsLabelIdentifier = settingsLabelIdentifier;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)Z */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) arg1).expanded;
        return iA0;
    }

    /** j(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)LI2/I$a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) arg1).tooltipType;
        return arg1;
    }
}
