package androidx.core.graphics;

/** Matrix.kt */
public final class MatrixKt {
    private MatrixKt() {}

    public static final android.graphics.Matrix rotationMatrix(float value, float value2, float value3) {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setRotate(value, value2, value3);
        return matrix;
    }

    public static android.graphics.Matrix rotationMatrix$default(float value, float value2, float value3, int value4, Object object) {
        int value5 = (value4 & 2);
        if (value5 == 0) {
            int value6 = (value4 & 4);
            if (value6 == 0) {
                return androidx.core.graphics.MatrixKt.rotationMatrix(value, value2, value3);
            }
            return androidx.core.graphics.MatrixKt.rotationMatrix(value, value2, 0.0f);
        }
        int value7 = (value4 & 4);
        if (value7 == 0) {
            return androidx.core.graphics.MatrixKt.rotationMatrix(value, 0.0f, value3);
        }
        return androidx.core.graphics.MatrixKt.rotationMatrix(value, 0.0f, 0.0f);
    }

    public static final android.graphics.Matrix scaleMatrix(float value, float value2) {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setScale(value, value2);
        return matrix;
    }

    public static android.graphics.Matrix scaleMatrix$default(float value, float value2, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                return androidx.core.graphics.MatrixKt.scaleMatrix(value, value2);
            }
            return androidx.core.graphics.MatrixKt.scaleMatrix(value, 1.0f);
        }
        int value6 = (value3 & 2);
        if (value6 == 0) {
            return androidx.core.graphics.MatrixKt.scaleMatrix(1.0f, value2);
        }
        return androidx.core.graphics.MatrixKt.scaleMatrix(1.0f, 1.0f);
    }

    public static final android.graphics.Matrix times(android.graphics.Matrix matrix, android.graphics.Matrix matrix2) {
        android.graphics.Matrix matrix3 = new android.graphics.Matrix(matrix);
        matrix3.preConcat(matrix2);
        return matrix3;
    }

    public static final android.graphics.Matrix translationMatrix(float value, float value2) {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setTranslate(value, value2);
        return matrix;
    }

    public static android.graphics.Matrix translationMatrix$default(float value, float value2, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                return androidx.core.graphics.MatrixKt.translationMatrix(value, value2);
            }
            return androidx.core.graphics.MatrixKt.translationMatrix(value, 0.0f);
        }
        int value6 = (value3 & 2);
        if (value6 == 0) {
            return androidx.core.graphics.MatrixKt.translationMatrix(0.0f, value2);
        }
        return androidx.core.graphics.MatrixKt.translationMatrix(0.0f, 0.0f);
    }

    public static final float[] values(android.graphics.Matrix matrix) {
        float[] array = new float[9];
        matrix.getValues(array);
        return array;
    }
}
