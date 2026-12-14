package v5;

/** UPCEReader.java */
public final class v extends v5.t {
    public static final int[] j;
    public static final int[][] k;
    public final int[] i;

    static {
        int[] array = new int[6];
        array[0] = 1;
        array[1] = 1;
        array[2] = 1;
        array[3] = 1;
        array[4] = 1;
        array[5] = 1;
        j = array;
        int[] array2 = new int[10];
        array2[0] = 56;
        array2[1] = 52;
        array2[2] = 50;
        array2[3] = 49;
        array2[4] = 44;
        array2[5] = 38;
        array2[6] = 35;
        array2[7] = 42;
        array2[8] = 41;
        array2[9] = 37;
        int[] array3 = new int[10];
        array3[0] = 7;
        array3[1] = 11;
        array3[2] = 13;
        array3[3] = 14;
        array3[4] = 19;
        array3[5] = 25;
        array3[6] = 28;
        array3[7] = 21;
        array3[8] = 22;
        array3[9] = 26;
        int[][] array4 = new int[][] {array2, array3};
        k = array4;
    }

    public v() {
        super();
        int[] array = new int[4];
        this.i = array;
    }

    public static String c(String text) {
        char[] array = new char[6];
        text.getChars(1, 7, array, 0);
        StringBuilder stringBuilder = new StringBuilder(12);
        char value = text.charAt(0);
        stringBuilder.append(value);
        char value2 = array[5];
        switch ((int) value2) {
            case 48:
            case 49:
            case 50:
            {
                stringBuilder.append(array, 0, 2);
                stringBuilder.append(value2);
                stringBuilder.append("0000");
                stringBuilder.append(array, 2, 3);
                int value3 = text.length();
                if (value3 < 8) {
                    return stringBuilder.toString();
                }
                char value4 = text.charAt(7);
                stringBuilder.append(value4);
                return stringBuilder.toString();
            }
            case 51:
            {
                stringBuilder.append(array, 0, 3);
                stringBuilder.append("00000");
                stringBuilder.append(array, 3, 2);
                int value5 = text.length();
                if (value5 < 8) {
                    return stringBuilder.toString();
                }
                char value6 = text.charAt(7);
                stringBuilder.append(value6);
                return stringBuilder.toString();
            }
            case 52:
            {
                stringBuilder.append(array, 0, 4);
                stringBuilder.append("00000");
                char value7 = array[4];
                stringBuilder.append(value7);
                int value8 = text.length();
                if (value8 < 8) {
                    return stringBuilder.toString();
                }
                char value9 = text.charAt(7);
                stringBuilder.append(value9);
                return stringBuilder.toString();
            }
        }
        stringBuilder.append(array, 0, 5);
        stringBuilder.append("0000");
        stringBuilder.append(value2);
        int value10 = text.length();
        if (value10 < 8) {
            return stringBuilder.toString();
        }
        char value11 = text.charAt(7);
        stringBuilder.append(value11);
        return stringBuilder.toString();
    }
}
