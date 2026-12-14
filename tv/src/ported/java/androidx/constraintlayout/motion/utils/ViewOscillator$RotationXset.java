package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$RotationXset extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$RotationXset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setRotationX(value2);
    }
}
