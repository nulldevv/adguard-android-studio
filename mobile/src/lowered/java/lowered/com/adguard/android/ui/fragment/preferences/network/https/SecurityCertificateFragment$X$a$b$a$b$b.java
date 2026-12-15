package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) */
public final class SecurityCertificateFragment$X$a$b$a$b$b {
    /** Lkotlin/jvm/internal/D; */
    public Object e;
    public boolean i;
    /** Ly4/p; */
    public Object j;
    public int k;
    /** Lkotlin/jvm/internal/D; */
    public Object l;
    public int m;
    public int n;

    /** <init>(Lkotlin/jvm/internal/D;ZLy4/p;ILkotlin/jvm/internal/D;II)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5, int arg6, int arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).n = arg7;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).e;
                    i1 = 1;
                    ((api.kotlin.jvm.internal.Ref$D) o0).e = i1;
                    i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).j;
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).k;
                    ((api.y4.SceneDialog$p) o0).e(i1);
                    block = 6; continue;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).l;
                    i0 = ((api.kotlin.jvm.internal.Ref$D) o0).e;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).j;
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).m;
                case 4:
                    ((api.y4.SceneDialog$p) o0).e(i1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).j;
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b) self).n;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }
}
