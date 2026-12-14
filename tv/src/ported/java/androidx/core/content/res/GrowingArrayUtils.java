package androidx.core.content.res;

/** GrowingArrayUtils.java */
final class GrowingArrayUtils {
    private GrowingArrayUtils() {}

    public static int[] append(int[] array, int value, int value2) {
        int value3 = (value + 1);
        int length = array.length;
        if (value3 <= length) {
            array[value] = value2;
            return array;
        }
        int value4 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
        int[] array2 = new int[value4];
        System.arraycopy((Object) array, 0, (Object) array2, 0, value);
        array2[value] = value2;
        return array2;
    }

    public static long[] append(long[] array, int value, long value2) {
        int value3 = (value + 1);
        int length = array.length;
        if (value3 <= length) {
            array[value] = value2;
            return array;
        }
        int value4 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
        long[] array2 = new long[value4];
        System.arraycopy((Object) array, 0, (Object) array2, 0, value);
        array2[value] = value2;
        return array2;
    }

    public static Object[] append(Object[] array, int value, Object object) {
        int value2 = (value + 1);
        int length = array.length;
        if (value2 <= length) {
            array[value] = object;
            return array;
        }
        Class type = array.getClass();
        Class type2 = type.getComponentType();
        int value3 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
        Object object2 = java.lang.reflect.Array.newInstance(type2, value3);
        Object[] array2 = (Object[]) object2;
        System.arraycopy((Object) array, 0, (Object) array2, 0, value);
        array2[value] = object;
        return array2;
    }

    public static boolean[] append(boolean[] array, int value, boolean flag) {
        int value2 = (value + 1);
        int length = array.length;
        if (value2 <= length) {
            array[value] = flag;
            return array;
        }
        int value3 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
        boolean[] array2 = new boolean[value3];
        System.arraycopy((Object) array, 0, (Object) array2, 0, value);
        array2[value] = flag;
        return array2;
    }

    public static int growSize(int value) {
        if (value > 4) {
            return (value * 2);
        }
        return 8;
    }

    public static int[] insert(int[] array, int value, int value2, int value3) {
        int value4 = (value + 1);
        int length = array.length;
        if (value4 > length) {
            int value5 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
            int[] array2 = new int[value5];
            System.arraycopy((Object) array, 0, (Object) array2, 0, value2);
            array2[value2] = value3;
            int value6 = (value2 + 1);
            int length2 = array.length;
            int value7 = (length2 - value2);
            System.arraycopy((Object) array, value2, (Object) array2, value6, value7);
            return array2;
        }
        int value8 = (value2 + 1);
        int value9 = (value - value2);
        System.arraycopy((Object) array, value2, (Object) array, value8, value9);
        array[value2] = value3;
        return array;
    }

    public static long[] insert(long[] array, int value, int value2, long value3) {
        int value4 = (value + 1);
        int length = array.length;
        if (value4 > length) {
            int value5 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
            long[] array2 = new long[value5];
            System.arraycopy((Object) array, 0, (Object) array2, 0, value2);
            array2[value2] = value3;
            int value6 = (value2 + 1);
            int length2 = array.length;
            int value7 = (length2 - value2);
            System.arraycopy((Object) array, value2, (Object) array2, value6, value7);
            return array2;
        }
        int value8 = (value2 + 1);
        int value9 = (value - value2);
        System.arraycopy((Object) array, value2, (Object) array, value8, value9);
        array[value2] = value3;
        return array;
    }

    public static Object[] insert(Object[] array, int value, int value2, Object object) {
        int value3 = (value + 1);
        int length = array.length;
        if (value3 > length) {
            Class type = array.getClass();
            Class type2 = type.getComponentType();
            int value4 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
            Object object2 = java.lang.reflect.Array.newInstance(type2, value4);
            Object[] array2 = (Object[]) object2;
            System.arraycopy((Object) array, 0, (Object) array2, 0, value2);
            array2[value2] = object;
            int value5 = (value2 + 1);
            int length2 = array.length;
            int value6 = (length2 - value2);
            System.arraycopy((Object) array, value2, (Object) array2, value5, value6);
            return array2;
        }
        int value7 = (value2 + 1);
        int value8 = (value - value2);
        System.arraycopy((Object) array, value2, (Object) array, value7, value8);
        array[value2] = object;
        return array;
    }

    public static boolean[] insert(boolean[] array, int value, int value2, boolean flag) {
        int value3 = (value + 1);
        int length = array.length;
        if (value3 > length) {
            int value4 = androidx.core.content.res.GrowingArrayUtils.growSize(value);
            boolean[] array2 = new boolean[value4];
            System.arraycopy((Object) array, 0, (Object) array2, 0, value2);
            array2[value2] = flag;
            int value5 = (value2 + 1);
            int length2 = array.length;
            int value6 = (length2 - value2);
            System.arraycopy((Object) array, value2, (Object) array2, value5, value6);
            return array2;
        }
        int value7 = (value2 + 1);
        int value8 = (value - value2);
        System.arraycopy((Object) array, value2, (Object) array, value7, value8);
        array[value2] = flag;
        return array;
    }
}
