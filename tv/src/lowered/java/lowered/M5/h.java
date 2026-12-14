package lowered.M5;

/** M5.h */
public final class h {
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.M5.h) self).i;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.h) self).i;
                    o1 = ((api.M5.h) self).e;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.M5.h) self).e;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.M5.h) self).i = o0;
                case 2:
                    o0 = ((api.M5.h) self).i;
                    o1 = "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    ((api.java.util.ArrayList) o0).add(arg1, arg2);
                    return;
            }
        }
    }

    /** b(I)Ljava/lang/Object; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.h) self).i;
                    o1 = ((api.M5.h) self).e;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.M5.h) self).e;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.M5.h) self).i = o0;
                case 2:
                    o0 = ((api.M5.h) self).i;
                    o1 = "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    oA1 = ((api.java.util.ArrayList) o0).remove(arg1);
                    return oA1;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.h) self).i;
        return o0;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.M5.h) self).i;
        oA1 = ((api.java.util.List) o0).get(arg1);
        return oA1;
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.h) self).i;
                    o1 = ((api.M5.h) self).e;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.M5.h) self).e;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.M5.h) self).i = o0;
                case 2:
                    o0 = ((api.M5.h) self).i;
                    o1 = "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    oA1 = ((api.java.util.ArrayList) o0).set(arg1, arg2);
                    return oA1;
            }
        }
    }
}
