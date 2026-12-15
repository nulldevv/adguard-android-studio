package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a) */
public final class HttpsExclusionsFragment$m$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$set";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a) self).e;
                    arg1 = ((api.C5.OptionalHolder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.S2.HttpsExclusionsViewModel$a.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.S2.HttpsExclusionsViewModel$a) arg1).getExclusionsMode();
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = -1;
                    block = 6; continue;
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                case 6:
                    i1 = 1;
                    if (iA1 == i1) { block = 10; continue; }
                case 7:
                    i1 = 2;
                    if (iA1 == i1) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    iA1 = api.e.l.me;
                    o0 = api.java.lang.Integer.valueOf(iA1);
                    block = 11; continue;
                case 10:
                    iA1 = api.e.l.le;
                    o0 = api.java.lang.Integer.valueOf(iA1);
                case 11:
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a) self).i;
                    i2 = ((api.java.lang.Number) o0).intValue();
                    iA1 = 0;
                    arg1 = null;
                    o3 = new api.java.lang.Object[iA1];
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    arg1 = "";
                case 15:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a) self).a(arg1);
        return arg1;
    }
}
