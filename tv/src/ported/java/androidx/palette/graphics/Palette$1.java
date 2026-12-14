package androidx.palette.graphics;

/** Palette.java */
final class Palette$1 implements androidx.palette.graphics.Palette$Filter {
    private static final float BLACK_MAX_LIGHTNESS = 0.05f;
    private static final float WHITE_MIN_LIGHTNESS = 0.95f;

    public Palette$1() {}

    private boolean isBlack(float[] array) {
        float value = array[2];
        int value2 = (value == 0.05000000074505806f ? 0 : value < 0.05000000074505806f ? -1 : 1);
        if (value2 > 0) {
            return false;
        }
        return true;
    }

    private boolean isNearRedILine(float[] array) {
        float value = array[0];
        int value2 = (value == 10.0f ? 0 : value > 10.0f ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        int value3 = (value == 37.0f ? 0 : value < 37.0f ? -1 : 1);
        if (value3 > 0) {
            return false;
        }
        float value4 = array[1];
        int value5 = (value4 == 0.8199999928474426f ? 0 : value4 < 0.8199999928474426f ? -1 : 1);
        if (value5 > 0) {
            return false;
        }
        return true;
    }

    private boolean isWhite(float[] array) {
        float value = array[2];
        int value2 = (value == 0.949999988079071f ? 0 : value > 0.949999988079071f ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        return true;
    }

    public boolean isAllowed(int value, float[] array) {
        boolean flag = this.isWhite(array);
        if (flag) {
            return false;
        }
        boolean flag2 = this.isBlack(array);
        if (flag2) {
            return false;
        }
        boolean flag3 = this.isNearRedILine(array);
        if (flag3) {
            return false;
        }
        return true;
    }
}
