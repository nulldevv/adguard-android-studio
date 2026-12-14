package h7;

/** _UArrays.kt */
public class c extends h7.b {
    public c() {
        super();
    }

    public static boolean a(short[] array, short[] array2) {
        if (array != null) {
            if (array2 != null) {
                return java.util.Arrays.equals(array, array2);
            }
            return java.util.Arrays.equals(array, (short[]) null);
        }
        if (array2 != null) {
            return java.util.Arrays.equals((short[]) null, array2);
        }
        return java.util.Arrays.equals((short[]) null, (short[]) null);
    }

    public static boolean b(int[] array, int[] array2) {
        if (array != null) {
            if (array2 != null) {
                return java.util.Arrays.equals(array, array2);
            }
            return java.util.Arrays.equals(array, (int[]) null);
        }
        if (array2 != null) {
            return java.util.Arrays.equals((int[]) null, array2);
        }
        return java.util.Arrays.equals((int[]) null, (int[]) null);
    }

    public static boolean c(byte[] array, byte[] array2) {
        if (array != null) {
            if (array2 != null) {
                return java.util.Arrays.equals(array, array2);
            }
            return java.util.Arrays.equals(array, (byte[]) null);
        }
        if (array2 != null) {
            return java.util.Arrays.equals((byte[]) null, array2);
        }
        return java.util.Arrays.equals((byte[]) null, (byte[]) null);
    }

    public static boolean d(long[] array, long[] array2) {
        if (array != null) {
            if (array2 != null) {
                return java.util.Arrays.equals(array, array2);
            }
            return java.util.Arrays.equals(array, (long[]) null);
        }
        if (array2 != null) {
            return java.util.Arrays.equals((long[]) null, array2);
        }
        return java.util.Arrays.equals((long[]) null, (long[]) null);
    }
}
