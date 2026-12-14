package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c */
public final class HttpsInstallCAFragment$c {
    public String g;
    /** Landroid/view/View; */
    public Object h;
    public int i;

    /** <init>(Ljava/lang/String;Landroid/view/View;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "copyableText";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "anchorView";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i2 = api.e.g.P2;
        o3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) o3).$init(arg3, arg1, arg2);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$b.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$b) o5).$init(arg3);
        o6 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$c) o6).$init(arg1);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) self).g = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) self).h = arg2;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) self).i = arg3;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) arg1).g;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;)I */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) arg1).i;
        return iA0;
    }
}
