package lowered.y8;

/** DeserializedMemberScope.kt (y8.h$b$g) */
public final class DeserializedMemberScope$b$g {
    /** Ly8/h$b; */
    public Object e;

    /** <init>(Ly8/h$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.y8.DeserializedMemberScope$b$g) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberScope$b$g) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberScope$b$g) self).e;
                    o0 = api.y8.DeserializedMemberScope$b.m(o0);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.J7.SimpleFunctionDescriptor.class);
                    o3 = ((api.J7.Named) o3).getName();
                    o4 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o4 = ((api.java.util.Map) o1).get(o3);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.java.util.Map) o1).put(o3, o4);
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    ((api.java.util.List) o4).add(o2);
                    block = 1; continue;
                case 5:
                    return o1;
            }
        }
    }
}
