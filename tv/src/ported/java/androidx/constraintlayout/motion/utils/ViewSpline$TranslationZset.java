package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
class ViewSpline$TranslationZset extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$TranslationZset() {
        super();
    }

    public void setProperty(android.view.View view, float value) {
        float value2 = this.get(value);
        view.setTranslationZ(value2);
    }
}
