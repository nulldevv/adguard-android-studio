package lowered.J;

/** HttpsFilteringManagerImpl.kt (J.j$p) */
public final class HttpsFilteringManagerImpl$p {
    /** LJ/j; */
    public Object e;
    /** Lh/d$e; */
    public Object i;

    /** <init>(LJ/j;Lh/d$e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.J.HttpsFilteringManagerImpl$p) self).e = arg1;
        ((api.J.HttpsFilteringManagerImpl$p) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.J.HttpsFilteringManagerImpl$p) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl$p) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.c2(o0);
                    o0 = ((api.F.PermissionsProvider) o0).v();
                    o1 = ((api.java.util.Map) o0).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.F.FilteringPermissionsBundle.class);
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o3).getPackageNames();
                    api.f7.q.C(o2, o3);
                    block = 1; continue;
                case 3:
                    o1 = api.f7.q.X0(o2);
                    o2 = ((api.J.HttpsFilteringManagerImpl$p) self).i;
                    o2 = ((api.h.AppsProvider$e) o2).a();
                    i1 = ((api.java.util.HashSet) o1).contains(o2);
                    o2 = ((api.J.HttpsFilteringManagerImpl$p) self).i;
                    i2 = ((api.h.AppsProvider$e) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i0 = ((api.java.util.Map) o0).containsKey(o2);
                    o2 = api.J.HttpsFilteringManager$a.class;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.J.HttpsFilteringManagerImpl$p) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.D(o0);
                    o1 = api.J.HttpsFilteringManager$a.a;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(o2, o1);
                    return;
                case 6:
                    o0 = ((api.J.HttpsFilteringManagerImpl$p) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.c2(o0);
                    ((api.F.PermissionsProvider) o0).w();
                    o0 = ((api.J.HttpsFilteringManagerImpl$p) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.c2(o0);
                    ((api.F.PermissionsProvider) o0).v();
                    o0 = ((api.J.HttpsFilteringManagerImpl$p) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.D(o0);
                    o1 = api.J.HttpsFilteringManager$a.a;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(o2, o1);
                    return;
            }
        }
    }
}
