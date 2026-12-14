package androidx.transition;

/** ChangeImageTransform.java */
class ChangeImageTransform$1 implements android.animation.TypeEvaluator {
    public ChangeImageTransform$1() {}

    public android.graphics.Matrix evaluate(float value, android.graphics.Matrix matrix, android.graphics.Matrix matrix2) {
        return null;
    }

    public Object evaluate(float value, Object object, Object object2) {
        android.graphics.Matrix matrix = (android.graphics.Matrix) object;
        android.graphics.Matrix matrix2 = (android.graphics.Matrix) object2;
        android.graphics.Matrix matrix3 = this.evaluate(value, matrix, matrix2);
        return matrix3;
    }
}
