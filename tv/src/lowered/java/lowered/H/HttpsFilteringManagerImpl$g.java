package lowered.H;

/** HttpsFilteringManagerImpl.kt (H.h$g) */
public final class HttpsFilteringManagerImpl$g {
    /** LH/h; */
    public Object e;
    /** Lh/d$e; */
    public Object i;

    /** <init>(LH/h;Lh/d$e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.H.HttpsFilteringManagerImpl$g) self).e = arg1;
        ((api.H.HttpsFilteringManagerImpl$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.H.HttpsFilteringManagerImpl$g) self).invoke();
        o0 = api.m6.Unit.a;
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
                    o0 = ((api.H.HttpsFilteringManagerImpl$g) self).e;
                    o0 = api.H.HttpsFilteringManagerImpl.O0(o0);
                    o0 = ((api.D.PermissionsProvider) o0).r();
                    o1 = ((api.java.util.Map) o0).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.D.FilteringPermissionsBundle.class);
                    o3 = ((api.o1.PersistentFilteringPermissionsBundle) o3).getPackageNames();
                    api.n6.q.C(o2, o3);
                    block = 1; continue;
                case 3:
                    o1 = api.n6.q.X0(o2);
                    o2 = ((api.H.HttpsFilteringManagerImpl$g) self).i;
                    o2 = ((api.h.AppsProvider$e) o2).a();
                    i1 = ((api.java.util.HashSet) o1).contains(o2);
                    o2 = ((api.H.HttpsFilteringManagerImpl$g) self).i;
                    i2 = ((api.h.AppsProvider$e) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i0 = ((api.java.util.Map) o0).containsKey(o2);
                    o2 = api.H.HttpsFilteringManager$a.class;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.H.HttpsFilteringManagerImpl$g) self).e;
                    o0 = api.H.HttpsFilteringManagerImpl.z0(o0);
                    o1 = api.H.HttpsFilteringManager$a.a;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.p2.Bus) o0).b(o2, o1);
                    return;
                case 6:
                    o0 = ((api.H.HttpsFilteringManagerImpl$g) self).e;
                    o0 = api.H.HttpsFilteringManagerImpl.O0(o0);
                    ((api.D.PermissionsProvider) o0).s();
                    o0 = ((api.H.HttpsFilteringManagerImpl$g) self).e;
                    o0 = api.H.HttpsFilteringManagerImpl.O0(o0);
                    ((api.D.PermissionsProvider) o0).r();
                    o0 = ((api.H.HttpsFilteringManagerImpl$g) self).e;
                    o0 = api.H.HttpsFilteringManagerImpl.z0(o0);
                    o1 = api.H.HttpsFilteringManager$a.a;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.p2.Bus) o0).b(o2, o1);
                    return;
            }
        }
    }
}
