package n6;

/** _ArraysJvm.kt */
public class l extends n6.k {
    public l() {
        super();
    }

    public static java.util.List e(int[] array) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        n6.l$a item = new n6.l$a(array);
        return item;
    }

    public static java.util.List f(Object[] array) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        java.util.List list = n6.n.a(array);
        kotlin.jvm.internal.p.e((Object) list, "asList(...)");
        return list;
    }

    public static byte[] g(byte[] array, byte[] destination, int value, int value2, int value3) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) destination, "destination");
        int value4 = (value3 - value2);
        System.arraycopy((Object) array, value2, (Object) destination, value, value4);
        return destination;
    }

    public static Object[] h(Object[] array, Object[] destination, int value, int value2, int value3) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) destination, "destination");
        int value4 = (value3 - value2);
        System.arraycopy((Object) array, value2, (Object) destination, value, value4);
        return destination;
    }

    public static byte[] i(byte[] array, byte[] array2, int value, int value2, int value3, int value4, Object object) {
        int value5 = (value4 & 2);
        if (value5 == 0) {
            int value6 = (value4 & 4);
            if (value6 == 0) {
                int value7 = (value4 & 8);
                if (value7 == 0) {
                    return n6.i.g(array, array2, value, value2, value3);
                }
                int length = array.length;
                return n6.i.g(array, array2, value, value2, length);
            }
            int value8 = (value4 & 8);
            if (value8 == 0) {
                return n6.i.g(array, array2, value, 0, value3);
            }
            int length2 = array.length;
            return n6.i.g(array, array2, value, 0, length2);
        }
        int value9 = (value4 & 4);
        if (value9 == 0) {
            int value10 = (value4 & 8);
            if (value10 == 0) {
                return n6.i.g(array, array2, 0, value2, value3);
            }
            int length3 = array.length;
            return n6.i.g(array, array2, 0, value2, length3);
        }
        int value11 = (value4 & 8);
        if (value11 == 0) {
            return n6.i.g(array, array2, 0, 0, value3);
        }
        int length4 = array.length;
        return n6.i.g(array, array2, 0, 0, length4);
    }

    public static Object[] j(Object[] array, Object[] array2, int value, int value2, int value3, int value4, Object object) {
        int value5 = (value4 & 2);
        if (value5 == 0) {
            int value6 = (value4 & 4);
            if (value6 == 0) {
                int value7 = (value4 & 8);
                if (value7 == 0) {
                    return n6.i.h(array, array2, value, value2, value3);
                }
                int length = array.length;
                return n6.i.h(array, array2, value, value2, length);
            }
            int value8 = (value4 & 8);
            if (value8 == 0) {
                return n6.i.h(array, array2, value, 0, value3);
            }
            int length2 = array.length;
            return n6.i.h(array, array2, value, 0, length2);
        }
        int value9 = (value4 & 4);
        if (value9 == 0) {
            int value10 = (value4 & 8);
            if (value10 == 0) {
                return n6.i.h(array, array2, 0, value2, value3);
            }
            int length3 = array.length;
            return n6.i.h(array, array2, 0, value2, length3);
        }
        int value11 = (value4 & 8);
        if (value11 == 0) {
            return n6.i.h(array, array2, 0, 0, value3);
        }
        int length4 = array.length;
        return n6.i.h(array, array2, 0, 0, length4);
    }

    public static byte[] k(byte[] array, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        int length = array.length;
        n6.j.c(value2, length);
        byte[] array2 = java.util.Arrays.copyOfRange(array, value, value2);
        kotlin.jvm.internal.p.e((Object) array2, "copyOfRange(...)");
        return array2;
    }

    public static Object[] l(Object[] array, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        int length = array.length;
        n6.j.c(value2, length);
        Object[] array2 = java.util.Arrays.copyOfRange(array, value, value2);
        kotlin.jvm.internal.p.e((Object) array2, "copyOfRange(...)");
        return array2;
    }

    public static void m(int[] array, int value, int value2, int value3) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        java.util.Arrays.fill(array, value2, value3, value);
    }

    public static final void n(Object[] array, Object object, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        java.util.Arrays.fill(array, value, value2, object);
    }

    public static void o(Object[] array, Object object, int value, int value2, int value3, Object object2) {
        int value4 = (value3 & 2);
        if (value4 == 0) {
            int value5 = (value3 & 4);
            if (value5 == 0) {
                n6.l.n(array, object, value, value2);
                return;
            }
            int length = array.length;
            n6.l.n(array, object, value, length);
            return;
        }
        int value6 = (value3 & 4);
        if (value6 == 0) {
            n6.l.n(array, object, 0, value2);
            return;
        }
        int length2 = array.length;
        n6.l.n(array, object, 0, length2);
    }

    public static byte[] p(byte[] array, byte[] elements) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = array.length;
        int length2 = elements.length;
        int value = (length + length2);
        byte[] array2 = java.util.Arrays.copyOf(array, value);
        System.arraycopy((Object) elements, 0, (Object) array2, length, length2);
        kotlin.jvm.internal.p.c((Object) array2);
        return array2;
    }

    public static float[] q(float[] array, float[] elements) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = array.length;
        int length2 = elements.length;
        int value = (length + length2);
        float[] array2 = java.util.Arrays.copyOf(array, value);
        System.arraycopy((Object) elements, 0, (Object) array2, length, length2);
        kotlin.jvm.internal.p.c((Object) array2);
        return array2;
    }

    public static int[] r(int[] array, int[] elements) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = array.length;
        int length2 = elements.length;
        int value = (length + length2);
        int[] array2 = java.util.Arrays.copyOf(array, value);
        System.arraycopy((Object) elements, 0, (Object) array2, length, length2);
        kotlin.jvm.internal.p.c((Object) array2);
        return array2;
    }

    public static long[] s(long[] array, long[] elements) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = array.length;
        int length2 = elements.length;
        int value = (length + length2);
        long[] array2 = java.util.Arrays.copyOf(array, value);
        System.arraycopy((Object) elements, 0, (Object) array2, length, length2);
        kotlin.jvm.internal.p.c((Object) array2);
        return array2;
    }

    public static Object[] t(Object[] array, Object[] elements) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = array.length;
        int length2 = elements.length;
        int value = (length + length2);
        Object[] array2 = java.util.Arrays.copyOf(array, value);
        System.arraycopy((Object) elements, 0, (Object) array2, length, length2);
        kotlin.jvm.internal.p.c((Object) array2);
        return array2;
    }

    public static boolean[] u(boolean[] array, boolean[] elements) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = array.length;
        int length2 = elements.length;
        int value = (length + length2);
        boolean[] array2 = java.util.Arrays.copyOf(array, value);
        System.arraycopy((Object) elements, 0, (Object) array2, length, length2);
        kotlin.jvm.internal.p.c((Object) array2);
        return array2;
    }

    public static final void v(Object[] array) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        int length = array.length;
        if (length <= 1) {
            return;
        }
        java.util.Arrays.sort(array);
    }

    public static final void w(Object[] array, java.util.Comparator comparator) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        kotlin.jvm.internal.p.f((Object) comparator, "comparator");
        int length = array.length;
        if (length <= 1) {
            return;
        }
        java.util.Arrays.sort(array, comparator);
    }
}
