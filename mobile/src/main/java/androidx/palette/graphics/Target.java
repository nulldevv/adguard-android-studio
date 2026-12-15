package androidx.palette.graphics;

public final class Target {
    public static final Target DARK_MUTED;
    public static final Target DARK_VIBRANT;
    static final int INDEX_MAX = 2;
    static final int INDEX_MIN = 0;
    static final int INDEX_TARGET = 1;
    static final int INDEX_WEIGHT_LUMA = 1;
    static final int INDEX_WEIGHT_POP = 2;
    static final int INDEX_WEIGHT_SAT = 0;
    public static final Target LIGHT_MUTED;
    public static final Target LIGHT_VIBRANT;
    private static final float MAX_DARK_LUMA = 0.45F;
    private static final float MAX_MUTED_SATURATION = 0.4F;
    private static final float MAX_NORMAL_LUMA = 0.7F;
    private static final float MIN_LIGHT_LUMA = 0.55F;
    private static final float MIN_NORMAL_LUMA = 0.3F;
    private static final float MIN_VIBRANT_SATURATION = 0.35F;
    public static final Target MUTED;
    private static final float TARGET_DARK_LUMA = 0.26F;
    private static final float TARGET_LIGHT_LUMA = 0.74F;
    private static final float TARGET_MUTED_SATURATION = 0.3F;
    private static final float TARGET_NORMAL_LUMA = 0.5F;
    private static final float TARGET_VIBRANT_SATURATION = 1.0F;
    public static final Target VIBRANT;
    private static final float WEIGHT_LUMA = 0.52F;
    private static final float WEIGHT_POPULATION = 0.24F;
    private static final float WEIGHT_SATURATION = 0.24F;
    boolean mIsExclusive;
    final float[] mLightnessTargets;
    final float[] mSaturationTargets;
    final float[] mWeights;

    static {
        Target target = new Target();
        LIGHT_VIBRANT = target;
        setDefaultLightLightnessValues(target);
        setDefaultVibrantSaturationValues(target);
        target = new Target();
        VIBRANT = target;
        setDefaultNormalLightnessValues(target);
        setDefaultVibrantSaturationValues(target);
        target = new Target();
        DARK_VIBRANT = target;
        setDefaultDarkLightnessValues(target);
        setDefaultVibrantSaturationValues(target);
        target = new Target();
        LIGHT_MUTED = target;
        setDefaultLightLightnessValues(target);
        setDefaultMutedSaturationValues(target);
        target = new Target();
        MUTED = target;
        setDefaultNormalLightnessValues(target);
        setDefaultMutedSaturationValues(target);
        target = new Target();
        DARK_MUTED = target;
        setDefaultDarkLightnessValues(target);
        setDefaultMutedSaturationValues(target);
    }

    public Target() {
        float[] values = new float[3];
        this.mSaturationTargets = values;
        float[] values2 = new float[3];
        this.mLightnessTargets = values2;
        this.mWeights = new float[3];
        this.mIsExclusive = true;
        setTargetDefaultValues(values);
        setTargetDefaultValues(values2);
        this.setDefaultWeights();
    }

    public Target(Target target) {
        float[] values = new float[3];
        this.mSaturationTargets = values;
        float[] values2 = new float[3];
        this.mLightnessTargets = values2;
        float[] values3 = new float[3];
        this.mWeights = values3;
        this.mIsExclusive = true;
        System.arraycopy(target.mSaturationTargets, 0, values, 0, values.length);
        System.arraycopy(target.mLightnessTargets, 0, values2, 0, values2.length);
        System.arraycopy(target.mWeights, 0, values3, 0, values3.length);
    }

    private static void setDefaultDarkLightnessValues(Target target) {
        float[] values = target.mLightnessTargets;
        values[1] = 0.26F;
        values[2] = 0.45F;
    }

    private static void setDefaultLightLightnessValues(Target target) {
        float[] values = target.mLightnessTargets;
        values[0] = 0.55F;
        values[1] = 0.74F;
    }

    private static void setDefaultMutedSaturationValues(Target target) {
        float[] values = target.mSaturationTargets;
        values[1] = 0.3F;
        values[2] = 0.4F;
    }

    private static void setDefaultNormalLightnessValues(Target target) {
        float[] values = target.mLightnessTargets;
        values[0] = 0.3F;
        values[1] = 0.5F;
        values[2] = 0.7F;
    }

    private static void setDefaultVibrantSaturationValues(Target target) {
        float[] values = target.mSaturationTargets;
        values[0] = 0.35F;
        values[1] = 1.0F;
    }

    private void setDefaultWeights() {
        float[] mWeights = this.mWeights;
        mWeights[0] = 0.24F;
        mWeights[1] = 0.52F;
        mWeights[2] = 0.24F;
    }

    private static void setTargetDefaultValues(float[] values) {
        values[0] = 0.0F;
        values[1] = 0.5F;
        values[2] = 1.0F;
    }

    public float getLightnessWeight() {
        return this.mWeights[1];
    }

    public float getMaximumLightness() {
        return this.mLightnessTargets[2];
    }

    public float getMaximumSaturation() {
        return this.mSaturationTargets[2];
    }

    public float getMinimumLightness() {
        return this.mLightnessTargets[0];
    }

    public float getMinimumSaturation() {
        return this.mSaturationTargets[0];
    }

    public float getPopulationWeight() {
        return this.mWeights[2];
    }

    public float getSaturationWeight() {
        return this.mWeights[0];
    }

    public float getTargetLightness() {
        return this.mLightnessTargets[1];
    }

    public float getTargetSaturation() {
        return this.mSaturationTargets[1];
    }

    public boolean isExclusive() {
        return this.mIsExclusive;
    }

    public void normalizeWeights() {
        int number = this.mWeights.length;
        byte octet = 0;
        float amount = 0.0F;
        int number2 = 0;

        while (number2 < number) {
            float amount2 = this.mWeights[number2];
            float amount3 = amount;
            if (amount2 > 0.0F) {
                amount3 = amount + amount2;
            }

            number2++;
            amount = amount3;
        }

        if (amount != 0.0F) {
            number = this.mWeights.length;

            for (int index = octet; index < number; index++) {
                float[] mWeights = this.mWeights;
                float amount4 = mWeights[index];
                if (amount4 > 0.0F) {
                    mWeights[index] = amount4 / amount;
                }
            }
        }
    }
}
