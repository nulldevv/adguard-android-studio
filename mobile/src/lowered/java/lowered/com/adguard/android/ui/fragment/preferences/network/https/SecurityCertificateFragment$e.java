package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) */
public final class SecurityCertificateFragment$e {
    public int title;
    public int summary;
    public int buttonText;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "onButtonClick";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) self).j = arg1;
        i2 = api.e.g.U2;
        o3 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$a) o3).$init(arg2, arg3, arg4, arg5);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$b) o5).$init(arg2);
        o6 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$c) o6).$init(arg3, arg4);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) self).title = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) self).summary = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) self).buttonText = arg4;
        return;
    }

    /** i()I */
    public static int getButtonText(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) self).buttonText;
        return i0;
    }

    /** j()I */
    public static int getSummary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) self).summary;
        return i0;
    }

    /** k()I */
    public static int getTitle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) self).title;
        return i0;
    }
}
