package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.g */
public final class g {
    /** [Ljava/lang/Object; */
    public static Object[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        api.kotlin.jvm.internal.g.a = o0;
        return;
    }

    /** a(Ljava/util/Collection;)[Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "collection";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.util.Collection) arg1).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.kotlin.jvm.internal.g.a;
                    block = 16; continue;
                case 2:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                case 5:
                    i2 = i1 + 1;
                    o3 = ((api.java.util.Iterator) arg1).next();
                    ((Object[]) o0)[i1] = o3;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o3 = "copyOf(...)";
                    if (i2 < i1) { block = 14; continue; }
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = o0;
                    block = 16; continue;
                case 8:
                    i1 = i2 * 3;
                    i1 = i1 + 1;
                    i1 = i1 >>> 1;
                    if (i1 > i2) { block = 12; continue; }
                case 9:
                    i1 = 0x7ffffffd;
                    if (i2 >= i1) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) arg1).$init();
                    throw (Throwable) arg1;
                case 12:
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    api.kotlin.jvm.internal.p.e(o0, o3);
                case 13:
                    i1 = i2;
                    block = 5; continue;
                case 14:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 != 0) { block = 13; continue; }
                case 15:
                    arg1 = api.java.util.Arrays.copyOf$2(o0, i2);
                    api.kotlin.jvm.internal.p.e(arg1, o3);
                case 16:
                    return arg1;
            }
        }
    }

    /** b(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "collection";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.java.lang.Object) arg2).$getClass();
                    i0 = ((api.java.util.Collection) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    if (iA0 <= 0) { block = 22; continue; }
                case 2:
                    ((Object[]) arg2)[i2] = o1;
                    block = 22; continue;
                case 3:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 != 0) { block = 6; continue; }
                case 4:
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    if (iA0 <= 0) { block = 22; continue; }
                case 5:
                    ((Object[]) arg2)[i2] = o1;
                    block = 22; continue;
                case 6:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 > i3) { block = 8; continue; }
                case 7:
                    o0 = arg2;
                    block = 9; continue;
                case 8:
                    o3 = ((api.java.lang.Object) arg2).$getClass();
                    o3 = ((api.java.lang.Class) o3).getComponentType();
                    o0 = api.java.lang.reflect.Array.newInstance(o3, i0);
                    o3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>";
                    api.kotlin.jvm.internal.p.d(o0, o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                case 9:
                    i3 = i2 + 1;
                    o4 = ((api.java.util.Iterator) arg1).next();
                    ((Object[]) o0)[i2] = o4;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o4 = "copyOf(...)";
                    if (i3 < i2) { block = 18; continue; }
                case 10:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    arg2 = o0;
                    block = 22; continue;
                case 12:
                    i2 = i3 * 3;
                    i2 = i2 + 1;
                    i2 = i2 >>> 1;
                    if (i2 > i3) { block = 16; continue; }
                case 13:
                    i2 = 0x7ffffffd;
                    if (i3 >= i2) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) arg1).$init();
                    throw (Throwable) arg1;
                case 16:
                    o0 = api.java.util.Arrays.copyOf$2(o0, i2);
                    api.kotlin.jvm.internal.p.e(o0, o4);
                case 17:
                    i2 = i3;
                    block = 9; continue;
                case 18:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 != 0) { block = 17; continue; }
                case 19:
                    if (o0 != arg2) { block = 21; continue; }
                case 20:
                    ((Object[]) arg2)[i3] = o1;
                    block = 22; continue;
                case 21:
                    arg2 = api.java.util.Arrays.copyOf$2(o0, i3);
                    api.kotlin.jvm.internal.p.e(arg2, o4);
                case 22:
                    return arg2;
            }
        }
    }
}
