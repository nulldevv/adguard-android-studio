package lowered.F;

/** PermissionsProvider.kt (F.b$j) */
public final class PermissionsProvider$j {
    /** [LF/b$e; */
    public Object[] e;
    /** LF/b; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;

    /** <init>([LF/b$e;LF/b;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.F.PermissionsProvider$j) self).e = arg1;
        ((api.F.PermissionsProvider$j) self).i = arg2;
        ((api.F.PermissionsProvider$j) self).j = arg3;
        ((api.F.PermissionsProvider$j) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.F.PermissionsProvider$j) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.F.PermissionsProvider$j) self).e;
                    o1 = api.F.PermissionsProvider$e.TrafficFiltering;
                    i0 = api.f7.i.D(o0, o1);
                    i8 = 10;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.F.PermissionsProvider$j) self).i;
                    o0 = ((api.F.PermissionsProvider) o1).getFilterTrafficDefaultExclusions();
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o0, i8);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.FilteringExclusion.class);
                    o2 = ((api.D1.FilteringExclusion) o2).a();
                    ((api.java.util.Collection) o3).add(o2);
                    block = 2; continue;
                case 4:
                    o4 = ((api.F.PermissionsProvider$j) self).j;
                    o5 = ((api.F.PermissionsProvider$j) self).k;
                    o6 = api.F.PermissionsProvider$j$c.e;
                    o7 = api.F.PermissionsProvider$j$d.e;
                    o2 = arg1;
                    api.F.PermissionsProvider.a(o1, o2, o3, o4, o5, o6, o7);
                case 5:
                    o0 = ((api.F.PermissionsProvider$j) self).e;
                    o1 = api.F.PermissionsProvider$e.AdBlocking;
                    i0 = api.f7.i.D(o0, o1);
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    o1 = ((api.F.PermissionsProvider$j) self).i;
                    o0 = ((api.F.PermissionsProvider) o1).getBlockAdsDefaultExclusions();
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o0, i8);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.FilteringExclusion.class);
                    o2 = ((api.D1.FilteringExclusion) o2).a();
                    ((api.java.util.Collection) o3).add(o2);
                    block = 7; continue;
                case 9:
                    o4 = ((api.F.PermissionsProvider$j) self).j;
                    o5 = ((api.F.PermissionsProvider$j) self).k;
                    o6 = api.F.PermissionsProvider$j$e.e;
                    o7 = api.F.PermissionsProvider$j$f.e;
                    o2 = arg1;
                    api.F.PermissionsProvider.a(o1, o2, o3, o4, o5, o6, o7);
                case 10:
                    o0 = ((api.F.PermissionsProvider$j) self).e;
                    o1 = api.F.PermissionsProvider$e.HttpsFiltering;
                    i0 = api.f7.i.D(o0, o1);
                    if (i0 == 0) { block = 15; continue; }
                case 11:
                    o1 = ((api.F.PermissionsProvider$j) self).i;
                    o0 = ((api.F.PermissionsProvider) o1).getFilterHttpsTrafficDefaultExclusions();
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o0, i8);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.FilteringExclusion.class);
                    o2 = ((api.D1.FilteringExclusion) o2).a();
                    ((api.java.util.Collection) o3).add(o2);
                    block = 12; continue;
                case 14:
                    o4 = ((api.F.PermissionsProvider$j) self).j;
                    o5 = ((api.F.PermissionsProvider$j) self).k;
                    o6 = api.F.PermissionsProvider$j$g.e;
                    o7 = api.F.PermissionsProvider$j$h.e;
                    o2 = arg1;
                    api.F.PermissionsProvider.a(o1, o2, o3, o4, o5, o6, o7);
                    o1 = ((api.F.PermissionsProvider$j) self).i;
                    o3 = ((api.F.PermissionsProvider) o1).getFilterHttpsTrafficDefaultInclusions();
                    o4 = ((api.F.PermissionsProvider$j) self).j;
                    o5 = ((api.F.PermissionsProvider$j) self).k;
                    o6 = api.F.PermissionsProvider$j$a.e;
                    o7 = api.F.PermissionsProvider$j$b.e;
                    api.F.PermissionsProvider.a(o1, o2, o3, o4, o5, o6, o7);
                case 15:
                    return;
            }
        }
    }
}
