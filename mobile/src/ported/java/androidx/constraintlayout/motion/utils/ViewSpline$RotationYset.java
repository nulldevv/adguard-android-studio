package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$RotationYset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$RotationYset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setRotationY(value2);
    }
}
