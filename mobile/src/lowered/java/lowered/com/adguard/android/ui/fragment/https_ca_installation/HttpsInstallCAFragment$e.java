package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) */
public final class HttpsInstallCAFragment$e {
    public int textRes;
    public int idx;
    /** Lt7/a; */
    public Object action;

    /** <init>(IILt7/a;)V */
    public static void initialize(Object self, int textRes, int idx, Object action) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        i2 = api.e.g.Q2;
        o3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$a.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$a) o3).$init(textRes, idx, action);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$b.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$b) o5).$init(idx);
        o6 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$c) o6).$init(textRes);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) self).textRes = textRes;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) self).idx = idx;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) self).action = action;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$e;)I */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) arg1).idx;
        return iA0;
    }

    /** j(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$e;)I */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) arg1).textRes;
        return iA0;
    }
}
