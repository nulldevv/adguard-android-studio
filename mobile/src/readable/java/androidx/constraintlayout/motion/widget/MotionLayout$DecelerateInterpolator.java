package androidx.constraintlayout.motion.widget;

/** MotionLayout.java */
class MotionLayout$DecelerateInterpolator extends MotionInterpolator {
    float currentP;
    float initalV;
    float maxA;
    final MotionLayout this$0;

    public MotionLayout$DecelerateInterpolator(MotionLayout this$0) {
        this.this$0 = this$0;
        this.initalV = 0.0F;
        this.currentP = 0.0F;
    }

    public void config(float initalV, float currentP, float maxA) {
        this.initalV = initalV;
        this.currentP = currentP;
        this.maxA = maxA;
    }

    public float getInterpolation(float amount) {
        float initalV = this.initalV;
        float currentP;
        if (initalV > 0.0F) {
            float maxA = this.maxA;
            currentP = amount;
            if (initalV / maxA < amount) {
                currentP = initalV / maxA;
            }

            this.this$0.mLastVelocity = initalV - maxA * currentP;
            amount = initalV * currentP - maxA * currentP * currentP / 2.0F;
            currentP = this.currentP;
        } else {
            float amount2 = -initalV;
            float maxA2 = this.maxA;
            currentP = amount;
            if (amount2 / maxA2 < amount) {
                currentP = -initalV / maxA2;
            }

            this.this$0.mLastVelocity = maxA2 * currentP + initalV;
            amount = initalV * currentP + maxA2 * currentP * currentP / 2.0F;
            currentP = this.currentP;
        }

        return amount + currentP;
    }

    public float getVelocity() {
        return this.this$0.mLastVelocity;
    }
}
