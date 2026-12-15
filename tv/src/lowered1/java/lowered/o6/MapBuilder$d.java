package lowered.o6;

/** MapBuilder.kt (o6.d$d) */
public final class MapBuilder$d {
    /** Lo6/d; */
    public Object map;
    public int index;
    public int lastIndex;
    public int expectedModCount;

    /** <init>(Lo6/d;)V */
    public static void initialize(Object self, Object map) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "map";
        api.kotlin.jvm.internal.Intrinsics.f(map, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o6.MapBuilder$d) self).map = map;
        i0 = -1;
        ((api.o6.MapBuilder$d) self).lastIndex = i0;
        iA1 = api.o6.d.e(map);
        ((api.o6.MapBuilder$d) self).expectedModCount = iA1;
        ((api.o6.MapBuilder$d) self).e();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.MapBuilder$d) self).map;
                    i0 = api.o6.d.e(o0);
                    i1 = ((api.o6.MapBuilder$d) self).expectedModCount;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** b()I */
    public static int getIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o6.MapBuilder$d) self).index;
        return i0;
    }

    /** c()I */
    public static int getLastIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o6.MapBuilder$d) self).lastIndex;
        return i0;
    }

    /** d()Lo6/d; */
    public static Object getMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.MapBuilder$d) self).map;
        return o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.MapBuilder$d) self).index;
                    o1 = ((api.o6.MapBuilder$d) self).map;
                    i1 = api.o6.d.d(o1);
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.o6.MapBuilder$d) self).map;
                    o0 = api.o6.d.g(o0);
                    i1 = ((api.o6.MapBuilder$d) self).index;
                    i0 = ((int[]) o0)[i1];
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    i1 = i1 + 1;
                    ((api.o6.MapBuilder$d) self).index = i1;
                    block = 0; continue;
                case 3:
                    return;
            }
        }
    }

    /** g(I)V */
    public static void setIndex(Object self, int arg1) throws Throwable {
        ((api.o6.MapBuilder$d) self).index = arg1;
        return;
    }

    /** h(I)V */
    public static void setLastIndex(Object self, int arg1) throws Throwable {
        ((api.o6.MapBuilder$d) self).lastIndex = arg1;
        return;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.MapBuilder$d) self).index;
                    o1 = ((api.o6.MapBuilder$d) self).map;
                    i1 = api.o6.d.d(o1);
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.MapBuilder$d) self).a();
                    i0 = ((api.o6.MapBuilder$d) self).lastIndex;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.o6.MapBuilder$d) self).map;
                    ((api.o6.d) o0).m();
                    o0 = ((api.o6.MapBuilder$d) self).map;
                    i2 = ((api.o6.MapBuilder$d) self).lastIndex;
                    api.o6.d.i(o0, i2);
                    ((api.o6.MapBuilder$d) self).lastIndex = i1;
                    o0 = ((api.o6.MapBuilder$d) self).map;
                    i0 = api.o6.d.e(o0);
                    ((api.o6.MapBuilder$d) self).expectedModCount = i0;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Call next() before removing element from the iterator.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
