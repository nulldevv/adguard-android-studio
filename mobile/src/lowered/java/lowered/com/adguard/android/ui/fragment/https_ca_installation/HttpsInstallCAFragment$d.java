package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) */
public final class HttpsInstallCAFragment$d {
    /** Ljava/lang/CharSequence; */
    public Object text;
    public int idx;

    /** <init>(Ljava/lang/CharSequence;I)V */
    public static void initialize(Object self, Object text, int idx) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        i1 = api.e.g.Q2;
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$a) o2).$init(text);
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$b.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$b) o4).$init(idx);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$c) o5).$init(text);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) self).text = text;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) self).idx = idx;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$d;)I */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) arg1).idx;
        return iA0;
    }

    /** j(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$d;)Ljava/lang/CharSequence; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) arg1).text;
        return arg1;
    }
}
