package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$TranslationYset extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$TranslationYset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setTranslationY(value2);
    }
}
