package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$ElevationSet extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$ElevationSet() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setElevation(value2);
    }
}
