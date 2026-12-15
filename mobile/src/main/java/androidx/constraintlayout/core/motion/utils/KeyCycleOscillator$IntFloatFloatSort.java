package androidx.constraintlayout.core.motion.utils;

/** KeyCycleOscillator.java */
class KeyCycleOscillator$IntFloatFloatSort {
    private KeyCycleOscillator$IntFloatFloatSort() {
    }

    private static int partition(int[] indices, float[] values, float[] values2, int number, int number2) {
        int number3 = indices[number2];
        int number4 = number;

        while (number < number2) {
            int number5 = number4;
            if (indices[number] <= number3) {
                swap(indices, values, values2, number4, number);
                number5 = number4 + 1;
            }

            number++;
            number4 = number5;
        }

        swap(indices, values, values2, number4, number2);
        return number4;
    }

    public static void sort(int[] indices, float[] values, float[] values2, int number, int number2) {
        int[] indices2 = new int[indices.length + 10];
        indices2[0] = number2;
        indices2[1] = number;
        number = 2;

        while (number > 0) {
            int number3 = indices2[number - 1];
            number2 = number - 2;
            int number4 = indices2[number2];
            if (number3 < number4) {
                int number5 = partition(indices, values, values2, number3, number4);
                indices2[number2] = number5 - 1;
                indices2[number - 1] = number3;
                indices2[number] = number4;
                number2 = number + 2;
                indices2[number + 1] = number5 + 1;
                number = number2;
            } else {
                number = number2;
            }
        }
    }

    private static void swap(int[] indices, float[] values, float[] values2, int number, int number2) {
        int number3 = indices[number];
        indices[number] = indices[number2];
        indices[number2] = number3;
        float amount = values[number];
        values[number] = values[number2];
        values[number2] = amount;
        amount = values2[number];
        values2[number] = values2[number2];
        values2[number2] = amount;
    }
}
