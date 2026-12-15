package lowered.G7;

/** DeserializedMemberScope.kt (G7.h$b$i) */
public final class DeserializedMemberScope$b$i {
    /** LG7/h$b; */
    public Object e;

    /** <init>(LG7/h$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G7.DeserializedMemberScope$b$i) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope$b$i) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.DeserializedMemberScope$b$i) self).e;
                    o0 = api.G7.DeserializedMemberScope$b.o(o0);
                    i1 = 10;
                    i1 = api.n6.q.x(o0, i1);
                    i1 = api.n6.L.d(i1);
                    i2 = 16;
                    i1 = api.H6.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.R6.TypeAliasDescriptor.class);
                    o3 = ((api.R6.Named) o3).getName();
                    o4 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    return o2;
            }
        }
    }
}
