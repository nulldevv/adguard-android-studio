package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$RotationSet extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$RotationSet() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setRotation(value2);
    }
}
