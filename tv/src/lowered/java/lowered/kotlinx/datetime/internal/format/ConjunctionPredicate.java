package lowered.kotlinx.datetime.internal.format;

/** Predicate.kt (kotlinx.datetime.internal.format.ConjunctionPredicate) */
public final class ConjunctionPredicate {
    /** Ljava/util/List; */
    public Object predicates;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object predicates) throws Throwable {
        Object o0 = null;
        o0 = "predicates";
        api.kotlin.jvm.internal.Intrinsics.f(predicates, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.ConjunctionPredicate) self).predicates = predicates;
        return;
    }

    /** test(Ljava/lang/Object;)Z */
    public static int test(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.ConjunctionPredicate) self).predicates;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.Predicate.class);
                    i1 = ((api.kotlinx.datetime.internal.format.Predicate) o1).test(value);
                    if (i1 != 0) { block = 4; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    return i2;
            }
        }
    }
}
