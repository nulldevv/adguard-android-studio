package androidx.constraintlayout.motion.utils;

/** ViewTimeCycle.java */
class ViewTimeCycle$RotationXset extends androidx.constraintlayout.motion.utils.ViewTimeCycle {
    public ViewTimeCycle$RotationXset() {
        super();
    }

    public boolean setProperty(android.view.View view, float value, long value2, androidx.constraintlayout.core.motion.utils.KeyCache keyCache) {
        float value3 = this.get(value, value2, view, keyCache);
        view.setRotationX(value3);
        return this.mContinue;
    }
}
