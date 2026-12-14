package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$ScaleYset extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$ScaleYset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setScaleY(value2);
    }
}
