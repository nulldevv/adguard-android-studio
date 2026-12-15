package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) */
public final class HttpsFilteredAppsFragment$a$a {
    public String e;
    public boolean i;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment; */
    public Object j;
    public boolean k;
    public String l;
    /** LX4/a; */
    public Object m;
    /** LC5/a; */
    public Object n;
    public int o;

    /** <init>(Ljava/lang/String;ZLcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;ZLjava/lang/String;LX4/a;LC5/a;I)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).o = arg8;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleTitle(arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).i;
                    iA3 = 0;
                    arg3 = null;
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).j;
                    i2 = api.e.l.Y3;
                    o3 = new api.java.lang.Object[i0];
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).k;
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).j;
                    i2 = api.e.l.Vf;
                    o3 = new api.java.lang.Object[i0];
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
                    block = 5; continue;
                case 4:
                    arg1 = arg3;
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleNote(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).j;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.F(arg1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).l;
                    arg1 = ((api.x5.MemCache) arg1).i(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.Icon.class);
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.E5.Icon) arg1).a();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).m;
                    arg1 = api.X4.ViewColorStrategyExtensions.f(arg1, o1);
                    block = 9; continue;
                case 8:
                    arg1 = arg3;
                case 9:
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).i;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).n;
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) arg1).booleanValue();
                case 11:
                    arg1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a$a.$allocate();
                    i2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).n;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).j;
                    i5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).o;
                    o1 = arg1;
                    o6 = arg2;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a$a) o1).$init(i2, o3, o4, i5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).w(i0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).m;
                    api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
