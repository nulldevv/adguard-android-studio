package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

public class SidePropagation extends VisibilityPropagation {
    private float mPropagationSpeed = 3.0F;
    private int mSide = 80;

    private int distance(View view, int number, int number2, int number3, int number4, int number5, int number6, int number7, int number8) {
        int number9;
        label34: {
            label33: {
                int mSide = this.mSide;
                if (mSide == 8388611) {
                    if (ViewCompat.getLayoutDirection(view) == 1) {
                        break label33;
                    }
                } else {
                    number9 = mSide;
                    if (mSide != 8388613) {
                        break label34;
                    }

                    if (ViewCompat.getLayoutDirection(view) != 1) {
                        break label33;
                    }
                }

                number9 = 3;
                break label34;
            }

            number9 = 5;
        }

        if (number9 != 3) {
            if (number9 != 5) {
                if (number9 != 48) {
                    if (number9 != 80) {
                        number = 0;
                    } else {
                        number = Math.abs(number3 - number) + (number2 - number6);
                    }
                } else {
                    number = Math.abs(number3 - number) + (number8 - number2);
                }
            } else {
                number = Math.abs(number4 - number2) + (number - number5);
            }
        } else {
            number = Math.abs(number4 - number2) + (number7 - number);
        }

        return number;
    }

    private int getMaxDistance(ViewGroup viewGroup) {
        int mSide = this.mSide;
        return mSide != 3 && mSide != 5 && mSide != 8388611 && mSide != 8388613 ? viewGroup.getHeight() : viewGroup.getWidth();
    }

    public long getStartDelay(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null && transitionValues2 == null) {
            return 0L;
        } else {
            Rect epicenter = transition.getEpicenter();
            byte octet;
            if (transitionValues2 != null && this.getViewVisibility(transitionValues) != 0) {
                transitionValues = transitionValues2;
                octet = 1;
            } else {
                octet = -1;
            }

            int viewX = this.getViewX(transitionValues);
            int viewY = this.getViewY(transitionValues);
            int[] indices = new int[2];
            viewGroup.getLocationOnScreen(indices);
            int number = indices[0] + Math.round(viewGroup.getTranslationX());
            int number2 = indices[1] + Math.round(viewGroup.getTranslationY());
            int number3 = number + viewGroup.getWidth();
            int number4 = number2 + viewGroup.getHeight();
            int number5;
            int number6;
            if (epicenter != null) {
                number5 = epicenter.centerX();
                int number7 = epicenter.centerY();
                number6 = number7;
            } else {
                int number8 = (number + number3) / 2;
                number6 = (number2 + number4) / 2;
                number5 = number8;
            }

            float amount = (float)this.distance(viewGroup, viewX, viewY, number5, number6, number, number2, number3, number4) / this.getMaxDistance(viewGroup);
            long duration = transition.getDuration();
            long number9 = duration;
            if (duration < 0L) {
                number9 = 300L;
            }

            return Math.round((float)(number9 * octet) / this.mPropagationSpeed * amount);
        }
    }

    public void setPropagationSpeed(float mPropagationSpeed) {
        if (mPropagationSpeed != 0.0F) {
            this.mPropagationSpeed = mPropagationSpeed;
        } else {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
    }

    public void setSide(int mSide) {
        this.mSide = mSide;
    }
}
