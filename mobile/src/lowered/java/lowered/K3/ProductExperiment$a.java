package lowered.K3;

/** ProductExperiment.kt (K3.g$a) */
public final class ProductExperiment$a {

    /** a(LK3/g;Ljava/lang/String;)LK3/h; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.K3.ProductExperiment) arg1).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.K3.ProductExperimentVariant.class);
                    o1 = ((api.K3.ProductExperimentVariant) o1).a();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.K3.ProductExperimentVariant.class);
                    return o0;
            }
        }
    }
}
