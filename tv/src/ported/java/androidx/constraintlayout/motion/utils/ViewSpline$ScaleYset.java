package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$ScaleYset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$ScaleYset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setScaleY(value2);
    }
}
