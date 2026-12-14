package androidx.constraintlayout.motion.utils;

/** ViewTimeCycle.java */
class ViewTimeCycle$TranslationYset extends androidx.constraintlayout.motion.utils.ViewTimeCycle {
    public ViewTimeCycle$TranslationYset() {
        super();
    }

    public boolean setProperty(android.view.View view, float value, long value2, androidx.constraintlayout.core.motion.utils.KeyCache keyCache) {
        float value3 = this.get(value, value2, view, keyCache);
        view.setTranslationY(value3);
        return this.mContinue;
    }
}
