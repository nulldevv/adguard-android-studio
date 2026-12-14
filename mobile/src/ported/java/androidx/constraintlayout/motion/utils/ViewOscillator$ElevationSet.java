package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$ElevationSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$ElevationSet() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setElevation(value2);
    }
}
