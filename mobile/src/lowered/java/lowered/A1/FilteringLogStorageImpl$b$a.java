package lowered.A1;

/** FilteringLogStorageImpl.kt (A1.d$b$a) */
public final class FilteringLogStorageImpl$b$a {
    /** Ljava/util/Set; */
    public Object e;

    /** <init>(Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.A1.FilteringLogStorageImpl$b$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lc4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jsonView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A1.FilteringLogStorageImpl$b$a) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.c4.SerializedJsonView) arg1).g(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.SerializedJsonView.class);
        ((api.A1.FilteringLogStorageImpl$b$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
