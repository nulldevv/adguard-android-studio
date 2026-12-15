package lowered.com.google.crypto.tink.shaded.protobuf;

/** BooleanArrayList.java (com.google.crypto.tink.shaded.protobuf.f) */
public final class BooleanArrayList {
    /** Lcom/google/crypto/tink/shaded/protobuf/f; */
    public static Object k;
    /** [Z */
    public boolean[] i;
    public int j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.$allocate();
        i1 = 0;
        o1 = null;
        o2 = new boolean[i1];
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) o0).$init(o2, i1);
        api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.k = o0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) o0).u();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 10;
        o0 = new boolean[i0];
        i1 = 0;
        o1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).$init(o0, i1);
        return;
    }

    /** <init>([ZI)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j = arg2;
        return;
    }

    /** B(I)Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public static Object B(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).l(arg1);
        return oA1;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).b(arg1, arg2);
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).c(arg1);
        return iA1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    api.com.google.crypto.tink.shaded.protobuf.Internal.a(arg1);
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$addAll(arg1);
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg1).j;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    i3 = 0x7fffffff;
                    i3 = i3 - i2;
                    if (i3 < i0) { block = 8; continue; }
                case 5:
                    i2 = i2 + i0;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 <= i3) { block = 7; continue; }
                case 6:
                    o0 = api.java.util.Arrays.copyOf$7(o0, i2);
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i = o0;
                case 7:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg1).i;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg1).j;
                    api.java.lang.System.arraycopy(o0, i1, o3, i4, iA1);
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j = i2;
                    iA1 = ((api.java.util.AbstractList) self).modCount;
                    i0 = 1;
                    iA1 = iA1 + i0;
                    ((api.java.util.AbstractList) self).modCount = iA1;
                    return i0;
                case 8:
                    arg1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(ILjava/lang/Boolean;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).d(arg1, iA2);
        return;
    }

    /** c(Ljava/lang/Boolean;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).e(iA1);
        iA1 = 1;
        return iA1;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).indexOf(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** d(IZ)V */
    public static void d(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    if (arg1 > i0) { block = 6; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 4; continue; }
                case 3:
                    i2 = arg1 + 1;
                    i0 = i0 - arg1;
                    api.java.lang.System.arraycopy(o1, arg1, o1, i2, i0);
                    block = 5; continue;
                case 4:
                    i0 = i0 * 3;
                    i0 = i0 / 2;
                    i0 = i0 + 1;
                    o0 = new boolean[i0];
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o1, i2, o0, i2, arg1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i2 = arg1 + 1;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    i3 = i3 - arg1;
                    api.java.lang.System.arraycopy(o1, arg1, o0, i2, i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i = o0;
                case 5:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    ((byte[]) o0)[arg1] = (byte) arg2;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    arg1 = arg1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j = arg1;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    return;
                case 6:
                    oA2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).k(arg1);
                    ((api.java.lang.IndexOutOfBoundsException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** e(Z)V */
    public static void e(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i2 = i0 * 3;
                    i2 = i2 / 2;
                    i2 = i2 + 1;
                    o2 = new boolean[i2];
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o1, i3, o2, i3, i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i = o2;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    i2 = i1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j = i2;
                    ((byte[]) o0)[i1] = (byte) arg1;
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$$equals(arg1);
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg1).j;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg1).i;
                    i1 = i3;
                case 7:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    if (i1 >= i2) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i2 = ((byte[]) o2)[i1];
                    i4 = ((byte[]) arg1)[i1];
                    if (i2 == i4) { block = 10; continue; }
                case 9:
                    return i3;
                case 10:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 11:
                    return i0;
            }
        }
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).k(arg1);
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).h(arg1);
        return oA1;
    }

    /** h(I)Ljava/lang/Boolean; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j(arg1);
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        return oA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i0 = i0 * 31;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i2 = ((byte[]) o2)[i1];
                    i2 = api.com.google.crypto.tink.shaded.protobuf.Internal.c(i2);
                    i0 = i0 + i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).size();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i3 = ((byte[]) o3)[i2];
                    if (i3 != iA1) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** j(I)Z */
    public static int j(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).g(arg1);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** k(I)Ljava/lang/String; */
    public static Object k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Index:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = ", Size:";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA1;
    }

    /** l(I)Lcom/google/crypto/tink/shaded/protobuf/A$a; */
    public static Object l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.$allocate();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    oA1 = api.java.util.Arrays.copyOf$7(o1, arg1);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) o0).$init(oA1, i1);
                    return o0;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** n(I)Ljava/lang/Boolean; */
    public static Object n(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).g(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i1 = ((byte[]) o0)[arg1];
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    i3 = i2 + -1;
                    if (arg1 >= i3) { block = 2; continue; }
                case 1:
                    i3 = arg1 + 1;
                    i2 = i2 - arg1;
                    i2 = i2 + -1;
                    api.java.lang.System.arraycopy(o0, i3, o0, arg1, i2);
                case 2:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    arg1 = arg1 + -1;
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j = arg1;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    oA1 = api.java.lang.Boolean.valueOf(i1);
                    return oA1;
            }
        }
    }

    /** p(ILjava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object p(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).q(arg1, iA2);
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        return oA1;
    }

    /** q(IZ)Z */
    public static int q(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).g(arg1);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
        i1 = ((byte[]) o0)[arg1];
        ((byte[]) o0)[arg1] = (byte) arg2;
        return i1;
    }

    /** remove(I)Ljava/lang/Object; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).n(arg1);
        return oA1;
    }

    /** removeRange(II)V */
    public static void removeRange(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    if (arg2 < arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    i1 = i1 - arg2;
                    api.java.lang.System.arraycopy(o0, arg2, o0, arg1, i1);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
                    arg2 = arg2 - arg1;
                    i0 = i0 - arg2;
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j = i0;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = "toIndex < fromIndex";
                    ((api.java.lang.IndexOutOfBoundsException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).p(arg1, arg2);
        return oA1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) self).j;
        return i0;
    }
}
