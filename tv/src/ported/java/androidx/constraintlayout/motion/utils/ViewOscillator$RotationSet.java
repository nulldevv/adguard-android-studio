package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$RotationSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$RotationSet() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setRotation(value2);
    }
}
