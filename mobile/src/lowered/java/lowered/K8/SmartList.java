package lowered.K8;

/** SmartList.java (K8.f) */
public final class SmartList {
    public int e;
    /** Ljava/lang/Object; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.util.AbstractList) self).$init();
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 7;
                    i1 = 6;
                    i2 = 5;
                    i3 = 3;
                    i4 = 2;
                    if (arg1 == i4) { block = 6; continue; }
                case 1:
                    if (arg1 == i3) { block = 6; continue; }
                case 2:
                    if (arg1 == i2) { block = 6; continue; }
                case 3:
                    if (arg1 == i1) { block = 6; continue; }
                case 4:
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    o5 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 7; continue;
                case 6:
                    o5 = "@NotNull method %s.%s must not return null";
                case 7:
                    if (arg1 == i4) { block = 13; continue; }
                case 8:
                    if (arg1 == i3) { block = 13; continue; }
                case 9:
                    if (arg1 == i2) { block = 13; continue; }
                case 10:
                    if (arg1 == i1) { block = 13; continue; }
                case 11:
                    if (arg1 == i0) { block = 13; continue; }
                case 12:
                    i6 = i3;
                    block = 14; continue;
                case 13:
                    i6 = i4;
                case 14:
                    o6 = new api.java.lang.Object[i6];
                    o7 = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                    i8 = 0;
                    o8 = null;
                    switch (arg1) {
                        case 2: block = 17; continue;
                        case 3: block = 17; continue;
                        case 4: block = 16; continue;
                        case 5: block = 17; continue;
                        case 6: block = 17; continue;
                        case 7: block = 17; continue;
                    }
                case 15:
                    o9 = "elements";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 16:
                    o9 = "a";
                    ((Object[]) o6)[i8] = o9;
                    block = 18; continue;
                case 17:
                    ((Object[]) o6)[i8] = o7;
                case 18:
                    o8 = "toArray";
                    i9 = 1;
                    if (arg1 == i4) { block = 25; continue; }
                case 19:
                    if (arg1 == i3) { block = 25; continue; }
                case 20:
                    if (arg1 == i2) { block = 24; continue; }
                case 21:
                    if (arg1 == i1) { block = 24; continue; }
                case 22:
                    if (arg1 == i0) { block = 24; continue; }
                case 23:
                    ((Object[]) o6)[i9] = o7;
                    block = 26; continue;
                case 24:
                    ((Object[]) o6)[i9] = o8;
                    block = 26; continue;
                case 25:
                    o7 = "iterator";
                    ((Object[]) o6)[i9] = o7;
                case 26:
                    switch (arg1) {
                        case 2: block = 29; continue;
                        case 3: block = 29; continue;
                        case 4: block = 28; continue;
                        case 5: block = 29; continue;
                        case 6: block = 29; continue;
                        case 7: block = 29; continue;
                    }
                case 27:
                    o7 = "<init>";
                    ((Object[]) o6)[i4] = o7;
                    block = 29; continue;
                case 28:
                    ((Object[]) o6)[i4] = o8;
                case 29:
                    o5 = api.java.lang.String.format(o5, o6);
                    if (arg1 == i4) { block = 35; continue; }
                case 30:
                    if (arg1 == i3) { block = 35; continue; }
                case 31:
                    if (arg1 == i2) { block = 35; continue; }
                case 32:
                    if (arg1 == i1) { block = 35; continue; }
                case 33:
                    if (arg1 == i0) { block = 35; continue; }
                case 34:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o5);
                    block = 36; continue;
                case 35:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o5);
                case 36:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(LK8/f;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.AbstractList) arg1).modCount;
        return iA0;
    }

    /** c(LK8/f;)Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.K8.SmartList) arg1).i;
        return arg1;
    }

    /** d(LK8/f;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.AbstractList) arg1).modCount;
        return iA0;
    }

    /** e(LK8/f;)I */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.AbstractList) arg1).modCount;
        return iA0;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.K8.SmartList) self).e;
                    if (arg1 > i0) { block = 12; continue; }
                case 2:
                    i1 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.K8.SmartList) self).i = arg2;
                    block = 11; continue;
                case 4:
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.K8.SmartList) self).i;
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) oA1};
                    ((api.K8.SmartList) self).i = oA1;
                    block = 11; continue;
                case 7:
                    i2 = i0 + 1;
                    o2 = new api.java.lang.Object[i2];
                    i3 = 0;
                    o3 = null;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    o0 = ((api.K8.SmartList) self).i;
                    ((Object[]) o2)[i3] = o0;
                    block = 10; continue;
                case 9:
                    o0 = ((api.K8.SmartList) self).i;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    api.java.lang.System.arraycopy(o0, i3, o2, i3, arg1);
                    i3 = arg1 + 1;
                    i4 = ((api.K8.SmartList) self).e;
                    i4 = i4 - arg1;
                    api.java.lang.System.arraycopy(o0, arg1, o2, i3, i4);
                case 10:
                    ((Object[]) o2)[arg1] = arg2;
                    ((api.K8.SmartList) self).i = o2;
                case 11:
                    arg1 = ((api.K8.SmartList) self).e;
                    arg1 = arg1 + i1;
                    ((api.K8.SmartList) self).e = arg1;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + i1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    return;
                case 12:
                    arg2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Index: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", Size: ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    arg1 = ((api.K8.SmartList) self).e;
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K8.SmartList) self).e;
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.K8.SmartList) self).i = arg1;
                    block = 9; continue;
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.K8.SmartList) self).i;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    ((api.K8.SmartList) self).i = arg1;
                    block = 9; continue;
                case 4:
                    o2 = ((api.K8.SmartList) self).i;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Object[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 < i3) { block = 8; continue; }
                case 5:
                    i4 = i3 * 3;
                    i4 = i4 / 2;
                    i4 = i4 + i1;
                    i0 = i0 + i1;
                    if (i4 >= i0) { block = 7; continue; }
                case 6:
                    i4 = i0;
                case 7:
                    o0 = new api.java.lang.Object[i4];
                    ((api.K8.SmartList) self).i = o0;
                    i4 = 0;
                    o4 = null;
                    api.java.lang.System.arraycopy(o2, i4, o0, i4, i3);
                    o2 = o0;
                case 8:
                    i0 = ((api.K8.SmartList) self).e;
                    ((Object[]) o2)[i0] = arg1;
                case 9:
                    iA1 = ((api.K8.SmartList) self).e;
                    iA1 = iA1 + i1;
                    ((api.K8.SmartList) self).e = iA1;
                    iA1 = ((api.java.util.AbstractList) self).modCount;
                    iA1 = iA1 + i1;
                    ((api.java.util.AbstractList) self).modCount = iA1;
                    return i1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.K8.SmartList) self).i = o0;
        i0 = 0;
        o0 = null;
        ((api.K8.SmartList) self).e = i0;
        i0 = ((api.java.util.AbstractList) self).modCount;
        i0 = i0 + 1;
        ((api.java.util.AbstractList) self).modCount = i0;
        return;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.K8.SmartList) self).e;
                    if (arg1 >= i0) { block = 5; continue; }
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    oA1 = ((api.K8.SmartList) self).i;
                    return oA1;
                case 4:
                    o0 = ((api.K8.SmartList) self).i;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
                case 5:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Index: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ", Size: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = ((api.K8.SmartList) self).e;
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K8.SmartList) self).e;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.K8.SmartList$b.a();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 2;
                    api.K8.SmartList.a(i1);
                case 3:
                    return o0;
                case 4:
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = api.K8.SmartList$c.$allocate();
                    ((api.K8.SmartList$c) o0).$init(self);
                    return o0;
                case 6:
                    o0 = ((api.java.util.AbstractList) self).$parent$iterator();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i1 = 3;
                    api.K8.SmartList.a(i1);
                case 8:
                    return o0;
            }
        }
    }

    /** remove(I)Ljava/lang/Object; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 11; continue; }
                case 1:
                    i0 = ((api.K8.SmartList) self).e;
                    if (arg1 >= i0) { block = 11; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    oA1 = ((api.K8.SmartList) self).i;
                    ((api.K8.SmartList) self).i = o1;
                    block = 10; continue;
                case 4:
                    o3 = ((api.K8.SmartList) self).i;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Object[].class);
                    o4 = ((Object[]) o3)[arg1];
                    i5 = 2;
                    if (i0 != i5) { block = 6; continue; }
                case 5:
                    arg1 = 1 - arg1;
                    oA1 = ((Object[]) o3)[arg1];
                    ((api.K8.SmartList) self).i = oA1;
                    block = 9; continue;
                case 6:
                    i0 = i0 - arg1;
                    i0 = i0 - i2;
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    i5 = arg1 + 1;
                    api.java.lang.System.arraycopy(o3, i5, o3, arg1, i0);
                case 8:
                    arg1 = ((api.K8.SmartList) self).e;
                    arg1 = arg1 - i2;
                    ((Object[]) o3)[arg1] = o1;
                case 9:
                    oA1 = o4;
                case 10:
                    i0 = ((api.K8.SmartList) self).e;
                    i0 = i0 - i2;
                    ((api.K8.SmartList) self).e = i0;
                    i0 = ((api.java.util.AbstractList) self).modCount;
                    i0 = i0 + i2;
                    ((api.java.util.AbstractList) self).modCount = i0;
                    return oA1;
                case 11:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Index: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ", Size: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = ((api.K8.SmartList) self).e;
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.K8.SmartList) self).e;
                    if (arg1 >= i0) { block = 6; continue; }
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    oA1 = ((api.K8.SmartList) self).i;
                    ((api.K8.SmartList) self).i = arg2;
                    block = 5; continue;
                case 4:
                    o0 = ((api.K8.SmartList) self).i;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    o1 = ((Object[]) o0)[arg1];
                    ((Object[]) o0)[arg1] = arg2;
                    oA1 = o1;
                case 5:
                    return oA1;
                case 6:
                    arg2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Index: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", Size: ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    arg1 = ((api.K8.SmartList) self).e;
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.K8.SmartList) self).e;
        return i0;
    }

    /** sort(Ljava/util/Comparator;)V */
    public static void sort(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K8.SmartList) self).e;
                    i1 = 2;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.K8.SmartList) self).i;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Object[].class);
                    i2 = 0;
                    o2 = null;
                    api.java.util.Arrays.sort(o1, i2, i0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.K8.SmartList.a(i0);
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.K8.SmartList) self).e;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 6; continue; }
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.K8.SmartList) self).i;
                    ((Object[]) arg1)[i3] = o1;
                    block = 12; continue;
                case 5:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    arg1 = api.java.lang.reflect.Array.newInstance(arg1, i2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                    o0 = ((api.K8.SmartList) self).i;
                    ((Object[]) arg1)[i3] = o0;
                    return arg1;
                case 6:
                    if (i0 >= i1) { block = 10; continue; }
                case 7:
                    o0 = ((api.K8.SmartList) self).i;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.java.util.Arrays.copyOf(o0, i1, arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    i0 = 6;
                    api.K8.SmartList.a(i0);
                case 9:
                    return arg1;
                case 10:
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.K8.SmartList) self).i;
                    api.java.lang.System.arraycopy(o2, i3, arg1, i3, i1);
                case 12:
                    i1 = ((api.K8.SmartList) self).e;
                    if (i0 <= i1) { block = 14; continue; }
                case 13:
                    i0 = 0;
                    o0 = null;
                    ((Object[]) arg1)[i1] = o0;
                case 14:
                    return arg1;
            }
        }
    }
}
