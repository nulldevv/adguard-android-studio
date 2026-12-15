package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) */
public final class HttpsFilteredAppsFragment$i$c$a$a$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.S2.HttpsFilteredAppsViewModel$h.class);
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$h) o0).c();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.S2.HttpsFilteredAppsViewModel$d.class);
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.E(o1, o4);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a$a) o0).$init();
                    o0 = api.f7.q.S0(o2, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.S2.HttpsFilteredAppsViewModel$h.class);
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$h) o0).e();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.S2.HttpsFilteredAppsViewModel$e.class);
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$b.$allocate();
                    o5 = ((api.S2.HttpsFilteredAppsViewModel$e) o3).a();
                    o5 = ((api.h.AppsProvider$d) o5).a();
                    o3 = ((api.S2.HttpsFilteredAppsViewModel$e) o3).a();
                    o3 = ((api.h.AppsProvider$d) o3).b();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$b) o4).$init(o1, o5, o3);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 4; continue;
                case 6:
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a$b) o0).$init();
                    o0 = api.f7.q.S0(o2, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    return;
            }
        }
    }
}
