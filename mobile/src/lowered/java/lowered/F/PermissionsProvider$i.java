package lowered.F;

/** PermissionsProvider.kt (F.b$i) */
public final class PermissionsProvider$i {
    /** LF/b; */
    public Object e;
    /** LF/b$e; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;

    /** <init>(LF/b;LF/b$e;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.F.PermissionsProvider$i) self).e = arg1;
        ((api.F.PermissionsProvider$i) self).i = arg2;
        ((api.F.PermissionsProvider$i) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.F.PermissionsProvider$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.PermissionsProvider$i) self).e;
                    o0 = api.F.PermissionsProvider.c(o0);
                    i1 = 0;
                    o1 = null;
                    o6 = ((api.h.AppsProvider) o0).w(i1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.util.Map) o6).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o2, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o7 = api.java.lang.Integer.valueOf(i3);
                    o5 = api.e7.Tuples$t.a(o5, o7);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o0, o4);
                    block = 1; continue;
                case 6:
                    o7 = api.f7.L.s(o0);
                    o0 = ((api.F.PermissionsProvider$i) self).e;
                    o1 = api.F.PermissionsProvider$i$a.$allocate();
                    o3 = ((api.F.PermissionsProvider$i) self).i;
                    o5 = ((api.F.PermissionsProvider$i) self).j;
                    o2 = o1;
                    o4 = o0;
                    ((api.F.PermissionsProvider$i$a) o2).$init(o3, o4, o5, o6, o7);
                    ((api.F.PermissionsProvider) o0).y(o1);
                    return;
            }
        }
    }
}
