package androidx.transition;

/** Transition.java */
class Transition$1 extends androidx.transition.PathMotion {
    public Transition$1() {
        super();
    }

    public android.graphics.Path getPath(float value, float value2, float value3, float value4) {
        android.graphics.Path path = new android.graphics.Path();
        path.moveTo(value, value2);
        path.lineTo(value3, value4);
        return path;
    }
}
