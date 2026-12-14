package androidx.constraintlayout.motion.utils;

/** ViewTimeCycle.java */
class ViewTimeCycle$ElevationSet extends androidx.constraintlayout.motion.utils.ViewTimeCycle {
    public ViewTimeCycle$ElevationSet() {
        super();
    }

    public boolean setProperty(android.view.View view, float value, long value2, androidx.constraintlayout.core.motion.utils.KeyCache keyCache) {
        float value3 = this.get(value, value2, view, keyCache);
        view.setElevation(value3);
        return this.mContinue;
    }
}
