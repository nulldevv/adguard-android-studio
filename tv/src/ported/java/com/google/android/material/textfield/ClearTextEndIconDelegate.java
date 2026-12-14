package com.google.android.material.textfield;

/** ClearTextEndIconDelegate.java */
class ClearTextEndIconDelegate extends com.google.android.material.textfield.EndIconDelegate {
    private static final float ANIMATION_SCALE_FROM_VALUE = 0.8f;
    private static final int DEFAULT_ANIMATION_FADE_DURATION = 100;
    private static final int DEFAULT_ANIMATION_SCALE_DURATION = 150;
    private final int animationFadeDuration;
    private final android.animation.TimeInterpolator animationFadeInterpolator;
    private final int animationScaleDuration;
    private final android.animation.TimeInterpolator animationScaleInterpolator;
    private android.widget.EditText editText;
    private android.animation.AnimatorSet iconInAnim;
    private android.animation.ValueAnimator iconOutAnim;
    private final android.view.View.OnFocusChangeListener onFocusChangeListener;
    private final android.view.View.OnClickListener onIconClickListener;

    public ClearTextEndIconDelegate(com.google.android.material.textfield.EndCompoundLayout endCompoundLayout) {
        super(endCompoundLayout);
        com.google.android.material.textfield.a item = new com.google.android.material.textfield.a(this);
        this.onIconClickListener = item;
        com.google.android.material.textfield.b item2 = new com.google.android.material.textfield.b(this);
        this.onFocusChangeListener = item2;
        android.content.Context context = ((android.view.View) endCompoundLayout).getContext();
        int value = com.google.android.material.R.attr.motionDurationShort3;
        int value2 = com.google.android.material.motion.MotionUtils.resolveThemeDuration(context, value, 100);
        this.animationFadeDuration = value2;
        android.content.Context context2 = ((android.view.View) endCompoundLayout).getContext();
        int value3 = com.google.android.material.R.attr.motionDurationShort3;
        int value4 = com.google.android.material.motion.MotionUtils.resolveThemeDuration(context2, value3, 150);
        this.animationScaleDuration = value4;
        android.content.Context context3 = ((android.view.View) endCompoundLayout).getContext();
        int value5 = com.google.android.material.R.attr.motionEasingLinearInterpolator;
        android.animation.TimeInterpolator timeInterpolator = com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        android.animation.TimeInterpolator timeInterpolator2 = com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(context3, value5, timeInterpolator);
        this.animationFadeInterpolator = timeInterpolator2;
        android.content.Context context4 = ((android.view.View) endCompoundLayout).getContext();
        int value6 = com.google.android.material.R.attr.motionEasingEmphasizedInterpolator;
        android.animation.TimeInterpolator timeInterpolator3 = com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
        android.animation.TimeInterpolator timeInterpolator4 = com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(context4, value6, timeInterpolator3);
        this.animationScaleInterpolator = timeInterpolator4;
    }

    public static void a(com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate, android.view.View view) {
        clearTextEndIconDelegate.lambda$new$0(view);
    }

    private void animateIcon(boolean flag) {
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = this.endLayout;
        boolean flag2 = endCompoundLayout.isEndIconVisible();
        if (flag2 != flag) {
            if (!flag) {
                if (flag) {
                    return;
                }
                android.animation.AnimatorSet animatorSet = this.iconInAnim;
                animatorSet.cancel();
                android.animation.ValueAnimator valueAnimator = this.iconOutAnim;
                valueAnimator.start();
                if (0 == 0) {
                    return;
                }
                android.animation.ValueAnimator valueAnimator2 = this.iconOutAnim;
                valueAnimator2.end();
                return;
            }
            android.animation.AnimatorSet animatorSet2 = this.iconInAnim;
            boolean flag3 = animatorSet2.isRunning();
            if (flag3) {
                if (flag) {
                    return;
                }
                android.animation.AnimatorSet animatorSet3 = this.iconInAnim;
                animatorSet3.cancel();
                android.animation.ValueAnimator valueAnimator3 = this.iconOutAnim;
                valueAnimator3.start();
                if (0 == 0) {
                    return;
                }
                android.animation.ValueAnimator valueAnimator4 = this.iconOutAnim;
                valueAnimator4.end();
                return;
            }
            android.animation.ValueAnimator valueAnimator5 = this.iconOutAnim;
            valueAnimator5.cancel();
            android.animation.AnimatorSet animatorSet4 = this.iconInAnim;
            animatorSet4.start();
            if (0 == 0) {
                return;
            }
            android.animation.AnimatorSet animatorSet5 = this.iconInAnim;
            animatorSet5.end();
            return;
        }
        if (!flag) {
            if (flag) {
                return;
            }
            android.animation.AnimatorSet animatorSet6 = this.iconInAnim;
            animatorSet6.cancel();
            android.animation.ValueAnimator valueAnimator6 = this.iconOutAnim;
            valueAnimator6.start();
            if (1 == 0) {
                return;
            }
            android.animation.ValueAnimator valueAnimator7 = this.iconOutAnim;
            valueAnimator7.end();
            return;
        }
        android.animation.AnimatorSet animatorSet7 = this.iconInAnim;
        boolean flag4 = animatorSet7.isRunning();
        if (flag4) {
            if (flag) {
                return;
            }
            android.animation.AnimatorSet animatorSet8 = this.iconInAnim;
            animatorSet8.cancel();
            android.animation.ValueAnimator valueAnimator8 = this.iconOutAnim;
            valueAnimator8.start();
            if (1 == 0) {
                return;
            }
            android.animation.ValueAnimator valueAnimator9 = this.iconOutAnim;
            valueAnimator9.end();
            return;
        }
        android.animation.ValueAnimator valueAnimator10 = this.iconOutAnim;
        valueAnimator10.cancel();
        android.animation.AnimatorSet animatorSet9 = this.iconInAnim;
        animatorSet9.start();
        if (1 == 0) {
            return;
        }
        android.animation.AnimatorSet animatorSet10 = this.iconInAnim;
        animatorSet10.end();
    }

    public static void b(com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate, android.view.View view, boolean flag) {
        clearTextEndIconDelegate.lambda$new$1(view, flag);
    }

    public static void c(com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate, android.animation.ValueAnimator valueAnimator) {
        clearTextEndIconDelegate.lambda$getAlphaAnimator$3(valueAnimator);
    }

    public static void d(com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate, android.animation.ValueAnimator valueAnimator) {
        clearTextEndIconDelegate.lambda$getScaleAnimator$4(valueAnimator);
    }

    public static void e(com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate) {
        clearTextEndIconDelegate.lambda$tearDown$2();
    }

    private android.animation.ValueAnimator getAlphaAnimator(float[] array) {
        android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
        android.animation.TimeInterpolator timeInterpolator = this.animationFadeInterpolator;
        valueAnimator.setInterpolator(timeInterpolator);
        int value = this.animationFadeDuration;
        long value2 = (long) value;
        valueAnimator.setDuration(value2);
        com.google.android.material.textfield.c item = new com.google.android.material.textfield.c(this);
        valueAnimator.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item);
        return valueAnimator;
    }

    private android.animation.ValueAnimator getScaleAnimator() {
        float[] array = new float[2];
        array[0] = 0.800000011920929f;
        array[1] = 1.0f;
        android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
        android.animation.TimeInterpolator timeInterpolator = this.animationScaleInterpolator;
        valueAnimator.setInterpolator(timeInterpolator);
        int value = this.animationScaleDuration;
        long value2 = (long) value;
        valueAnimator.setDuration(value2);
        com.google.android.material.textfield.e item = new com.google.android.material.textfield.e(this);
        valueAnimator.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item);
        return valueAnimator;
    }

    private void initAnimators() {
        android.animation.ValueAnimator valueAnimator = this.getScaleAnimator();
        float[] array = new float[2];
        array[0] = 0.0f;
        array[1] = 1.0f;
        android.animation.ValueAnimator valueAnimator2 = this.getAlphaAnimator(array);
        android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
        this.iconInAnim = animatorSet;
        android.animation.Animator[] array2 = new android.animation.Animator[2];
        array2[0] = valueAnimator;
        array2[1] = valueAnimator2;
        animatorSet.playTogether(array2);
        android.animation.AnimatorSet animatorSet2 = this.iconInAnim;
        com.google.android.material.textfield.ClearTextEndIconDelegate$1 item = new com.google.android.material.textfield.ClearTextEndIconDelegate$1(this);
        ((android.animation.Animator) animatorSet2).addListener((android.animation.Animator.AnimatorListener) item);
        float[] array3 = new float[2];
        array3[0] = 1.0f;
        array3[1] = 0.0f;
        android.animation.ValueAnimator valueAnimator3 = this.getAlphaAnimator(array3);
        this.iconOutAnim = valueAnimator3;
        com.google.android.material.textfield.ClearTextEndIconDelegate$2 item2 = new com.google.android.material.textfield.ClearTextEndIconDelegate$2(this);
        ((android.animation.Animator) valueAnimator3).addListener((android.animation.Animator.AnimatorListener) item2);
    }

    private void lambda$getAlphaAnimator$3(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        com.google.android.material.internal.CheckableImageButton checkableImageButton = this.endIconView;
        ((android.view.View) checkableImageButton).setAlpha(value);
    }

    private void lambda$getScaleAnimator$4(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        com.google.android.material.internal.CheckableImageButton checkableImageButton = this.endIconView;
        ((android.view.View) checkableImageButton).setScaleX(value);
        com.google.android.material.internal.CheckableImageButton checkableImageButton2 = this.endIconView;
        ((android.view.View) checkableImageButton2).setScaleY(value);
    }

    private void lambda$new$0(android.view.View view) {
        android.widget.EditText editText2 = this.editText;
        if (editText2 != null) {
            android.text.Editable editable = editText2.getText();
            if (editable == null) {
                this.refreshIconState();
                return;
            }
            editable.clear();
            this.refreshIconState();
            return;
        }
    }

    private void lambda$new$1(android.view.View view, boolean flag) {
        boolean flag2 = this.shouldBeVisible();
        this.animateIcon(flag2);
    }

    private void lambda$tearDown$2() {
        this.animateIcon(true);
    }

    private boolean shouldBeVisible() {
        android.widget.EditText editText2 = this.editText;
        if (editText2 == null) {
            return false;
        }
        boolean flag = ((android.view.View) editText2).hasFocus();
        if (flag) {
            android.widget.EditText editText3 = this.editText;
            android.text.Editable editable = editText3.getText();
            int value = ((CharSequence) editable).length();
            if (value <= 0) {
                return false;
            }
            return true;
        }
        com.google.android.material.internal.CheckableImageButton checkableImageButton = this.endIconView;
        boolean flag2 = ((android.view.View) checkableImageButton).hasFocus();
        if (!flag2) {
            return false;
        }
        android.widget.EditText editText4 = this.editText;
        android.text.Editable editable2 = editText4.getText();
        int value2 = ((CharSequence) editable2).length();
        if (value2 <= 0) {
            return false;
        }
        return true;
    }

    public void afterEditTextChanged(android.text.Editable editable) {
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = this.endLayout;
        CharSequence charSequence = endCompoundLayout.getSuffixText();
        if (charSequence == null) {
            boolean flag = this.shouldBeVisible();
            this.animateIcon(flag);
            return;
        }
    }

    public int getIconContentDescriptionResId() {
        return com.google.android.material.R.string.clear_text_end_icon_content_description;
    }

    public int getIconDrawableResId() {
        return com.google.android.material.R.drawable.mtrl_ic_cancel;
    }

    public android.view.View.OnFocusChangeListener getOnEditTextFocusChangeListener() {
        return this.onFocusChangeListener;
    }

    public android.view.View.OnClickListener getOnIconClickListener() {
        return this.onIconClickListener;
    }

    public android.view.View.OnFocusChangeListener getOnIconViewFocusChangeListener() {
        return this.onFocusChangeListener;
    }

    public void onEditTextAttached(android.widget.EditText editText) {
        this.editText = editText;
        com.google.android.material.textfield.TextInputLayout textInputLayout2 = this.textInputLayout;
        boolean flag = this.shouldBeVisible();
        textInputLayout2.setEndIconVisible(flag);
    }

    public void onSuffixVisibilityChanged(boolean flag) {
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = this.endLayout;
        CharSequence charSequence = endCompoundLayout.getSuffixText();
        if (charSequence != null) {
            this.animateIcon(flag);
            return;
        }
    }

    public void setUp() {
        this.initAnimators();
    }

    public void tearDown() {
        android.widget.EditText editText2 = this.editText;
        if (editText2 == null) {
            return;
        }
        com.google.android.material.textfield.d item = new com.google.android.material.textfield.d(this);
        ((android.view.View) editText2).post((Runnable) item);
    }
}
