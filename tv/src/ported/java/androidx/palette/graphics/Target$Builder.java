package androidx.palette.graphics;

/** Target.java */
public final class Target$Builder {
    private final androidx.palette.graphics.Target mTarget;

    public Target$Builder() {
        androidx.palette.graphics.Target target = new androidx.palette.graphics.Target();
        this.mTarget = target;
    }

    public Target$Builder(androidx.palette.graphics.Target target) {
        androidx.palette.graphics.Target target2 = new androidx.palette.graphics.Target(target);
        this.mTarget = target2;
    }

    public androidx.palette.graphics.Target build() {
        return this.mTarget;
    }

    public androidx.palette.graphics.Target$Builder setExclusive(boolean flag) {
        androidx.palette.graphics.Target target = this.mTarget;
        target.mIsExclusive = flag;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setLightnessWeight(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mWeights;
        array[1] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setMaximumLightness(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mLightnessTargets;
        array[2] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setMaximumSaturation(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mSaturationTargets;
        array[2] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setMinimumLightness(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mLightnessTargets;
        array[0] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setMinimumSaturation(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mSaturationTargets;
        array[0] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setPopulationWeight(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mWeights;
        array[2] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setSaturationWeight(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mWeights;
        array[0] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setTargetLightness(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mLightnessTargets;
        array[1] = value;
        return this;
    }

    public androidx.palette.graphics.Target$Builder setTargetSaturation(float value) {
        androidx.palette.graphics.Target target = this.mTarget;
        float[] array = target.mSaturationTargets;
        array[1] = value;
        return this;
    }
}
