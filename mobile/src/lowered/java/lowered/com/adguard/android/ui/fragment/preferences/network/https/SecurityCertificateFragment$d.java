package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) */
public final class SecurityCertificateFragment$d {
    public int title;
    public int summary;
    public int buttonText;
    /** Lt7/a; */
    public Object onButtonClick;
    /** [Le7/n; */
    public Object[] summaryLinks;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIILt7/a;[Le7/n;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0, i16 = 0;
        o9 = self;
        i10 = arg2;
        i11 = arg3;
        i12 = arg4;
        o13 = arg5;
        o14 = arg6;
        o0 = "onButtonClick";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "summaryLinks";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o9).l = o0;
        i6 = api.e.g.U2;
        o7 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a.$allocate();
        o0 = o7;
        i1 = arg2;
        o2 = arg6;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) o0).$init(i1, o2, i3, i4, o5);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$b) o4).$init(i10);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$c) o5).$init(i11, i12);
        i8 = 36;
        i15 = 0;
        o15 = null;
        i3 = 0;
        o3 = null;
        i16 = 0;
        o16 = null;
        o0 = self;
        i1 = i6;
        o2 = o7;
        i6 = i16;
        i7 = i8;
        o8 = o15;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o9).title = i10;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o9).summary = i11;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o9).buttonText = i12;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o9).onButtonClick = o13;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o9).summaryLinks = o14;
        return;
    }

    /** i()I */
    public static int getButtonText(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) self).buttonText;
        return i0;
    }

    /** j()I */
    public static int getSummary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) self).summary;
        return i0;
    }

    /** k()I */
    public static int getTitle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) self).title;
        return i0;
    }
}
