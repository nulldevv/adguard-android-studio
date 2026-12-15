package lowered.A1;

/** FilteringLogStorageImpl.kt (A1.d$k$a$a) */
public final class FilteringLogStorageImpl$k$a$a {
    /** LA1/d$k$a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.A1.FilteringLogStorageImpl$k$a$a.$allocate();
        ((api.A1.FilteringLogStorageImpl$k$a$a) o0).$init();
        api.A1.FilteringLogStorageImpl$k$a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Lc4/a;)Ld3/a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "itemView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.c4.DeserializedJsonView) arg1).e();
                    o0 = api.A1.FilteringLogStorageImpl$k$a$a$a.a;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.d3.ResourceType.class);
                    o2 = ((api.java.lang.Enum) o2).name();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.d3.ResourceType.class);
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        arg1 = ((api.A1.FilteringLogStorageImpl$k$a$a) self).a(arg1);
        return arg1;
    }
}
