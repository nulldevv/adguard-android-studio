package lowered.kotlin.jvm.internal;

/** SpreadBuilder.java (kotlin.jvm.internal.K) */
public final class SpreadBuilder {
    /** Ljava/util/ArrayList; */
    public Object a;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        ((api.kotlin.jvm.internal.SpreadBuilder) self).a = o0;
        return;
    }

    /** a(Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 <= 0) { block = 15; continue; }
                case 4:
                    o0 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 + i2;
                    ((api.java.util.ArrayList) o0).ensureCapacity(i1);
                    o0 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
                    api.java.util.Collections.addAll(o0, arg1);
                    block = 15; continue;
                case 5:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    ((api.java.util.ArrayList) o0).addAll(arg1);
                    block = 15; continue;
                case 7:
                    i0 = (arg1 instanceof api.java.lang.Iterable ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
                    ((api.java.util.ArrayList) o1).add(o0);
                    block = 9; continue;
                case 11:
                    i0 = (arg1 instanceof api.java.util.Iterator ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Iterator.class);
                case 13:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
                    o1 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 13; continue;
                case 15:
                    return;
                case 16:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Don\'t know how to spread ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** d([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.SpreadBuilder) self).a;
        arg1 = ((api.java.util.ArrayList) o0).toArray(arg1);
        return arg1;
    }
}
