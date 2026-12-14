package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$ScaleXset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$ScaleXset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setScaleX(value2);
    }
}
