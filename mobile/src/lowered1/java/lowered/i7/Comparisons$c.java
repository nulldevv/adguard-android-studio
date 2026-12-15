package lowered.i7;

/** Comparisons.kt (i7.c) */
public final class Comparisons$c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a([Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.i7.Comparisons$c.c(arg1, arg2, arg3);
        return iA0;
    }

    /** b([Lkotlin/jvm/functions/Function1;)Ljava/util/Comparator; */
    public static Object b(Object selectors) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "selectors";
                    api.kotlin.jvm.internal.Intrinsics.g(selectors, o0);
                    i0 = java.lang.reflect.Array.getLength(selectors);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.i7.b.$allocate();
                    ((api.i7.b) o0).$init(selectors);
                    return o0;
                case 2:
                    selectors = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) selectors).$init(o0);
                    throw (Throwable) selectors;
            }
        }
    }

    /** c([Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$selectors";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA0 = api.i7.Comparisons$c.e(arg2, arg3, arg1);
        return iA0;
    }

    /** d(Ljava/lang/Comparable;Ljava/lang/Comparable;)I */
    public static int d(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA0 = -1;
                    return iA0;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    return iA0;
                case 6:
                    iA0 = ((api.java.lang.Comparable) arg1).compareTo(arg2);
                    return iA0;
            }
        }
    }

    /** e(Ljava/lang/Object;Ljava/lang/Object;[Lkotlin/jvm/functions/Function1;)I */
    public static int e(Object arg1, Object arg2, Object selectors) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(selectors);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) selectors)[i2];
                    o4 = ((api.kotlin.jvm.functions.Function1) o3).invoke(arg1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Comparable.class);
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(arg2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Comparable.class);
                    i3 = api.i7.a.d(o4, o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** f()Ljava/util/Comparator; */
    public static Object f() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i7.Comparisons$g.e;
        o1 = "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder> }";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }
}
