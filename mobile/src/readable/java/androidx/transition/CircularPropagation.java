package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

public class CircularPropagation extends VisibilityPropagation {
    private float mPropagationSpeed = 3.0F;

    private static float distance(float amount, float amount2, float amount3, float amount4) {
        amount = amount3 - amount;
        amount2 = amount4 - amount2;
        return (float)Math.sqrt(amount * amount + amount2 * amount2);
    }

    public long getStartDelay(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null && transitionValues2 == null) {
            return 0L;
        } else {
            byte octet;
            if (transitionValues2 != null && this.getViewVisibility(transitionValues) != 0) {
                transitionValues = transitionValues2;
                octet = 1;
            } else {
                octet = -1;
            }

            int viewX = this.getViewX(transitionValues);
            int viewY = this.getViewY(transitionValues);
            Rect epicenter = transition.getEpicenter();
            int number;
            int number2;
            if (epicenter != null) {
                number2 = epicenter.centerX();
                number = epicenter.centerY();
            } else {
                int[] indices = new int[2];
                viewGroup.getLocationOnScreen(indices);
                number2 = Math.round(indices[0] + viewGroup.getWidth() / 2 + viewGroup.getTranslationX());
                number = Math.round(indices[1] + viewGroup.getHeight() / 2 + viewGroup.getTranslationY());
            }

            float amount = distance(viewX, viewY, number2, number) / distance(0.0F, 0.0F, viewGroup.getWidth(), viewGroup.getHeight());
            long duration = transition.getDuration();
            long number3 = duration;
            if (duration < 0L) {
                number3 = 300L;
            }

            return Math.round((float)(number3 * octet) / this.mPropagationSpeed * amount);
        }
    }

    public void setPropagationSpeed(float mPropagationSpeed) {
        if (mPropagationSpeed != 0.0F) {
            this.mPropagationSpeed = mPropagationSpeed;
        } else {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
    }
}
