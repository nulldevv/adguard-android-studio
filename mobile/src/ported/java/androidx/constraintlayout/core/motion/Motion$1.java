package androidx.constraintlayout.core.motion;

/** Motion.java */
final class Motion$1 implements androidx.constraintlayout.core.motion.utils.DifferentialInterpolator {
    float mX;
    final androidx.constraintlayout.core.motion.utils.Easing val$easing;

    public Motion$1(androidx.constraintlayout.core.motion.utils.Easing easing) {
        this.val$easing = easing;
    }

    public float getInterpolation(float value) {
        this.mX = value;
        androidx.constraintlayout.core.motion.utils.Easing easing = this.val$easing;
        double value2 = (double) value;
        double value3 = easing.get(value2);
        return (float) value3;
    }

    public float getVelocity() {
        androidx.constraintlayout.core.motion.utils.Easing easing = this.val$easing;
        float value = this.mX;
        double value2 = (double) value;
        double value3 = easing.getDiff(value2);
        return (float) value3;
    }
}
