package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a */
public final class HttpsInstallCAFragment$a {
    /** LI2/I$a; */
    public Object g;
    public boolean h;
    /** Lt7/a; */
    public Object i;
    public String j;

    /** <init>(LI2/I$a;ZLt7/a;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "tooltipType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "onHeaderClick";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "settingsLabelIdentifier";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        i2 = api.e.g.O2;
        o3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) o3).$init(arg4, arg2, arg3, arg1);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$b.e;
        o6 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$c) o6).$init(arg1, arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).g = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).h = arg2;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).i = arg3;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) self).j = arg4;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)Z */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) arg1).h;
        return iA0;
    }

    /** j(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)LI2/I$a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) arg1).g;
        return arg1;
    }
}
