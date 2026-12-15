package androidx.collection;

class ContainerHelpers {
    static final int[] EMPTY_INTS = new int[0];
    static final long[] EMPTY_LONGS = new long[0];
    static final Object[] EMPTY_OBJECTS = new Object[0];

    private ContainerHelpers() {
    }

    public static int binarySearch(int[] indices, int number, int number2) {
        number--;
        int number3 = 0;

        while (number3 <= number) {
            int number4 = number3 + number >>> 1;
            int number5 = indices[number4];
            if (number5 < number2) {
                number3 = number4 + 1;
            } else {
                if (number5 <= number2) {
                    return number4;
                }

                number = number4 - 1;
            }
        }

        return ~number3;
    }

    public static int binarySearch(long[] values, int number, long number2) {
        number--;
        int number3 = 0;

        while (number3 <= number) {
            int number4 = number3 + number >>> 1;
            long number5;
            int number6 = (number5 = values[number4] - number2) == 0L ? 0 : (number5 < 0L ? -1 : 1);
            if (number6 < 0) {
                number3 = number4 + 1;
            } else {
                if (number6 <= 0) {
                    return number4;
                }

                number = number4 - 1;
            }
        }

        return ~number3;
    }

    public static boolean equal(Object value, Object value2) {
        boolean flag = value == value2 || value != null && value.equals(value2);

        return flag;
    }

    public static int idealByteArraySize(int number) {
        for (int index = 4; index < 32; index++) {
            int number2 = (1 << index) - 12;
            if (number <= number2) {
                return number2;
            }
        }

        return number;
    }

    public static int idealIntArraySize(int number) {
        return idealByteArraySize(number * 4) / 4;
    }

    public static int idealLongArraySize(int number) {
        return idealByteArraySize(number * 8) / 8;
    }
}
