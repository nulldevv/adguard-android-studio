package androidx.transition;

/** ChangeTransform.java */
class ChangeTransform$2 extends android.util.Property {
    public ChangeTransform$2(Class type, String text) {
        super(type, text);
    }

    public android.graphics.PointF get(androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix) {
        return null;
    }

    public Object get(Object object) {
        androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix = (androidx.transition.ChangeTransform$PathAnimatorMatrix) object;
        android.graphics.PointF pointF = this.get(pathAnimatorMatrix);
        return pointF;
    }

    public void set(androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix, android.graphics.PointF pointF) {
        pathAnimatorMatrix.setTranslation(pointF);
    }

    public void set(Object object, Object object2) {
        androidx.transition.ChangeTransform$PathAnimatorMatrix pathAnimatorMatrix = (androidx.transition.ChangeTransform$PathAnimatorMatrix) object;
        android.graphics.PointF pointF = (android.graphics.PointF) object2;
        this.set(pathAnimatorMatrix, pointF);
    }
}
