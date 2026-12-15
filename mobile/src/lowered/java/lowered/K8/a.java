package lowered.K8;

/** collections.kt (K8.a) */
public final class a {

    /** a(Ljava/util/Collection;Ljava/lang/Object;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.Collection) arg1).add(arg2);
                case 2:
                    return;
            }
        }
    }

    /** b(I)I */
    public static int b(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = arg1 / 3;
                    arg1 = arg1 + i0;
                    i0 = arg1 + 1;
                case 3:
                    return i0;
            }
        }
    }

    /** c(Ljava/util/ArrayList;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    ((api.java.util.ArrayList) arg1).trimToSize();
                    block = 5; continue;
                case 3:
                    arg1 = api.f7.q.l0(arg1);
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/Iterable;)Ljava/util/Map; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i2 = i1 + 1;
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o0).put(o3, o1);
                    i1 = i2;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** e(I)Ljava/util/HashMap; */
    public static Object e(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashMap.$allocate();
        arg1 = api.K8.a.b(arg1);
        ((api.java.util.HashMap) o0).$init(arg1);
        return o0;
    }

    /** f(I)Ljava/util/HashSet; */
    public static Object f(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashSet.$allocate();
        arg1 = api.K8.a.b(arg1);
        ((api.java.util.HashSet) o0).$init(arg1);
        return o0;
    }

    /** g(I)Ljava/util/LinkedHashSet; */
    public static Object g(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.LinkedHashSet.$allocate();
        arg1 = api.K8.a.b(arg1);
        ((api.java.util.LinkedHashSet) o0).$init(arg1);
        return o0;
    }
}
