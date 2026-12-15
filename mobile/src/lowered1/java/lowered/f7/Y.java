package lowered.f7;

/** _Sets.kt (f7.Y) */
public final class Y {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.f7.Sets$X) self).$init();
        return;
    }

    /** j(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = api.f7.MutableCollections.E(arg2);
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.d1(arg1);
                    return arg1;
                case 2:
                    i0 = (arg2 instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = ((api.java.util.Collection) arg2).contains(o1);
                    if (i2 != 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 4; continue;
                case 7:
                    return o0;
                case 8:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init(arg1);
                    ((api.java.util.AbstractCollection) o0).removeAll(arg2);
                    return o0;
            }
        }
    }

    /** k(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    i1 = ((api.java.util.Set) arg1).size();
                    i1 = api.f7.L.d(i1);
                    ((api.java.util.LinkedHashSet) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    i4 = 1;
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o3, arg2);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    i2 = i4;
                    i4 = i1;
                case 5:
                    if (i4 == 0) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** l(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.f7.Iterables$t.y(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.java.util.Set) arg1).size();
                    i1 = i1 + i0;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.util.Set) arg1).size();
                    i1 = i0 * 2;
                case 3:
                    i0 = api.f7.L.d(i1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init(i0);
                    ((api.java.util.AbstractCollection) o1).addAll(arg1);
                    api.f7.q.C(o1, arg2);
                    return o1;
            }
        }
    }

    /** m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.util.LinkedHashSet.$allocate();
        i1 = ((api.java.util.Set) arg1).size();
        i1 = i1 + 1;
        i1 = api.f7.L.d(i1);
        ((api.java.util.LinkedHashSet) o0).$init(i1);
        ((api.java.util.AbstractCollection) o0).addAll(arg1);
        ((api.java.util.AbstractCollection) o0).add(arg2);
        return o0;
    }

    /** n(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.java.util.LinkedHashSet.$allocate();
        i1 = ((api.java.util.Set) arg1).size();
        i2 = java.lang.reflect.Array.getLength(arg2);
        i1 = i1 + i2;
        i1 = api.f7.L.d(i1);
        ((api.java.util.LinkedHashSet) o0).$init(i1);
        ((api.java.util.AbstractCollection) o0).addAll(arg1);
        api.f7.q.D(o0, arg2);
        return o0;
    }
}
