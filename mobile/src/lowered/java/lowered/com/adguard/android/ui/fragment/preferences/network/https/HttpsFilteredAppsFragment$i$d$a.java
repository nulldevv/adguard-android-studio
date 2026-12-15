package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) */
public final class HttpsFilteredAppsFragment$i$d$a {
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    /** LD4/j; */
    public Object j;
    /** Ly4/p; */
    public Object k;
    public int l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Ljava/util/List;LD4/j;Ly4/p;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.M(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    i4 = ((api.h.AppsProvider$d) o3).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o3 = ((api.h.AppsProvider$d) o3).b();
                    o3 = api.e7.Tuples$t.a(o4, o3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o4 = ((api.e7.Tuples$n) o3).c();
                    o5 = ((api.java.util.Map) o1).get(o4);
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o1).put(o4, o5);
                case 7:
                    o5 = bridge.Runtime.cast(o5, api.java.util.ArrayList.class);
                    o3 = ((api.e7.Tuples$n) o3).d();
                    ((api.java.util.ArrayList) o5).add(o3);
                    block = 4; continue;
                case 8:
                    o1 = api.f7.L.u(o1);
                    i2 = 1;
                    ((api.S2.HttpsFilteredAppsViewModel) o0).n(o1, i2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).j;
                    ((api.D4.DialogProgressAnimation$j) o0).stop();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).k;
                    ((api.y4.DialogInterface) o0).dismiss();
                    o0 = api.a5.Snack$h.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.I(o1);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    i1 = 0;
                    o1 = null;
                case 10:
                    ((api.a5.Snack$h) o0).$init(o1);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a) self).l;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).r(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                    return;
            }
        }
    }
}
