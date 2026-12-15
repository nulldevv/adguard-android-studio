package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a) */
public final class HttpsExclusionsFragment$l$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.S2.HttpsExclusionsViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c.class);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a) self).i;
                    o2 = ((api.S2.HttpsExclusionsViewModel$a) o0).getExclusionsMode();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c) arg1).m();
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(o1);
                    o5 = ((api.S2.HttpsExclusionsViewModel$a) o0).getExclusionsMode();
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c) arg1).m();
                    iA1 = ((api.S2.HttpsExclusionsViewModel) o4).j(o5, arg1);
                    i4 = iA1 ^ 1;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$a) o5).$init(o1, o0);
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$b) o6).$init(o1, o0);
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$c) o7).$init(o1, o0);
                    api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.T(o1, o2, o3, i4, o5, o6, o7);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
