package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) */
public final class HttpsFilteredAppsFragment$q$a$a$a {
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment; */
    public Object e;
    /** LD4/j; */
    public Object i;
    /** Ly4/b; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LD4/j;Ly4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.M(o0);
                    ((api.S2.HttpsFilteredAppsViewModel) o0).A();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).i;
                    ((api.D4.DialogProgressAnimation$j) o0).stop();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).j;
                    ((api.y4.DialogInterface) o0).dismiss();
                    o0 = api.a5.Snack$h.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.I(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    i1 = 0;
                    o1 = null;
                case 2:
                    ((api.a5.Snack$h) o0).$init(o1);
                    i1 = api.e.l.re;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).r(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                    return;
            }
        }
    }
}
