package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$PivotXset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$PivotXset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setPivotX(value2);
    }
}
