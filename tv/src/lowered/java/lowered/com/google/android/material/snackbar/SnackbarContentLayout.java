package lowered.com.google.android.material.snackbar;

/** com.google.android.material.snackbar.SnackbarContentLayout */
public final class SnackbarContentLayout {
    /** Landroid/widget/Button; */
    public Object actionView;
    /** Landroid/animation/TimeInterpolator; */
    public Object contentInterpolator;
    public int maxInlineActionWidth;
    /** Landroid/widget/TextView; */
    public Object messageView;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.android.widget.LinearLayout) self).$init(arg1, arg2);
        iA2 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        o0 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(arg1, iA2, o0);
        ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).contentInterpolator = arg1;
        return;
    }

    /** updateTopBottomPadding(Landroid/view/View;II)V */
    public static void updateTopBottomPadding(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isPaddingRelative(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.getPaddingStart(arg1);
                    i1 = api.androidx.core.view.ViewCompat.getPaddingEnd(arg1);
                    api.androidx.core.view.ViewCompat.setPaddingRelative(arg1, i0, arg2, i1, arg3);
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.view.View) arg1).getPaddingLeft();
                    i1 = ((api.android.view.View) arg1).getPaddingRight();
                    ((api.android.view.View) arg1).setPadding(i0, arg2, i1, arg3);
                case 3:
                    return;
            }
        }
    }

    /** updateViewsWithinLayout(III)Z */
    public static int updateViewsWithinLayout(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.LinearLayout) self).getOrientation();
                    i1 = 1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.LinearLayout) self).setOrientation(arg1);
                    arg1 = i1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    i0 = ((api.android.view.View) o0).getPaddingTop();
                    if (i0 != arg2) { block = 7; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    i0 = ((api.android.view.View) o0).getPaddingBottom();
                    if (i0 == arg3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = arg1;
                    block = 8; continue;
                case 7:
                    oA1 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    api.com.google.android.material.snackbar.SnackbarContentLayout.updateTopBottomPadding(oA1, arg2, arg3);
                case 8:
                    return i1;
            }
        }
    }

    /** animateContentIn(II)V */
    public static void animateContentIn(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    o0 = ((api.android.view.View) o0).animate();
                    i2 = 0x3f800000;
                    o0 = ((api.android.view.ViewPropertyAnimator) o0).alpha(Float.intBitsToFloat(i2));
                    l3 = (long) arg2;
                    oA2 = ((api.android.view.ViewPropertyAnimator) o0).setDuration(l3);
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).contentInterpolator;
                    oA2 = ((api.android.view.ViewPropertyAnimator) oA2).setInterpolator(o0);
                    l5 = (long) arg1;
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA2).setStartDelay(l5);
                    ((api.android.view.ViewPropertyAnimator) oA1).start();
                    oA1 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    arg1 = ((api.android.view.View) oA1).getVisibility();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    ((api.android.view.View) oA1).setAlpha(Float.intBitsToFloat(i1));
                    oA1 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    oA1 = ((api.android.view.View) oA1).animate();
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).alpha(Float.intBitsToFloat(i2));
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).setDuration(l3);
                    oA2 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).contentInterpolator;
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).setInterpolator(oA2);
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).setStartDelay(l5);
                    ((api.android.view.ViewPropertyAnimator) oA1).start();
                case 2:
                    return;
            }
        }
    }

    /** animateContentOut(II)V */
    public static void animateContentOut(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    i1 = 0x3f800000;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    o0 = ((api.android.view.View) o0).animate();
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.view.ViewPropertyAnimator) o0).alpha(Float.intBitsToFloat(i2));
                    l3 = (long) arg2;
                    oA2 = ((api.android.view.ViewPropertyAnimator) o0).setDuration(l3);
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).contentInterpolator;
                    oA2 = ((api.android.view.ViewPropertyAnimator) oA2).setInterpolator(o0);
                    l5 = (long) arg1;
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA2).setStartDelay(l5);
                    ((api.android.view.ViewPropertyAnimator) oA1).start();
                    oA1 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    arg1 = ((api.android.view.View) oA1).getVisibility();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    ((api.android.view.View) oA1).setAlpha(Float.intBitsToFloat(i1));
                    oA1 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    oA1 = ((api.android.view.View) oA1).animate();
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).alpha(Float.intBitsToFloat(i2));
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).setDuration(l3);
                    oA2 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).contentInterpolator;
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).setInterpolator(oA2);
                    oA1 = ((api.android.view.ViewPropertyAnimator) oA1).setStartDelay(l5);
                    ((api.android.view.ViewPropertyAnimator) oA1).start();
                case 2:
                    return;
            }
        }
    }

    /** getActionView()Landroid/widget/Button; */
    public static Object getActionView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
        return o0;
    }

    /** getMessageView()Landroid/widget/TextView; */
    public static Object getMessageView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
        return o0;
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onFinishInflate();
        i0 = api.com.google.android.material.R$id.snackbar_text;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView = o0;
        i0 = api.com.google.android.material.R$id.snackbar_action;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
        ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView = o0;
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                    i0 = ((api.android.widget.LinearLayout) self).getOrientation();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.view.View) self).getResources();
                    i2 = api.com.google.android.material.R$dimen.design_snackbar_padding_vertical_2lines;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i2);
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$dimen.design_snackbar_padding_vertical;
                    i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
                    o3 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).messageView;
                    o3 = ((api.android.widget.TextView) o3).getLayout();
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.android.text.Layout) o3).getLineCount();
                    if (i3 <= i1) { block = 5; continue; }
                case 4:
                    i3 = i1;
                    block = 6; continue;
                case 5:
                    i3 = i4;
                case 6:
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    i5 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).maxInlineActionWidth;
                    if (i5 <= 0) { block = 11; continue; }
                case 8:
                    o5 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    i5 = ((api.android.view.View) o5).getMeasuredWidth();
                    i6 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).maxInlineActionWidth;
                    if (i5 <= i6) { block = 11; continue; }
                case 9:
                    i2 = i0 - i2;
                    i0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).updateViewsWithinLayout(i1, i0, i2);
                    if (i0 == 0) { block = 16; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = i2;
                case 14:
                    i0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).updateViewsWithinLayout(i4, i0, i0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                case 16:
                    return;
            }
        }
    }

    /** setMaxInlineActionWidth(I)V */
    public static void setMaxInlineActionWidth(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).maxInlineActionWidth = arg1;
        return;
    }

    /** updateActionTextColorAlphaIfNeeded(F)V */
    public static void updateActionTextColorAlphaIfNeeded(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    i0 = ((api.android.widget.TextView) o0).getCurrentTextColor();
                    i1 = api.com.google.android.material.R$attr.colorSurface;
                    i1 = api.com.google.android.material.color.MaterialColors.getColor(self, i1);
                    bits1 = api.com.google.android.material.color.MaterialColors.layer(i1, i0, Float.intBitsToFloat(bits1));
                    o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) self).actionView;
                    ((api.android.widget.TextView) o0).setTextColor(bits1);
                case 2:
                    return;
            }
        }
    }
}
