package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$AlphaSet extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$AlphaSet() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setAlpha(value2);
    }
}
