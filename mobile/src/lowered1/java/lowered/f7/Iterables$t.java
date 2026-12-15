package lowered.f7;

/** Iterables.kt (f7.t) */
public final class Iterables$t {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.f7.Collections$s) self).$init();
        return;
    }

    /** x(Ljava/lang/Iterable;I)I */
    public static int x(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    arg2 = ((api.java.util.Collection) arg1).size();
                case 2:
                    return arg2;
            }
        }
    }

    /** y(Ljava/lang/Iterable;)Ljava/lang/Integer; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    iA0 = ((api.java.util.Collection) arg1).size();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** z(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object z(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Iterable.class);
                    api.f7.q.C(o0, o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
