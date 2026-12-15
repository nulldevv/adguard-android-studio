package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) */
public final class SecurityCertificateFragment$f {
    public String title;
    public int summary;
    /** [Le7/n; */
    public Object[] summaryLinks;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Ljava/lang/String;I[Le7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "title";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "summaryLinks";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).j = arg1;
        i2 = api.e.g.U2;
        o3 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) o3).$init(arg2, arg4, arg3);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$b) o5).$init(arg2);
        o6 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$c) o6).$init(arg3);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).title = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).summary = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).summaryLinks = arg4;
        return;
    }

    /** i()I */
    public static int getSummary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).summary;
        return i0;
    }

    /** j()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).title;
        return o0;
    }
}
