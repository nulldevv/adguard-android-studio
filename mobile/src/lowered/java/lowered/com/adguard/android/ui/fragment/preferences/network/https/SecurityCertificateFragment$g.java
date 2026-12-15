package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) */
public final class SecurityCertificateFragment$g {
    public int title;
    public int summary;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) self).i = arg1;
        i1 = api.e.g.U2;
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$a) o2).$init(arg2, arg3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$b) o4).$init(arg2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$c) o5).$init(arg3);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) self).title = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) self).summary = arg3;
        return;
    }

    /** i()I */
    public static int getSummary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) self).summary;
        return i0;
    }

    /** j()I */
    public static int getTitle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) self).title;
        return i0;
    }
}
