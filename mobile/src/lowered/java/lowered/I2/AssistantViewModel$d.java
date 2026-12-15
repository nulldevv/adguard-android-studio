package lowered.I2;

/** AssistantViewModel.kt (I2.m$d) */
public final class AssistantViewModel$d {
    /** LI2/m; */
    public Object e;

    /** <init>(LI2/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.AssistantViewModel$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AssistantViewModel$d) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AssistantViewModel$d) self).e;
                    o0 = api.I2.AssistantViewModel.c(o0);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = api.h.ManagedAppsProvider$a.a(o0, i3, i1, o2);
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h.AppsProvider$d.class);
                    o3 = ((api.h.AppsProvider$d) o1).b();
                    i4 = ((api.h.AppsProvider$d) o1).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o1 = ((api.h.AppsProvider$d) o1).a();
                    o1 = api.e7.Tuples$t.a(o4, o1);
                    o1 = api.e7.Tuples$t.a(o3, o1);
                    o3 = ((api.e7.Tuples$n) o1).c();
                    o1 = ((api.e7.Tuples$n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    return o2;
            }
        }
    }
}
