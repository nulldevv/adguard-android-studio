package lowered.com.google.android.material.textfield;

/** IndicatorViewController.java (com.google.android.material.textfield.IndicatorViewController) */
public final class IndicatorViewController {
    public static final int CAPTION_STATE_ERROR = 1;
    public static final int CAPTION_STATE_HELPER_TEXT = 2;
    public static final int CAPTION_STATE_NONE = 0;
    public static final int COUNTER_INDEX = 2;
    public static final int DEFAULT_CAPTION_FADE_ANIMATION_DURATION = 167;
    public static final int DEFAULT_CAPTION_TRANSLATION_Y_ANIMATION_DURATION = 217;
    public static final int ERROR_INDEX = 0;
    public static final int HELPER_INDEX = 1;
    /** Landroid/animation/Animator; */
    public Object captionAnimator;
    /** Landroid/widget/FrameLayout; */
    public Object captionArea;
    public int captionDisplayed;
    public int captionFadeInAnimationDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object captionFadeInAnimationInterpolator;
    public int captionFadeOutAnimationDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object captionFadeOutAnimationInterpolator;
    public int captionToShow;
    public int captionTranslationYAnimationDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object captionTranslationYAnimationInterpolator;
    public float captionTranslationYPx;
    /** Landroid/content/Context; */
    public Object context;
    public boolean errorEnabled;
    /** Ljava/lang/CharSequence; */
    public Object errorText;
    public int errorTextAppearance;
    /** Landroid/widget/TextView; */
    public Object errorView;
    public int errorViewAccessibilityLiveRegion;
    /** Ljava/lang/CharSequence; */
    public Object errorViewContentDescription;
    /** Landroid/content/res/ColorStateList; */
    public Object errorViewTextColor;
    /** Ljava/lang/CharSequence; */
    public Object helperText;
    public boolean helperTextEnabled;
    public int helperTextTextAppearance;
    /** Landroid/widget/TextView; */
    public Object helperTextView;
    /** Landroid/content/res/ColorStateList; */
    public Object helperTextViewTextColor;
    /** Landroid/widget/LinearLayout; */
    public Object indicatorArea;
    public int indicatorsAdded;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object textInputView;
    /** Landroid/graphics/Typeface; */
    public Object typeface;

    /** <init>(Lcom/google/android/material/textfield/TextInputLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.com.google.android.material.textfield.IndicatorViewController) self).context = o0;
        ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView = arg1;
        arg1 = ((api.android.content.Context) o0).getResources();
        i1 = api.com.google.android.material.R$dimen.design_textinput_caption_translate_y;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i1);
        iA1 = Float.floatToRawIntBits((float) iA1);
        ((api.com.google.android.material.textfield.IndicatorViewController) self).captionTranslationYPx = Float.intBitsToFloat(iA1);
        iA1 = api.com.google.android.material.R$attr.motionDurationShort4;
        i1 = 217;
        iA1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, iA1, i1);
        ((api.com.google.android.material.textfield.IndicatorViewController) self).captionTranslationYAnimationDuration = iA1;
        iA1 = api.com.google.android.material.R$attr.motionDurationMedium4;
        i1 = 167;
        iA1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, iA1, i1);
        ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeInAnimationDuration = iA1;
        iA1 = api.com.google.android.material.R$attr.motionDurationShort4;
        iA1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, iA1, i1);
        ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeOutAnimationDuration = iA1;
        iA1 = api.com.google.android.material.R$attr.motionEasingEmphasizedDecelerateInterpolator;
        o1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
        arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, iA1, o1);
        ((api.com.google.android.material.textfield.IndicatorViewController) self).captionTranslationYAnimationInterpolator = arg1;
        iA1 = api.com.google.android.material.R$attr.motionEasingEmphasizedDecelerateInterpolator;
        o1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, iA1, o1);
        ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeInAnimationInterpolator = arg1;
        iA1 = api.com.google.android.material.R$attr.motionEasingLinearInterpolator;
        arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, iA1, o1);
        ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeOutAnimationInterpolator = arg1;
        return;
    }

    /** access$002(Lcom/google/android/material/textfield/IndicatorViewController;I)I */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.textfield.IndicatorViewController) arg1).captionDisplayed = arg2;
        return arg2;
    }

    /** access$102(Lcom/google/android/material/textfield/IndicatorViewController;Landroid/animation/Animator;)Landroid/animation/Animator; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.textfield.IndicatorViewController) arg1).captionAnimator = arg2;
        return arg2;
    }

    /** access$200(Lcom/google/android/material/textfield/IndicatorViewController;)Landroid/widget/TextView; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.IndicatorViewController) arg1).errorView;
        return arg1;
    }

    /** access$300(Lcom/google/android/material/textfield/IndicatorViewController;)Lcom/google/android/material/textfield/TextInputLayout; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.IndicatorViewController) arg1).textInputView;
        return arg1;
    }

    /** canAdjustIndicatorPadding()Z */
    public static int canAdjustIndicatorPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getEditText();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** createCaptionAnimators(Ljava/util/List;ZLandroid/widget/TextView;III)V */
    public static void createCaptionAnimators(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA3 = 0;
        long l0 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 14; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    if (arg4 == arg6) { block = 5; continue; }
                case 4:
                    if (arg4 != arg5) { block = 14; continue; }
                case 5:
                    if (arg6 != arg4) { block = 7; continue; }
                case 6:
                    arg2 = 1;
                    block = 8; continue;
                case 7:
                    arg2 = 0;
                    oA2 = null;
                case 8:
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).createCaptionOpacityAnimator(arg3, arg2);
                    if (arg4 != arg6) { block = 11; continue; }
                case 9:
                    if (arg5 == 0) { block = 11; continue; }
                case 10:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeOutAnimationDuration;
                    l0 = (long) i0;
                    ((api.android.animation.Animator) oA2).setStartDelay(l0);
                case 11:
                    ((api.java.util.List) arg1).add(oA2);
                    if (arg6 != arg4) { block = 14; continue; }
                case 12:
                    if (arg5 == 0) { block = 14; continue; }
                case 13:
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).createCaptionTranslationYAnimator(arg3);
                    iA3 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeOutAnimationDuration;
                    lA3 = (long) iA3;
                    ((api.android.animation.Animator) oA2).setStartDelay(lA3);
                    ((api.java.util.List) arg1).add(oA2);
                case 14:
                    return;
            }
        }
    }

    /** createCaptionOpacityAnimator(Landroid/widget/TextView;Z)Landroid/animation/ObjectAnimator; */
    public static Object createCaptionOpacityAnimator(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.android.view.View.ALPHA;
                    i2 = 1;
                    o2 = new float[i2];
                    i3 = 0;
                    o3 = null;
                    ((float[]) o2)[i3] = Float.intBitsToFloat(i0);
                    arg1 = api.android.animation.ObjectAnimator.ofFloat(arg1, o1, o2);
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeInAnimationDuration;
                case 5:
                    l0 = (long) i0;
                    block = 7; continue;
                case 6:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeOutAnimationDuration;
                    block = 5; continue;
                case 7:
                    ((api.android.animation.ObjectAnimator) arg1).setDuration(l0);
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeInAnimationInterpolator;
                    block = 10; continue;
                case 9:
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionFadeOutAnimationInterpolator;
                case 10:
                    ((api.android.animation.Animator) arg1).setInterpolator(oA2);
                    return arg1;
            }
        }
    }

    /** createCaptionTranslationYAnimator(Landroid/widget/TextView;)Landroid/animation/ObjectAnimator; */
    public static Object createCaptionTranslationYAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        o0 = api.android.view.View.TRANSLATION_Y;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.textfield.IndicatorViewController) self).captionTranslationYPx);
        i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
        i2 = 2;
        o2 = new float[i2];
        i3 = 0;
        o3 = null;
        ((float[]) o2)[i3] = Float.intBitsToFloat(i1);
        i1 = 0;
        o1 = null;
        i3 = 1;
        ((float[]) o2)[i3] = Float.intBitsToFloat(i1);
        arg1 = api.android.animation.ObjectAnimator.ofFloat(arg1, o0, o2);
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionTranslationYAnimationDuration;
        l0 = (long) i0;
        ((api.android.animation.ObjectAnimator) arg1).setDuration(l0);
        o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionTranslationYAnimationInterpolator;
        ((api.android.animation.Animator) arg1).setInterpolator(o0);
        return arg1;
    }

    /** getCaptionViewFromDisplayState(I)Landroid/widget/TextView; */
    public static Object getCaptionViewFromDisplayState(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 3:
                    oA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    return oA1;
                case 4:
                    oA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    return oA1;
            }
        }
    }

    /** getIndicatorPadding(ZII)I */
    public static int getIndicatorPadding(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).context;
                    oA1 = ((api.android.content.Context) oA1).getResources();
                    arg3 = ((api.android.content.res.Resources) oA1).getDimensionPixelSize(arg2);
                case 2:
                    return arg3;
            }
        }
    }

    /** isCaptionStateError(I)Z */
    public static int isCaptionStateError(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    if (oA1 == null) { block = 4; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorText;
                    arg1 = api.android.text.TextUtils.isEmpty(oA1);
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** isCaptionStateHelperText(I)Z */
    public static int isCaptionStateHelperText(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    if (oA1 == null) { block = 4; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperText;
                    arg1 = api.android.text.TextUtils.isEmpty(oA1);
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** setCaptionViewVisibilities(II)V */
    public static void setCaptionViewVisibilities(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).getCaptionViewFromDisplayState(arg2);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    i1 = 0x3f800000;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                case 5:
                    if (arg1 == 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).getCaptionViewFromDisplayState(arg1);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i1 = 4;
                    ((api.android.view.View) o0).setVisibility(i1);
                    i1 = 1;
                    if (arg1 != i1) { block = 9; continue; }
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.widget.TextView) o0).setText(oA1);
                case 9:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed = arg2;
                    return;
            }
        }
    }

    /** setTextViewTypeface(Landroid/widget/TextView;Landroid/graphics/Typeface;)V */
    public static void setTextViewTypeface(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) arg1).setTypeface(arg2);
                case 2:
                    return;
            }
        }
    }

    /** setViewGroupGoneIfEmpty(Landroid/view/ViewGroup;I)V */
    public static void setViewGroupGoneIfEmpty(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = 8;
                    ((api.android.view.View) arg1).setVisibility(arg2);
                case 2:
                    return;
            }
        }
    }

    /** shouldAnimateCaptionView(Landroid/widget/TextView;Ljava/lang/CharSequence;)Z */
    public static int shouldAnimateCaptionView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    i0 = ((api.android.view.View) o0).isEnabled();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow;
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.widget.TextView) arg1).getText();
                    iA1 = api.android.text.TextUtils.$equals(arg1, arg2);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** updateCaptionViewsVisibility(IIZ)V */
    public static void updateCaptionViewsVisibility(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    i8 = arg2;
                    i9 = arg1;
                    i10 = arg3;
                    if (i9 != i8) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (i10 == 0) { block = 4; continue; }
                case 3:
                    o11 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o11).$init();
                    ((api.com.google.android.material.textfield.IndicatorViewController) o7).captionAnimator = o11;
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    i2 = ((api.com.google.android.material.textfield.IndicatorViewController) o7).helperTextEnabled;
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) o7).helperTextView;
                    i4 = 2;
                    o0 = self;
                    o1 = o12;
                    i5 = arg1;
                    i6 = arg2;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o0).createCaptionAnimators(o1, i2, o3, i4, i5, i6);
                    i2 = ((api.com.google.android.material.textfield.IndicatorViewController) o7).errorEnabled;
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) o7).errorView;
                    i4 = 1;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o0).createCaptionAnimators(o1, i2, o3, i4, i5, i6);
                    api.com.google.android.material.animation.AnimatorSetCompat.playTogether(o11, o12);
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) self).getCaptionViewFromDisplayState(arg1);
                    o5 = ((api.com.google.android.material.textfield.IndicatorViewController) self).getCaptionViewFromDisplayState(arg2);
                    o6 = api.com.google.android.material.textfield.IndicatorViewController$1.$allocate();
                    o0 = o6;
                    o1 = self;
                    i2 = arg2;
                    i4 = arg1;
                    ((api.com.google.android.material.textfield.IndicatorViewController$1) o0).$init(o1, i2, o3, i4, o5);
                    ((api.android.animation.Animator) o11).addListener(o6);
                    ((api.android.animation.AnimatorSet) o11).start();
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setCaptionViewVisibilities(arg1, arg2);
                case 5:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) o7).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateEditTextBackground();
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) o7).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateLabelState(i10);
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) o7).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateTextInputBoxState();
                    return;
            }
        }
    }

    /** addIndicator(Landroid/widget/TextView;I)V */
    public static void addIndicator(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    i1 = -2;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionArea;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = api.android.widget.LinearLayout.$allocate();
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) self).context;
                    ((api.android.widget.LinearLayout) o0).$init(o3);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea = o0;
                    ((api.android.widget.LinearLayout) o0).setOrientation(i2);
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    i4 = -1;
                    ((api.android.view.ViewGroup) o0).addView(o3, i4, i1);
                    o0 = api.android.widget.FrameLayout.$allocate();
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) self).context;
                    ((api.android.widget.FrameLayout) o0).$init(o3);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).captionArea = o0;
                    o0 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i3 = 0x3f800000;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).$init(i2, i1, Float.intBitsToFloat(i3));
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    o4 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionArea;
                    ((api.android.view.ViewGroup) o3).addView(o4, o0);
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getEditText();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).adjustIndicatorPadding();
                case 4:
                    arg2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).isCaptionView(arg2);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionArea;
                    ((api.android.view.View) oA2).setVisibility(i2);
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionArea;
                    ((api.android.view.ViewGroup) oA2).addView(arg1);
                    block = 7; continue;
                case 6:
                    oA2 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    ((api.android.widget.LinearLayout$LayoutParams) oA2).$init(i1, i1);
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    ((api.android.view.ViewGroup) o0).addView(arg1, oA2);
                case 7:
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    ((api.android.view.View) arg1).setVisibility(i2);
                    iA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorsAdded;
                    iA1 = iA1 + 1;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorsAdded = iA1;
                    return;
            }
        }
    }

    /** adjustIndicatorPadding()V */
    public static void adjustIndicatorPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).canAdjustIndicatorPadding();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getEditText();
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).context;
                    i1 = api.com.google.android.material.resources.MaterialResources.isFontScaleAtLeast1_3(o1);
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    i3 = api.com.google.android.material.R$dimen.material_helper_text_font_1_3_padding_horizontal;
                    i4 = api.androidx.core.view.ViewCompat.getPaddingStart(o0);
                    i3 = ((api.com.google.android.material.textfield.IndicatorViewController) self).getIndicatorPadding(i1, i3, i4);
                    i4 = api.com.google.android.material.R$dimen.material_helper_text_font_1_3_padding_top;
                    o5 = ((api.com.google.android.material.textfield.IndicatorViewController) self).context;
                    o5 = ((api.android.content.Context) o5).getResources();
                    i6 = api.com.google.android.material.R$dimen.material_helper_text_default_padding_top;
                    i5 = ((api.android.content.res.Resources) o5).getDimensionPixelSize(i6);
                    i4 = ((api.com.google.android.material.textfield.IndicatorViewController) self).getIndicatorPadding(i1, i4, i5);
                    i5 = api.com.google.android.material.R$dimen.material_helper_text_font_1_3_padding_horizontal;
                    i0 = api.androidx.core.view.ViewCompat.getPaddingEnd(o0);
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).getIndicatorPadding(i1, i5, i0);
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.view.ViewCompat.setPaddingRelative(o2, i3, i4, i0, i1);
                case 2:
                    return;
            }
        }
    }

    /** cancelCaptionAnimator()V */
    public static void cancelCaptionAnimator(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.Animator) o0).cancel();
                case 2:
                    return;
            }
        }
    }

    /** errorIsDisplayed()Z */
    public static int errorIsDisplayed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).isCaptionStateError(i0);
        return i0;
    }

    /** errorShouldBeShown()Z */
    public static int errorShouldBeShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).isCaptionStateError(i0);
        return i0;
    }

    /** getErrorAccessibilityLiveRegion()I */
    public static int getErrorAccessibilityLiveRegion(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewAccessibilityLiveRegion;
        return i0;
    }

    /** getErrorContentDescription()Ljava/lang/CharSequence; */
    public static Object getErrorContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewContentDescription;
        return o0;
    }

    /** getErrorText()Ljava/lang/CharSequence; */
    public static Object getErrorText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorText;
        return o0;
    }

    /** getErrorViewCurrentTextColor()I */
    public static int getErrorViewCurrentTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) o0).getCurrentTextColor();
                    block = 3; continue;
                case 2:
                    i0 = -1;
                case 3:
                    return i0;
            }
        }
    }

    /** getErrorViewTextColors()Landroid/content/res/ColorStateList; */
    public static Object getErrorViewTextColors(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) o0).getTextColors();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getHelperText()Ljava/lang/CharSequence; */
    public static Object getHelperText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperText;
        return o0;
    }

    /** getHelperTextView()Landroid/view/View; */
    public static Object getHelperTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
        return o0;
    }

    /** getHelperTextViewColors()Landroid/content/res/ColorStateList; */
    public static Object getHelperTextViewColors(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) o0).getTextColors();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getHelperTextViewCurrentTextColor()I */
    public static int getHelperTextViewCurrentTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) o0).getCurrentTextColor();
                    block = 3; continue;
                case 2:
                    i0 = -1;
                case 3:
                    return i0;
            }
        }
    }

    /** helperTextIsDisplayed()Z */
    public static int helperTextIsDisplayed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).isCaptionStateHelperText(i0);
        return i0;
    }

    /** helperTextShouldBeShown()Z */
    public static int helperTextShouldBeShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).isCaptionStateHelperText(i0);
        return i0;
    }

    /** hideError()V */
    public static void hideError(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorText = o0;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).cancelCaptionAnimator();
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperText;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 2;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow = i0;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow = i0;
                case 5:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow;
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    o3 = "";
                    i2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).shouldAnimateCaptionView(o2, o3);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).updateCaptionViewsVisibility(i0, i1, i2);
                    return;
            }
        }
    }

    /** hideHelperText()V */
    public static void hideHelperText(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).cancelCaptionAnimator();
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow = i1;
                case 2:
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow;
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    o3 = "";
                    i2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).shouldAnimateCaptionView(o2, o3);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).updateCaptionViewsVisibility(i0, i1, i2);
                    return;
            }
        }
    }

    /** isCaptionView(I)Z */
    public static int isCaptionView(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isErrorEnabled()Z */
    public static int isErrorEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorEnabled;
        return i0;
    }

    /** isHelperTextEnabled()Z */
    public static int isHelperTextEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextEnabled;
        return i0;
    }

    /** removeIndicator(Landroid/widget/TextView;I)V */
    public static void removeIndicator(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).isCaptionView(arg2);
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionArea;
                    if (oA2 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) oA2).removeView(arg1);
                    block = 6; continue;
                case 5:
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    ((api.android.view.ViewGroup) oA2).removeView(arg1);
                case 6:
                    iA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorsAdded;
                    iA1 = iA1 + -1;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorsAdded = iA1;
                    oA2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).indicatorArea;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setViewGroupGoneIfEmpty(oA2, iA1);
                    return;
            }
        }
    }

    /** setErrorAccessibilityLiveRegion(I)V */
    public static void setErrorAccessibilityLiveRegion(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewAccessibilityLiveRegion = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.setAccessibilityLiveRegion(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setErrorContentDescription(Ljava/lang/CharSequence;)V */
    public static void setErrorContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewContentDescription = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setErrorEnabled(Z)V */
    public static void setErrorEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorEnabled;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).cancelCaptionAnimator();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    o1 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).context;
                    ((api.androidx.appcompat.widget.AppCompatTextView) o1).$init(o2);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView = o1;
                    i2 = api.com.google.android.material.R$id.textinput_error;
                    ((api.android.view.View) o1).setId(i2);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    i2 = 5;
                    ((api.android.view.View) o1).setTextAlignment(i2);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).typeface;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    ((api.android.widget.TextView) o2).setTypeface(o1);
                case 5:
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorTextAppearance;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setErrorTextAppearance(i1);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewTextColor;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setErrorViewTextColor(o1);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewContentDescription;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setErrorContentDescription(o1);
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewAccessibilityLiveRegion;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setErrorAccessibilityLiveRegion(i1);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    i2 = 4;
                    ((api.android.view.View) o1).setVisibility(i2);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).addIndicator(o1, i0);
                    block = 7; continue;
                case 6:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).hideError();
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).removeIndicator(o1, i0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView = o0;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateEditTextBackground();
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateTextInputBoxState();
                case 7:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorEnabled = arg1;
                    return;
            }
        }
    }

    /** setErrorTextAppearance(I)V */
    public static void setErrorTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorTextAppearance = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o1).setTextAppearanceCompatWithErrorFallback(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setErrorViewTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setErrorViewTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorViewTextColor = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o0).setTextColor(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setHelperTextAppearance(I)V */
    public static void setHelperTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextTextAppearance = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHelperTextEnabled(Z)V */
    public static void setHelperTextEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextEnabled;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).cancelCaptionAnimator();
                    i0 = 1;
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    o1 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).context;
                    ((api.androidx.appcompat.widget.AppCompatTextView) o1).$init(o2);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView = o1;
                    i2 = api.com.google.android.material.R$id.textinput_helper_text;
                    ((api.android.view.View) o1).setId(i2);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    i2 = 5;
                    ((api.android.view.View) o1).setTextAlignment(i2);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).typeface;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    ((api.android.widget.TextView) o2).setTypeface(o1);
                case 5:
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    i2 = 4;
                    ((api.android.view.View) o1).setVisibility(i2);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    api.androidx.core.view.ViewCompat.setAccessibilityLiveRegion(o1, i0);
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextTextAppearance;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setHelperTextAppearance(i1);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextViewTextColor;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setHelperTextViewTextColor(o1);
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).addIndicator(o1, i0);
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    o1 = api.com.google.android.material.textfield.IndicatorViewController$2.$allocate();
                    ((api.com.google.android.material.textfield.IndicatorViewController$2) o1).$init(self);
                    ((api.android.view.View) o0).setAccessibilityDelegate(o1);
                    block = 7; continue;
                case 6:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).hideHelperText();
                    o1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).removeIndicator(o1, i0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView = o0;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateEditTextBackground();
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).textInputView;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateTextInputBoxState();
                case 7:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextEnabled = arg1;
                    return;
            }
        }
    }

    /** setHelperTextViewTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setHelperTextViewTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextViewTextColor = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o0).setTextColor(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setTypefaces(Landroid/graphics/Typeface;)V */
    public static void setTypefaces(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).typeface;
                    if (arg1 == o0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).typeface = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setTextViewTypeface(o0, arg1);
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).setTextViewTypeface(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** showError(Ljava/lang/CharSequence;)V */
    public static void showError(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).cancelCaptionAnimator();
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).errorText = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
                    i1 = 1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow = i1;
                case 2:
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow;
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).errorView;
                    iA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).shouldAnimateCaptionView(o2, arg1);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).updateCaptionViewsVisibility(i0, i1, iA1);
                    return;
            }
        }
    }

    /** showHelper(Ljava/lang/CharSequence;)V */
    public static void showHelper(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).cancelCaptionAnimator();
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).helperText = arg1;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionDisplayed;
                    i1 = 2;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow = i1;
                case 2:
                    i1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).captionToShow;
                    o2 = ((api.com.google.android.material.textfield.IndicatorViewController) self).helperTextView;
                    iA1 = ((api.com.google.android.material.textfield.IndicatorViewController) self).shouldAnimateCaptionView(o2, arg1);
                    ((api.com.google.android.material.textfield.IndicatorViewController) self).updateCaptionViewsVisibility(i0, i1, iA1);
                    return;
            }
        }
    }
}
