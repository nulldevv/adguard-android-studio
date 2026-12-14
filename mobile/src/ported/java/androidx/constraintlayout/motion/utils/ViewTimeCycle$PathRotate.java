package androidx.constraintlayout.motion.utils;

/** ViewTimeCycle.java */
public class ViewTimeCycle$PathRotate extends androidx.constraintlayout.motion.utils.ViewTimeCycle {
    public ViewTimeCycle$PathRotate() {
        super();
    }

    public boolean setPathRotate(android.view.View view, androidx.constraintlayout.core.motion.utils.KeyCache keyCache, float value, long value2, double value3, double value4) {
        float value5 = this.get(value, value2, view, keyCache);
        double value6 = Math.atan2(value4, value3);
        double value7 = Math.toDegrees(value6);
        float value8 = (float) value7;
        float value9 = (value5 + value8);
        view.setRotation(value9);
        return this.mContinue;
    }

    public boolean setProperty(android.view.View view, float value, long value2, androidx.constraintlayout.core.motion.utils.KeyCache keyCache) {
        return this.mContinue;
    }
}
