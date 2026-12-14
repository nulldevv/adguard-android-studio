package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$ScaleXset extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$ScaleXset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setScaleX(value2);
    }
}
