package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$AlphaSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$AlphaSet() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setAlpha(value2);
    }
}
