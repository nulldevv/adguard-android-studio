package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup.LayoutParams;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.animator;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size;

/** ExtendedFloatingActionButton.java */
class ExtendedFloatingActionButton$ChangeSizeStrategy extends BaseMotionStrategy {
    private final boolean extending;
    private final ExtendedFloatingActionButton$Size size;
    final ExtendedFloatingActionButton this$0;

    public ExtendedFloatingActionButton$ChangeSizeStrategy(ExtendedFloatingActionButton this$0, AnimatorTracker animatorTracker, ExtendedFloatingActionButton$Size size, boolean extending) {
        super(this$0, animatorTracker);
        this.this$0 = this$0;
        this.size = size;
        this.extending = extending;
    }

    public AnimatorSet createAnimator() {
        MotionSpec currentMotionSpec = this.getCurrentMotionSpec();
        if (currentMotionSpec.hasPropertyValues("width")) {
            PropertyValuesHolder[] propertyValues = currentMotionSpec.getPropertyValues("width");
            propertyValues[0].setFloatValues(new float[]{this.this$0.getWidth(), this.size.getWidth()});
            currentMotionSpec.setPropertyValues("width", propertyValues);
        }

        if (currentMotionSpec.hasPropertyValues("height")) {
            PropertyValuesHolder[] propertyValues2 = currentMotionSpec.getPropertyValues("height");
            propertyValues2[0].setFloatValues(new float[]{this.this$0.getHeight(), this.size.getHeight()});
            currentMotionSpec.setPropertyValues("height", propertyValues2);
        }

        if (currentMotionSpec.hasPropertyValues("paddingStart")) {
            PropertyValuesHolder[] propertyValues3 = currentMotionSpec.getPropertyValues("paddingStart");
            propertyValues3[0].setFloatValues(new float[]{ViewCompat.getPaddingStart(this.this$0), this.size.getPaddingStart()});
            currentMotionSpec.setPropertyValues("paddingStart", propertyValues3);
        }

        if (currentMotionSpec.hasPropertyValues("paddingEnd")) {
            PropertyValuesHolder[] propertyValues4 = currentMotionSpec.getPropertyValues("paddingEnd");
            propertyValues4[0].setFloatValues(new float[]{ViewCompat.getPaddingEnd(this.this$0), this.size.getPaddingEnd()});
            currentMotionSpec.setPropertyValues("paddingEnd", propertyValues4);
        }

        if (currentMotionSpec.hasPropertyValues("labelOpacity")) {
            PropertyValuesHolder[] propertyValues5 = currentMotionSpec.getPropertyValues("labelOpacity");
            boolean extending = this.extending;
            float amount = 1.0F;
            float amount2;
            if (extending) {
                amount2 = 0.0F;
            } else {
                amount2 = 1.0F;
            }

            if (!extending) {
                amount = 0.0F;
            }

            propertyValues5[0].setFloatValues(new float[]{amount2, amount});
            currentMotionSpec.setPropertyValues("labelOpacity", propertyValues5);
        }

        return super.createAnimator(currentMotionSpec);
    }

    public int getDefaultMotionSpecResource() {
        int number;
        if (this.extending) {
            number = animator.mtrl_extended_fab_change_size_expand_motion_spec;
        } else {
            number = animator.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        return number;
    }

    public void onAnimationEnd() {
        super.onAnimationEnd();
        ExtendedFloatingActionButton.access$602(this.this$0, false);
        this.this$0.setHorizontallyScrolling(false);
        LayoutParams layoutParams = this.this$0.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.size.getLayoutParams().width;
            layoutParams.height = this.size.getLayoutParams().height;
        }
    }

    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        ExtendedFloatingActionButton.access$502(this.this$0, this.extending);
        ExtendedFloatingActionButton.access$602(this.this$0, true);
        this.this$0.setHorizontallyScrolling(true);
    }

    public void onChange(ExtendedFloatingActionButton$OnChangedCallback onChangedCallback) {
        if (onChangedCallback != null) {
            if (this.extending) {
                onChangedCallback.onExtended(this.this$0);
            } else {
                onChangedCallback.onShrunken(this.this$0);
            }
        }
    }

    public void performNow() {
        ExtendedFloatingActionButton.access$502(this.this$0, this.extending);
        LayoutParams layoutParams = this.this$0.getLayoutParams();
        if (layoutParams != null) {
            if (!this.extending) {
                ExtendedFloatingActionButton.access$302(this.this$0, layoutParams.width);
                ExtendedFloatingActionButton.access$202(this.this$0, layoutParams.height);
            }

            layoutParams.width = this.size.getLayoutParams().width;
            layoutParams.height = this.size.getLayoutParams().height;
            ViewCompat.setPaddingRelative(
                this.this$0, this.size.getPaddingStart(), this.this$0.getPaddingTop(), this.size.getPaddingEnd(), this.this$0.getPaddingBottom()
            );
            this.this$0.requestLayout();
        }
    }

    public boolean shouldCancel() {
        boolean flag;
        if (this.extending != ExtendedFloatingActionButton.access$500(this.this$0)
            && this.this$0.getIcon() != null
            && !TextUtils.isEmpty(this.this$0.getText())) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }
}
