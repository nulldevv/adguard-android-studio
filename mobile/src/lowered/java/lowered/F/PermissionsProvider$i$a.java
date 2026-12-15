package lowered.F;

/** PermissionsProvider.kt (F.b$i$a) */
public final class PermissionsProvider$i$a {
    /** LF/b$e; */
    public Object e;
    /** LF/b; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;
    /** Ljava/util/Map; */
    public Object l;

    /** <init>(LF/b$e;LF/b;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.F.PermissionsProvider$i$a) self).e = arg1;
        ((api.F.PermissionsProvider$i$a) self).i = arg2;
        ((api.F.PermissionsProvider$i$a) self).j = arg3;
        ((api.F.PermissionsProvider$i$a) self).k = arg4;
        ((api.F.PermissionsProvider$i$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.F.PermissionsProvider$i$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.F.PermissionsProvider$i$a) self).e;
                    o1 = api.F.PermissionsProvider$e.TrafficFiltering;
                    i2 = 10;
                    if (o0 != o1) { block = 8; continue; }
                case 1:
                    o0 = ((api.F.PermissionsProvider$i$a) self).i;
                    o0 = ((api.F.PermissionsProvider) o0).getFilterTrafficDefaultExclusions();
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.D1.FilteringExclusion.class);
                    o3 = ((api.D1.FilteringExclusion) o3).a();
                    ((api.java.util.Collection) o1).add(o3);
                    block = 2; continue;
                case 4:
                    o0 = ((api.F.PermissionsProvider$i$a) self).j;
                    o1 = api.f7.q.d1(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = ((api.java.util.Set) o1).contains(o3);
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    o4 = ((api.F.PermissionsProvider$i$a) self).i;
                    o6 = ((api.F.PermissionsProvider$i$a) self).j;
                    o7 = ((api.F.PermissionsProvider$i$a) self).k;
                    o8 = ((api.F.PermissionsProvider$i$a) self).l;
                    o9 = api.F.PermissionsProvider$i$a$c.e;
                    o10 = api.F.PermissionsProvider$i$a$d.e;
                    o5 = arg1;
                    api.F.PermissionsProvider.a(o4, o5, o6, o7, o8, o9, o10);
                    block = 29; continue;
                case 8:
                    o0 = ((api.F.PermissionsProvider$i$a) self).e;
                    o1 = api.F.PermissionsProvider$e.AdBlocking;
                    if (o0 != o1) { block = 16; continue; }
                case 9:
                    o0 = ((api.F.PermissionsProvider$i$a) self).i;
                    o0 = ((api.F.PermissionsProvider) o0).getBlockAdsDefaultExclusions();
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.D1.FilteringExclusion.class);
                    o3 = ((api.D1.FilteringExclusion) o3).a();
                    ((api.java.util.Collection) o1).add(o3);
                    block = 10; continue;
                case 12:
                    o0 = ((api.F.PermissionsProvider$i$a) self).j;
                    o1 = api.f7.q.d1(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = ((api.java.util.Set) o1).contains(o3);
                    if (i3 == 0) { block = 13; continue; }
                case 15:
                    o4 = ((api.F.PermissionsProvider$i$a) self).i;
                    o6 = ((api.F.PermissionsProvider$i$a) self).j;
                    o7 = ((api.F.PermissionsProvider$i$a) self).k;
                    o8 = ((api.F.PermissionsProvider$i$a) self).l;
                    o9 = api.F.PermissionsProvider$i$a$e.e;
                    o10 = api.F.PermissionsProvider$i$a$f.e;
                    o5 = arg1;
                    api.F.PermissionsProvider.a(o4, o5, o6, o7, o8, o9, o10);
                    block = 29; continue;
                case 16:
                    o0 = ((api.F.PermissionsProvider$i$a) self).e;
                    o1 = api.F.PermissionsProvider$e.HttpsFiltering;
                    if (o0 != o1) { block = 24; continue; }
                case 17:
                    o0 = ((api.F.PermissionsProvider$i$a) self).i;
                    o0 = ((api.F.PermissionsProvider) o0).getFilterHttpsTrafficDefaultExclusions();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 18:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.FilteringExclusion.class);
                    o2 = ((api.D1.FilteringExclusion) o2).a();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 18; continue;
                case 20:
                    o0 = ((api.F.PermissionsProvider$i$a) self).j;
                    o1 = api.f7.q.d1(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 21:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 24; continue; }
                case 22:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i2 = ((api.java.util.Set) o1).contains(o2);
                    if (i2 == 0) { block = 21; continue; }
                case 23:
                    o3 = ((api.F.PermissionsProvider$i$a) self).i;
                    o5 = ((api.F.PermissionsProvider$i$a) self).j;
                    o6 = ((api.F.PermissionsProvider$i$a) self).k;
                    o7 = ((api.F.PermissionsProvider$i$a) self).l;
                    o8 = api.F.PermissionsProvider$i$a$g.e;
                    o9 = api.F.PermissionsProvider$i$a$h.e;
                    o4 = arg1;
                    api.F.PermissionsProvider.a(o3, o4, o5, o6, o7, o8, o9);
                    block = 29; continue;
                case 24:
                    o0 = ((api.F.PermissionsProvider$i$a) self).e;
                    o1 = api.F.PermissionsProvider$e.HttpsFiltering;
                    if (o0 != o1) { block = 29; continue; }
                case 25:
                    o0 = ((api.F.PermissionsProvider$i$a) self).i;
                    o0 = ((api.F.PermissionsProvider) o0).getFilterHttpsTrafficDefaultInclusions();
                    o1 = ((api.F.PermissionsProvider$i$a) self).j;
                    o0 = api.f7.q.d1(o0);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 26:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 29; continue; }
                case 27:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i2 = ((api.java.util.Set) o0).contains(o2);
                    if (i2 == 0) { block = 26; continue; }
                case 28:
                    o3 = ((api.F.PermissionsProvider$i$a) self).i;
                    o5 = ((api.F.PermissionsProvider$i$a) self).j;
                    o6 = ((api.F.PermissionsProvider$i$a) self).k;
                    o7 = ((api.F.PermissionsProvider$i$a) self).l;
                    o8 = api.F.PermissionsProvider$i$a$a.e;
                    o9 = api.F.PermissionsProvider$i$a$b.e;
                    o4 = arg1;
                    api.F.PermissionsProvider.a(o3, o4, o5, o6, o7, o8, o9);
                case 29:
                    return;
            }
        }
    }
}
