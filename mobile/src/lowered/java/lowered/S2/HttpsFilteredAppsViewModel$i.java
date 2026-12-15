package lowered.S2;

/** HttpsFilteredAppsViewModel.kt (S2.b$i) */
public final class HttpsFilteredAppsViewModel$i {
    /** Ljava/util/Map; */
    public Object e;
    /** LS2/b; */
    public Object i;
    public boolean j;

    /** <init>(Ljava/util/Map;LS2/b;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.S2.HttpsFilteredAppsViewModel$i) self).e = arg1;
        ((api.S2.HttpsFilteredAppsViewModel$i) self).i = arg2;
        ((api.S2.HttpsFilteredAppsViewModel$i) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.S2.HttpsFilteredAppsViewModel$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$i) self).e;
                    o1 = ((api.S2.HttpsFilteredAppsViewModel$i) self).i;
                    i2 = ((api.S2.HttpsFilteredAppsViewModel$i) self).j;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = api.S2.HttpsFilteredAppsViewModel.e(o1);
                    o5 = api.S2.HttpsFilteredAppsViewModel$i$a.$allocate();
                    ((api.S2.HttpsFilteredAppsViewModel$i$a) o5).$init(i2);
                    o3 = ((api.J.HttpsFilteringManager) o4).T6(i3, o5);
                    ((api.m3.Future) o3).c();
                    o3 = api.S2.HttpsFilteredAppsViewModel.c(o1);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    o4 = api.S2.HttpsFilteredAppsViewModel.e(o1);
                    o4 = ((api.J.HttpsFilteringManager) o4).C1();
                    ((api.J.HttpsFilteringChecker) o3).e(o4);
                    block = 1; continue;
                case 4:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$i) self).i;
                    api.S2.HttpsFilteredAppsViewModel.l(o0);
                    return;
            }
        }
    }
}
