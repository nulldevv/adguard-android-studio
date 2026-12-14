package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$TranslationXset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$TranslationXset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setTranslationX(value2);
    }
}
