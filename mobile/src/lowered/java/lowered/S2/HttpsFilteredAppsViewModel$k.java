package lowered.S2;

/** HttpsFilteredAppsViewModel.kt (S2.b$k) */
public final class HttpsFilteredAppsViewModel$k {
    /** LS2/b; */
    public Object e;

    /** <init>(LS2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.S2.HttpsFilteredAppsViewModel$k) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.S2.HttpsFilteredAppsViewModel$k) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$k) self).e;
                    o0 = api.S2.HttpsFilteredAppsViewModel.a(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    i2 = ((api.h.AppsProvider$d) o2).c();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$k) self).e;
                    o0 = api.S2.HttpsFilteredAppsViewModel.e(o0);
                    o2 = api.S2.HttpsFilteredAppsViewModel$k$a.e;
                    o0 = ((api.J.HttpsFilteringManager) o0).B6(o1, o2);
                    ((api.m3.Future) o0).c();
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$k) self).e;
                    o0 = api.S2.HttpsFilteredAppsViewModel.c(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.S2.HttpsFilteredAppsViewModel$k) self).e;
                    o1 = api.S2.HttpsFilteredAppsViewModel.e(o1);
                    o1 = ((api.J.HttpsFilteringManager) o1).C1();
                    ((api.J.HttpsFilteringChecker) o0).e(o1);
                case 5:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel$k) self).e;
                    api.S2.HttpsFilteredAppsViewModel.l(o0);
                    return;
            }
        }
    }
}
