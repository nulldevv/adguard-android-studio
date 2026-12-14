package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$TranslationZset extends androidx.constraintlayout.motion.utils.ViewOscillator {
    public ViewOscillator$TranslationZset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setTranslationZ(value2);
    }
}
