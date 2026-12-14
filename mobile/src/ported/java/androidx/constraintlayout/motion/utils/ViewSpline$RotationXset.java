package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$RotationXset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$RotationXset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setRotationX(value2);
    }
}
