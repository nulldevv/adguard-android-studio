package androidx.transition;

/** ChangeTransform.java */
class ChangeTransform$1 extends android.util.Property {
    public ChangeTransform$1(Class type, String text) {
        super(type, text);
    }

    public Object get(Object object) {
        androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix = (androidx.transition.ChangeTransform$PathAnimatorMatrix) object;
        float[] array = this.get(pathAnimatorMatrix);
        return array;
    }

    public float[] get(androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix) {
        return null;
    }

    public void set(androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix, float[] array) {
        pathAnimatorMatrix.setValues(array);
    }

    public void set(Object object, Object object2) {
        androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix = (androidx.transition.ChangeTransform$PathAnimatorMatrix) object;
        float[] array = (float[]) object2;
        this.set(pathAnimatorMatrix, array);
    }
}
