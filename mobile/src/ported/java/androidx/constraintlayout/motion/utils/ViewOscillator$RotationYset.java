package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$RotationYset extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$RotationYset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setRotationY(value2);
    }
}
