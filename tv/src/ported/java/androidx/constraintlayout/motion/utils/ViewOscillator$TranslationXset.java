package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$TranslationXset extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$TranslationXset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setTranslationX(value2);
    }
}
