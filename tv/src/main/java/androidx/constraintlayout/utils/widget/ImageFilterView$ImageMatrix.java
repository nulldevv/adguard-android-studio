package androidx.constraintlayout.utils.widget;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;

/** ImageFilterView.java */
class ImageFilterView$ImageMatrix {
    float[] m = new float[20];
    float mBrightness;
    ColorMatrix mColorMatrix = new ColorMatrix();
    float mContrast;
    float mSaturation;
    ColorMatrix mTmpColorMatrix = new ColorMatrix();
    float mWarmth;

    public ImageFilterView$ImageMatrix() {
        this.mBrightness = 1.0F;
        this.mSaturation = 1.0F;
        this.mContrast = 1.0F;
        this.mWarmth = 1.0F;
    }

    private void brightness(float amount) {
        float[] values = this.m;
        values[0] = amount;
        values[1] = 0.0F;
        values[2] = 0.0F;
        values[3] = 0.0F;
        values[4] = 0.0F;
        values[5] = 0.0F;
        values[6] = amount;
        values[7] = 0.0F;
        values[8] = 0.0F;
        values[9] = 0.0F;
        values[10] = 0.0F;
        values[11] = 0.0F;
        values[12] = amount;
        values[13] = 0.0F;
        values[14] = 0.0F;
        values[15] = 0.0F;
        values[16] = 0.0F;
        values[17] = 0.0F;
        values[18] = 1.0F;
        values[19] = 0.0F;
    }

    private void saturation(float amount) {
        float amount2 = 1.0F - amount;
        float amount3 = 0.2999F * amount2;
        float amount4 = 0.587F * amount2;
        amount2 *= 0.114F;
        float[] values = this.m;
        values[0] = amount3 + amount;
        values[1] = amount4;
        values[2] = amount2;
        values[3] = 0.0F;
        values[4] = 0.0F;
        values[5] = amount3;
        values[6] = amount4 + amount;
        values[7] = amount2;
        values[8] = 0.0F;
        values[9] = 0.0F;
        values[10] = amount3;
        values[11] = amount4;
        values[12] = amount2 + amount;
        values[13] = 0.0F;
        values[14] = 0.0F;
        values[15] = 0.0F;
        values[16] = 0.0F;
        values[17] = 0.0F;
        values[18] = 1.0F;
        values[19] = 0.0F;
    }

    private void warmth(float amount) {
        float amount2 = amount;
        if (amount <= 0.0F) {
            amount2 = 0.01F;
        }

        amount = 5000.0F / amount2 / 100.0F;
        float amount3;
        if (amount > 66.0F) {
            double amount4 = amount - 60.0F;
            amount3 = (float)Math.pow(amount4, -0.13320476F) * 329.69873F;
            amount2 = (float)Math.pow(amount4, 0.075514846F) * 288.12216F;
        } else {
            amount2 = (float)Math.log(amount) * 99.4708F - 161.11957F;
            amount3 = 255.0F;
        }

        if (amount < 66.0F) {
            if (amount > 19.0F) {
                amount = (float)Math.log(amount - 10.0F) * 138.51773F - 305.0448F;
            } else {
                amount = 0.0F;
            }
        } else {
            amount = 255.0F;
        }

        amount3 = Math.min(255.0F, Math.max(amount3, 0.0F));
        amount2 = Math.min(255.0F, Math.max(amount2, 0.0F));
        amount = Math.min(255.0F, Math.max(amount, 0.0F));
        float amount5 = (float)Math.log(50.0F);
        float amount6 = (float)Math.log(40.0F);
        float amount7 = Math.min(255.0F, Math.max(255.0F, 0.0F));
        amount5 = Math.min(255.0F, Math.max(amount5 * 99.4708F - 161.11957F, 0.0F));
        amount6 = Math.min(255.0F, Math.max(amount6 * 138.51773F - 305.0448F, 0.0F));
        amount3 /= amount7;
        amount2 /= amount5;
        amount /= amount6;
        float[] values = this.m;
        values[0] = amount3;
        values[1] = 0.0F;
        values[2] = 0.0F;
        values[3] = 0.0F;
        values[4] = 0.0F;
        values[5] = 0.0F;
        values[6] = amount2;
        values[7] = 0.0F;
        values[8] = 0.0F;
        values[9] = 0.0F;
        values[10] = 0.0F;
        values[11] = 0.0F;
        values[12] = amount;
        values[13] = 0.0F;
        values[14] = 0.0F;
        values[15] = 0.0F;
        values[16] = 0.0F;
        values[17] = 0.0F;
        values[18] = 1.0F;
        values[19] = 0.0F;
    }

    public void updateMatrix(ImageView imageView) {
        this.mColorMatrix.reset();
        float mSaturation = this.mSaturation;
        boolean flag = true;
        boolean flag2;
        if (mSaturation != 1.0F) {
            this.saturation(mSaturation);
            this.mColorMatrix.set(this.m);
            flag2 = true;
        } else {
            flag2 = false;
        }

        mSaturation = this.mContrast;
        if (mSaturation != 1.0F) {
            this.mTmpColorMatrix.setScale(mSaturation, mSaturation, mSaturation, 1.0F);
            this.mColorMatrix.postConcat(this.mTmpColorMatrix);
            flag2 = true;
        }

        mSaturation = this.mWarmth;
        if (mSaturation != 1.0F) {
            this.warmth(mSaturation);
            this.mTmpColorMatrix.set(this.m);
            this.mColorMatrix.postConcat(this.mTmpColorMatrix);
            flag2 = flag;
        }

        mSaturation = this.mBrightness;
        if (mSaturation != 1.0F) {
            this.brightness(mSaturation);
            this.mTmpColorMatrix.set(this.m);
            this.mColorMatrix.postConcat(this.mTmpColorMatrix);
        } else if (!flag2) {
            imageView.clearColorFilter();
            return;
        }

        imageView.setColorFilter(new ColorMatrixColorFilter(this.mColorMatrix));
    }
}
