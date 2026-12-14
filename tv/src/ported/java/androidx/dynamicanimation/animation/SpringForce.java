package androidx.dynamicanimation.animation;

/** SpringForce.java */
public final class SpringForce implements androidx.dynamicanimation.animation.Force {
    public static final float DAMPING_RATIO_HIGH_BOUNCY = 0.2f;
    public static final float DAMPING_RATIO_LOW_BOUNCY = 0.75f;
    public static final float DAMPING_RATIO_MEDIUM_BOUNCY = 0.5f;
    public static final float DAMPING_RATIO_NO_BOUNCY = 1.0f;
    public static final float STIFFNESS_HIGH = 10000.0f;
    public static final float STIFFNESS_LOW = 200.0f;
    public static final float STIFFNESS_MEDIUM = 1500.0f;
    public static final float STIFFNESS_VERY_LOW = 50.0f;
    private static final double UNSET = 1.7976931348623157E308;
    private static final double VELOCITY_THRESHOLD_MULTIPLIER = 62.5;
    private double mDampedFreq;
    double mDampingRatio;
    private double mFinalPosition;
    private double mGammaMinus;
    private double mGammaPlus;
    private boolean mInitialized;
    private final androidx.dynamicanimation.animation.DynamicAnimation$MassState mMassState;
    double mNaturalFreq;
    private double mValueThreshold;
    private double mVelocityThreshold;

    public SpringForce() {
        double value = Math.sqrt(1500.0d);
        this.mNaturalFreq = value;
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = 1.7976931348623157e+308d;
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState = new androidx.dynamicanimation.animation.DynamicAnimation$MassState();
        this.mMassState = massState;
    }

    public SpringForce(float value) {
        double value2 = Math.sqrt(1500.0d);
        this.mNaturalFreq = value2;
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = 1.7976931348623157e+308d;
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState = new androidx.dynamicanimation.animation.DynamicAnimation$MassState();
        this.mMassState = massState;
        double value3 = (double) value;
        this.mFinalPosition = value3;
    }

    private void init() {
        boolean flag = this.mInitialized;
        if (!flag) {
            double value = this.mFinalPosition;
            int value2 = (value == 1.7976931348623157e+308d ? 0 : value > 1.7976931348623157e+308d ? 1 : -1);
            if (value2 == 0) {
                IllegalStateException illegalStateException = new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
                throw illegalStateException;
            }
            double value3 = this.mDampingRatio;
            int value4 = (value3 == 1.0d ? 0 : value3 > 1.0d ? 1 : -1);
            if (value4 <= 0) {
                int value5 = (value3 == 0.0d ? 0 : value3 > 0.0d ? 1 : -1);
                if (value5 < 0) {
                    this.mInitialized = true;
                    return;
                }
                int value6 = (value3 == 1.0d ? 0 : value3 < 1.0d ? -1 : 1);
                if (value6 >= 0) {
                    this.mInitialized = true;
                    return;
                }
                double value7 = this.mNaturalFreq;
                double value8 = (value3 * value3);
                double value9 = (1.0d - value8);
                double value10 = Math.sqrt(value9);
                double value11 = (value7 * value10);
                this.mDampedFreq = value11;
                this.mInitialized = true;
                return;
            }
            double value12 = -value3;
            double value13 = this.mNaturalFreq;
            double value14 = (value12 * value13);
            double value15 = (value3 * value3);
            double value16 = (value15 - 1.0d);
            double value17 = Math.sqrt(value16);
            double value18 = (value13 * value17);
            double value19 = (value14 + value18);
            this.mGammaPlus = value19;
            double value20 = this.mDampingRatio;
            double value21 = -value20;
            double value22 = this.mNaturalFreq;
            double value23 = (value21 * value22);
            double value24 = (value20 * value20);
            double value25 = (value24 - 1.0d);
            double value26 = Math.sqrt(value25);
            double value27 = (value22 * value26);
            double value28 = (value23 - value27);
            this.mGammaMinus = value28;
            this.mInitialized = true;
            return;
        }
    }

    public float getAcceleration(float value, float value2) {
        float value3 = this.getFinalPosition();
        float value4 = (value - value3);
        double value5 = this.mNaturalFreq;
        double value6 = (value5 * value5);
        double value7 = (value5 * 2.0d);
        double value8 = this.mDampingRatio;
        double value9 = (value7 * value8);
        double value10 = -value6;
        double value11 = (double) value4;
        double value12 = (value10 * value11);
        double value13 = (double) value2;
        double value14 = (value9 * value13);
        double value15 = (value12 - value14);
        return (float) value15;
    }

    public float getDampingRatio() {
        double value = this.mDampingRatio;
        return (float) value;
    }

    public float getFinalPosition() {
        double value = this.mFinalPosition;
        return (float) value;
    }

    public float getStiffness() {
        double value = this.mNaturalFreq;
        double value2 = (value * value);
        return (float) value2;
    }

    public boolean isAtEquilibrium(float value, float value2) {
        float value3 = Math.abs(value2);
        double value4 = (double) value3;
        double value5 = this.mVelocityThreshold;
        int value6 = (value4 == value5 ? 0 : value4 < value5 ? -1 : 1);
        if (value6 >= 0) {
            return false;
        }
        float value7 = this.getFinalPosition();
        float value8 = (value - value7);
        float value9 = Math.abs(value8);
        double value10 = (double) value9;
        double value11 = this.mValueThreshold;
        int value12 = (value10 == value11 ? 0 : value10 < value11 ? -1 : 1);
        if (value12 >= 0) {
            return false;
        }
        return true;
    }

    public androidx.dynamicanimation.animation.SpringForce setDampingRatio(float value) {
        int value2 = (value == 0.0f ? 0 : value < 0.0f ? -1 : 1);
        if (value2 < 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Damping ratio must be non-negative");
            throw illegalArgumentException;
        }
        double value3 = (double) value;
        this.mDampingRatio = value3;
        this.mInitialized = false;
        return this;
    }

    public androidx.dynamicanimation.animation.SpringForce setFinalPosition(float value) {
        double value2 = (double) value;
        this.mFinalPosition = value2;
        return this;
    }

    public androidx.dynamicanimation.animation.SpringForce setStiffness(float value) {
        int value2 = (value == 0.0f ? 0 : value < 0.0f ? -1 : 1);
        if (value2 <= 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Spring stiffness constant must be positive.");
            throw illegalArgumentException;
        }
        double value3 = (double) value;
        double value4 = Math.sqrt(value3);
        this.mNaturalFreq = value4;
        this.mInitialized = false;
        return this;
    }

    public void setValueThreshold(double value) {
        double value2 = Math.abs(value);
        this.mValueThreshold = value2;
        double value3 = (value2 * 62.5d);
        this.mVelocityThreshold = value3;
    }

    public androidx.dynamicanimation.animation.DynamicAnimation$MassState updateValues(double value, double value2, long value3) {
        this.init();
        double value4 = (double) value3;
        double value5 = (value4 / 1000.0d);
        double value6 = this.mFinalPosition;
        double value7 = (value - value6);
        double value8 = this.mDampingRatio;
        int value9 = (value8 == 1.0d ? 0 : value8 > 1.0d ? 1 : -1);
        if (value9 <= 0) {
            int value10 = (value8 == 1.0d ? 0 : value8 > 1.0d ? 1 : -1);
            if (value10 != 0) {
                double value11 = this.mDampedFreq;
                double value12 = (1.0d / value11);
                double value13 = this.mNaturalFreq;
                double value14 = (value8 * value13);
                double value15 = (value14 * value7);
                double value16 = (value15 + value2);
                double value17 = (value12 * value16);
                double value18 = -value8;
                double value19 = (value18 * value13);
                double value20 = (value19 * value5);
                double value21 = Math.pow(2.718281828459045d, value20);
                double value22 = this.mDampedFreq;
                double value23 = (value22 * value5);
                double value24 = Math.cos(value23);
                double value25 = (value24 * value7);
                double value26 = this.mDampedFreq;
                double value27 = (value26 * value5);
                double value28 = Math.sin(value27);
                double value29 = (value28 * value17);
                double value30 = (value25 + value29);
                double value31 = (value21 * value30);
                double value32 = this.mNaturalFreq;
                double value33 = -value32;
                double value34 = (value33 * value31);
                double value35 = this.mDampingRatio;
                double value36 = (value34 * value35);
                double value37 = -value35;
                double value38 = (value37 * value32);
                double value39 = (value38 * value5);
                double value40 = Math.pow(2.718281828459045d, value39);
                double value41 = this.mDampedFreq;
                double value42 = -value41;
                double value43 = (value42 * value7);
                double value44 = (value41 * value5);
                double value45 = Math.sin(value44);
                double value46 = (value43 * value45);
                double value47 = this.mDampedFreq;
                double value48 = (value17 * value47);
                double value49 = (value47 * value5);
                double value50 = Math.cos(value49);
                double value51 = (value48 * value50);
                double value52 = (value46 + value51);
                double value53 = (value40 * value52);
                double value54 = (value36 + value53);
                androidx.dynamicanimation.animation.DynamicAnimation$MassState massState = this.mMassState;
                double value55 = this.mFinalPosition;
                double value56 = (value31 + value55);
                float value57 = (float) value56;
                massState.mValue = value57;
                float value58 = (float) value54;
                massState.mVelocity = value58;
                return massState;
            }
            double value59 = this.mNaturalFreq;
            double value60 = (value59 * value7);
            double value61 = (value2 + value60);
            double value62 = (value61 * value5);
            double value63 = (value7 + value62);
            double value64 = -value59;
            double value65 = (value64 * value5);
            double value66 = Math.pow(2.718281828459045d, value65);
            double value67 = (value66 * value63);
            double value68 = this.mNaturalFreq;
            double value69 = -value68;
            double value70 = (value69 * value5);
            double value71 = Math.pow(2.718281828459045d, value70);
            double value72 = (value63 * value71);
            double value73 = this.mNaturalFreq;
            double value74 = -value73;
            double value75 = (value72 * value74);
            double value76 = -value73;
            double value77 = (value76 * value5);
            double value78 = Math.pow(2.718281828459045d, value77);
            double value79 = (value61 * value78);
            double value80 = (value79 + value75);
            androidx.dynamicanimation.animation.DynamicAnimation$MassState massState2 = this.mMassState;
            double value81 = this.mFinalPosition;
            double value82 = (value67 + value81);
            float value83 = (float) value82;
            massState2.mValue = value83;
            float value84 = (float) value80;
            massState2.mVelocity = value84;
            return massState2;
        }
        double value85 = this.mGammaMinus;
        double value86 = (value85 * value7);
        double value87 = (value86 - value2);
        double value88 = this.mGammaPlus;
        double value89 = (value85 - value88);
        double value90 = (value87 / value89);
        double value91 = (value7 - value90);
        double value92 = (value7 * value85);
        double value93 = (value92 - value2);
        double value94 = (value85 - value88);
        double value95 = (value93 / value94);
        double value96 = (value85 * value5);
        double value97 = Math.pow(2.718281828459045d, value96);
        double value98 = (value97 * value91);
        double value99 = this.mGammaPlus;
        double value100 = (value99 * value5);
        double value101 = Math.pow(2.718281828459045d, value100);
        double value102 = (value101 * value95);
        double value103 = (value98 + value102);
        double value104 = this.mGammaMinus;
        double value105 = (value91 * value104);
        double value106 = (value104 * value5);
        double value107 = Math.pow(2.718281828459045d, value106);
        double value108 = (value105 * value107);
        double value109 = this.mGammaPlus;
        double value110 = (value95 * value109);
        double value111 = (value109 * value5);
        double value112 = Math.pow(2.718281828459045d, value111);
        double value113 = (value110 * value112);
        double value114 = (value108 + value113);
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState3 = this.mMassState;
        double value115 = this.mFinalPosition;
        double value116 = (value103 + value115);
        float value117 = (float) value116;
        massState3.mValue = value117;
        float value118 = (float) value114;
        massState3.mVelocity = value118;
        return massState3;
    }
}
