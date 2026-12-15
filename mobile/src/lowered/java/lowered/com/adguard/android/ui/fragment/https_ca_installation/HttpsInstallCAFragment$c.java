package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) */
public final class HttpsInstallCAFragment$c {
    public String copyableText;
    /** Landroid/view/View; */
    public Object anchorView;
    public int idx;

    /** <init>(Ljava/lang/String;Landroid/view/View;I)V */
    public static void initialize(Object self, Object copyableText, Object anchorView, int idx) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "copyableText";
        api.kotlin.jvm.internal.Intrinsics.g(copyableText, o0);
        o0 = "anchorView";
        api.kotlin.jvm.internal.Intrinsics.g(anchorView, o0);
        i2 = api.e.g.P2;
        o3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) o3).$init(idx, copyableText, anchorView);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$b.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$b) o5).$init(idx);
        o6 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$c) o6).$init(copyableText);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) self).copyableText = copyableText;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) self).anchorView = anchorView;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) self).idx = idx;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) arg1).copyableText;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;)I */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) arg1).idx;
        return iA0;
    }
}
