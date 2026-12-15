package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a) */
public final class HttpsExclusionsFragment$a {
    /** Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public Object exclusionsMode;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "exclusionsMode";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a) self).h = arg1;
        i2 = api.e.g.N2;
        o3 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$a) o3).$init(arg1, arg2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$b.e;
        o6 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$c) o6).$init(arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$A) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a) self).exclusionsMode = arg2;
        return;
    }

    /** i()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object getExclusionsMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a) self).exclusionsMode;
        return o0;
    }
}
