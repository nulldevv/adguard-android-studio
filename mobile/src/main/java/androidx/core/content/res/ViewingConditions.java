package androidx.core.content.res;

final class ViewingConditions {
    static final ViewingConditions DEFAULT = make(CamUtils.WHITE_POINT_D65, (float)(CamUtils.yFromLStar(50.0F) * 63.66197723675813 / 100.0), 50.0F, 2.0F, false);
    private final float mAw;
    private final float mC;
    private final float mFl;
    private final float mFlRoot;
    private final float mN;
    private final float mNbb;
    private final float mNc;
    private final float mNcb;
    private final float[] mRgbD;
    private final float mZ;

    private ViewingConditions(float amount, float mAw, float mNbb, float mNcb, float amount2, float mNc, float[] mRgbD, float mFl, float mFlRoot, float amount3) {
        this.mN = amount;
        this.mAw = mAw;
        this.mNbb = mNbb;
        this.mNcb = mNcb;
        this.mC = amount2;
        this.mNc = mNc;
        this.mRgbD = mRgbD;
        this.mFl = mFl;
        this.mFlRoot = mFlRoot;
        this.mZ = amount3;
    }

    public static ViewingConditions make(float[] values, float amount, float amount2, float amount3, boolean flag) {
        float[][] values2 = CamUtils.XYZ_TO_CAM16RGB;
        float amount4 = values[0];
        float[] values3 = values2[0];
        float amount5 = values3[0];
        float amount6 = values[1];
        float amount7 = values3[1];
        float amount8 = values[2];
        amount7 = amount5 * amount4 + amount7 * amount6 + values3[2] * amount8;
        values3 = values2[1];
        amount5 = values3[0] * amount4 + values3[1] * amount6 + values3[2] * amount8;
        float[] values4 = values2[2];
        amount4 = amount4 * values4[0] + amount6 * values4[1] + amount8 * values4[2];
        amount8 = amount3 / 10.0F + 0.8F;
        if (amount8 >= 0.9) {
            amount6 = CamUtils.lerp(0.59F, 0.69F, (amount8 - 0.9F) * 10.0F);
        } else {
            amount6 = CamUtils.lerp(0.525F, 0.59F, (amount8 - 0.8F) * 10.0F);
        }

        if (flag) {
            amount3 = 1.0F;
        } else {
            amount3 = (1.0F - (float)Math.exp((-amount - 42.0F) / 92.0F) * 0.2777778F) * amount8;
        }

        double amount9 = amount3;
        if (amount9 > 1.0) {
            amount3 = 1.0F;
        } else if (amount9 < 0.0) {
            amount3 = 0.0F;
        }

        float amount10 = 100.0F / amount7;
        float amount11 = 100.0F / amount5;
        float amount12 = 100.0F / amount4;
        float[] values5 = new float[]{amount10 * amount3 + 1.0F - amount3, amount11 * amount3 + 1.0F - amount3, amount12 * amount3 + 1.0F - amount3};
        amount3 = 1.0F / (5.0F * amount + 1.0F);
        amount10 = amount3 * amount3 * amount3 * amount3;
        amount3 = 1.0F - amount10;
        amount = amount10 * amount + 0.1F * amount3 * amount3 * (float)Math.cbrt(amount * 5.0);
        amount2 = CamUtils.yFromLStar(amount2) / values[1];
        amount9 = amount2;
        amount3 = (float)Math.sqrt(amount9);
        amount10 = 0.725F / (float)Math.pow(amount9, 0.2);
        amount7 = (float)Math.pow(values5[0] * amount * amount7 / 100.0, 0.42);
        amount5 = (float)Math.pow(values5[1] * amount * amount5 / 100.0, 0.42);
        amount4 = (float)Math.pow(values5[2] * amount * amount4 / 100.0, 0.42);
        values = new float[]{amount7, amount5, amount4};
        amount5 = values[0];
        amount5 = amount5 * 400.0F / (amount5 + 27.13F);
        amount7 = values[1];
        amount7 = amount7 * 400.0F / (amount7 + 27.13F);
        amount4 = values[2];
        amount4 = 400.0F * amount4 / (amount4 + 27.13F);
        values = new float[]{amount5, amount7, amount4};
        return new ViewingConditions(
            amount2, (values[0] * 2.0F + values[1] + values[2] * 0.05F) * amount10, amount10, amount10, amount6, amount8, values5, amount, (float)Math.pow(amount, 0.25), amount3 + 1.48F
        );
    }

    public float getAw() {
        return this.mAw;
    }

    public float getC() {
        return this.mC;
    }

    public float getFl() {
        return this.mFl;
    }

    public float getFlRoot() {
        return this.mFlRoot;
    }

    public float getN() {
        return this.mN;
    }

    public float getNbb() {
        return this.mNbb;
    }

    public float getNc() {
        return this.mNc;
    }

    public float getNcb() {
        return this.mNcb;
    }

    public float[] getRgbD() {
        return this.mRgbD;
    }

    public float getZ() {
        return this.mZ;
    }
}
