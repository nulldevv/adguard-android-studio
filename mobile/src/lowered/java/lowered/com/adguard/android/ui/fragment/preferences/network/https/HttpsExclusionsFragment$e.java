package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) */
public final class HttpsExclusionsFragment$e {
    /** LC5/a; */
    public Object enabled;
    public String rule;
    /** LC5/b; */
    public Object exclusionEntityHolder;
    /** LC5/b; */
    public Object onExclusionEntityCheckedHolder;
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/a;Ljava/lang/String;LC5/b;LC5/b;LX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).l = arg1;
        i1 = api.e.g.G3;
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) o2).$init(arg5, arg6, arg2, arg4);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$b) o4).$init(arg3);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$c) o5).$init(arg2, arg6);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).enabled = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).rule = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).exclusionEntityHolder = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).onExclusionEntityCheckedHolder = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).colorStrategy = arg6;
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/a;Ljava/lang/String;LC5/b;LX4/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        o0 = "enabled";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "exclusionEntityHolder";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o6 = api.C5.OptionalHolder.$allocate();
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.C5.OptionalHolder) o6).$init(o0, i1, o0);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o7 = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) o1).$init(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** i()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).colorStrategy;
        return o0;
    }

    /** j()LC5/a; */
    public static Object getEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).enabled;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object getRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).rule;
        return o0;
    }

    /** l(Z)V */
    public static void l(Object self, int checked) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) self).onExclusionEntityCheckedHolder;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.functions.Function1.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.Boolean.valueOf(checked);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(oA1);
                case 2:
                    return;
            }
        }
    }
}
