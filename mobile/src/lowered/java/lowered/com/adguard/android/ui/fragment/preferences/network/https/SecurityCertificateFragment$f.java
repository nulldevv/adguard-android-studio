package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f */
public final class SecurityCertificateFragment$f {
    public String g;
    public int h;
    /** [Le7/n; */
    public Object[] i;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Ljava/lang/String;I[Le7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "title";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "summaryLinks";
        api.kotlin.jvm.internal.p.g(arg4, o0);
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
        ((api.N4.S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).g = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).h = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).i = arg4;
        return;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).h;
        return i0;
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) self).g;
        return o0;
    }
}
