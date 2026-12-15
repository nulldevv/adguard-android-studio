package lowered.W7;

/** LazyJavaClassMemberScope.kt (W7.g$g) */
public final class LazyJavaClassMemberScope$g {
    /** LW7/g; */
    public Object e;

    /** <init>(LW7/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W7.LazyJavaClassMemberScope$g) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassMemberScope$g) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.LazyJavaClassMemberScope$g) self).e;
                    o0 = api.W7.LazyJavaClassMemberScope.Q(o0);
                    o0 = ((api.Z7.g) o0).b();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.Z7.n.class);
                    i3 = ((api.Z7.n) o3).G();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    i0 = 10;
                    i0 = api.f7.q.x(o1, i0);
                    i0 = api.f7.L.d(i0);
                    i2 = 16;
                    i0 = api.z7.l.c(i0, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.Z7.n.class);
                    o3 = ((api.Z7.t) o3).getName();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 5; continue;
                case 7:
                    return o2;
            }
        }
    }
}
