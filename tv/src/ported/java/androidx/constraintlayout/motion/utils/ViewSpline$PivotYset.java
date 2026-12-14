package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$PivotYset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$PivotYset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setPivotY(value2);
    }
}
