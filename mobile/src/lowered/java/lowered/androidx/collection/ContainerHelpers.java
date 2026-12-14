package lowered.androidx.collection;

/** androidx.collection.ContainerHelpers */
public final class ContainerHelpers {
    /** [I */
    public static int[] EMPTY_INTS;
    /** [J */
    public static long[] EMPTY_LONGS;
    /** [Ljava/lang/Object; */
    public static Object[] EMPTY_OBJECTS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = new int[i0];
        api.androidx.collection.ContainerHelpers.EMPTY_INTS = o1;
        o1 = new long[i0];
        api.androidx.collection.ContainerHelpers.EMPTY_LONGS = o1;
        o0 = new api.java.lang.Object[i0];
        api.androidx.collection.ContainerHelpers.EMPTY_OBJECTS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** binarySearch([III)I */
    public static int binarySearch(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 + -1;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 > arg2) { block = 7; continue; }
                case 2:
                    i1 = i0 + arg2;
                    i1 = i1 >>> 1;
                    i2 = ((int[]) arg1)[i1];
                    if (i2 >= arg3) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    i0 = i1;
                    block = 1; continue;
                case 4:
                    if (i2 <= arg3) { block = 6; continue; }
                case 5:
                    i1 = i1 + -1;
                    arg2 = i1;
                    block = 1; continue;
                case 6:
                    return i1;
                case 7:
                    iA0 = ~i0;
                    return iA0;
            }
        }
    }

    /** binarySearch([JIJ)I */
    public static int binarySearch$2(Object arg1, int arg2, long arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 + -1;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 > arg2) { block = 7; continue; }
                case 2:
                    i1 = i0 + arg2;
                    i1 = i1 >>> 1;
                    l2 = ((long[]) arg1)[i1];
                    i2 = Long.compare(l2, arg3);
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    i0 = i1;
                    block = 1; continue;
                case 4:
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    i1 = i1 + -1;
                    arg2 = i1;
                    block = 1; continue;
                case 6:
                    return i1;
                case 7:
                    iA0 = ~i0;
                    return iA0;
            }
        }
    }

    /** equal(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int equal(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == arg2) { block = 5; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** idealByteArraySize(I)I */
    public static int idealByteArraySize(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                case 1:
                    i1 = 32;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    i1 = 1;
                    i1 = i1 << i0;
                    i1 = i1 + -12;
                    if (arg1 > i1) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return arg1;
            }
        }
    }

    /** idealIntArraySize(I)I */
    public static int idealIntArraySize(int arg1) throws Throwable {
        arg1 = arg1 * 4;
        arg1 = api.androidx.collection.ContainerHelpers.idealByteArraySize(arg1);
        arg1 = arg1 / 4;
        return arg1;
    }

    /** idealLongArraySize(I)I */
    public static int idealLongArraySize(int arg1) throws Throwable {
        arg1 = arg1 * 8;
        arg1 = api.androidx.collection.ContainerHelpers.idealByteArraySize(arg1);
        arg1 = arg1 / 8;
        return arg1;
    }
}
