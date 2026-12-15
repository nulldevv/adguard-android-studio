package lowered.io.sentry.util;

/** CollectionUtils.java (io.sentry.util.b) */
public final class CollectionUtils {

    /** a([Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = ((api.java.lang.Object) arg2).$equals(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** b(Ljava/util/List;Lio/sentry/util/b$a;)Ljava/util/List; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = ((api.io.sentry.util.CollectionUtils$a) arg2).test(o1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** c(Ljava/util/List;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    return o0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** d(Ljava/util/Map;)Ljava/util/Map; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    if (o2 == null) { block = 2; continue; }
                case 5:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 2; continue;
                case 6:
                    return o0;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e(Ljava/util/Map;)Ljava/util/Map; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init(arg1);
                    return o0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Iterable;)I */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    iA0 = ((api.java.util.Collection) arg1).size();
                    return iA0;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.Iterator) arg1).next();
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return i0;
            }
        }
    }
}
