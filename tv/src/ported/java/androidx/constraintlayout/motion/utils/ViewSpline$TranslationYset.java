package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$TranslationYset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$TranslationYset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setTranslationY(value2);
    }
}
