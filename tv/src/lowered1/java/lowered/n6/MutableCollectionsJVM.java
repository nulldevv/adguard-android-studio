package lowered.n6;

/** MutableCollectionsJVM.kt (n6.w) */
public final class MutableCollectionsJVM {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.Iterators$v) self).$init();
        return;
    }

    /** A(Ljava/util/List;)V */
    public static void A(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    api.java.util.Collections.sort(arg1);
                case 2:
                    return;
            }
        }
    }

    /** B(Ljava/util/List;Ljava/util/Comparator;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "comparator";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    api.java.util.Collections.sort(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
