package lowered.M5;

/** MutableOnWriteList.kt (M5.h) */
public final class MutableOnWriteList {
    /** Ljava/util/List; */
    public Object immutableList;
    /** Ljava/util/List; */
    public Object mutableList;

    /** a()I */
    public static int getSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.M5.MutableOnWriteList) self).mutableList;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int index, Object element) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.MutableOnWriteList) self).mutableList;
                    o1 = ((api.M5.MutableOnWriteList) self).immutableList;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.M5.MutableOnWriteList) self).immutableList;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.M5.MutableOnWriteList) self).mutableList = o0;
                case 2:
                    o0 = ((api.M5.MutableOnWriteList) self).mutableList;
                    o1 = "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    ((api.java.util.ArrayList) o0).add(index, element);
                    return;
            }
        }
    }

    /** b(I)Ljava/lang/Object; */
    public static Object b(Object self, int index) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.MutableOnWriteList) self).mutableList;
                    o1 = ((api.M5.MutableOnWriteList) self).immutableList;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.M5.MutableOnWriteList) self).immutableList;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.M5.MutableOnWriteList) self).mutableList = o0;
                case 2:
                    o0 = ((api.M5.MutableOnWriteList) self).mutableList;
                    o1 = "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    oA1 = ((api.java.util.ArrayList) o0).remove(index);
                    return oA1;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object getMutableList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.MutableOnWriteList) self).mutableList;
        return o0;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.M5.MutableOnWriteList) self).mutableList;
        oA1 = ((api.java.util.List) o0).get(index);
        return oA1;
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int index, Object element) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.MutableOnWriteList) self).mutableList;
                    o1 = ((api.M5.MutableOnWriteList) self).immutableList;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.M5.MutableOnWriteList) self).immutableList;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.M5.MutableOnWriteList) self).mutableList = o0;
                case 2:
                    o0 = ((api.M5.MutableOnWriteList) self).mutableList;
                    o1 = "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    oA1 = ((api.java.util.ArrayList) o0).set(index, element);
                    return oA1;
            }
        }
    }
}
