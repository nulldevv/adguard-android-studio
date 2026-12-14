package lowered.com.google.android.material.textfield;

/** com.google.android.material.textfield.IndicatorViewController$1 */
public final class IndicatorViewController$1 {
    /** Lcom/google/android/material/textfield/IndicatorViewController; */
    public Object this$0;
    public int val$captionToHide;
    public int val$captionToShow;
    /** Landroid/widget/TextView; */
    public Object val$captionViewToHide;
    /** Landroid/widget/TextView; */
    public Object val$captionViewToShow;

    /** <init>(Lcom/google/android/material/textfield/IndicatorViewController;ILandroid/widget/TextView;ILandroid/widget/TextView;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        ((api.com.google.android.material.textfield.IndicatorViewController$1) self).this$0 = arg1;
        ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionToShow = arg2;
        ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionViewToHide = arg3;
        ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionToHide = arg4;
        ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionViewToShow = arg5;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).this$0;
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionToShow;
                    api.com.google.android.material.textfield.IndicatorViewController.access$002(arg1, i0);
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).this$0;
                    i0 = 0;
                    o0 = null;
                    api.com.google.android.material.textfield.IndicatorViewController.access$102(arg1, o0);
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionViewToHide;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i1 = 4;
                    ((api.android.view.View) arg1).setVisibility(i1);
                    iA1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionToHide;
                    i1 = 1;
                    if (iA1 != i1) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).this$0;
                    arg1 = api.com.google.android.material.textfield.IndicatorViewController.access$200(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).this$0;
                    arg1 = api.com.google.android.material.textfield.IndicatorViewController.access$200(arg1);
                    ((api.android.widget.TextView) arg1).setText(o0);
                case 4:
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionViewToShow;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionViewToShow;
                    i0 = 0x3f800000;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                case 6:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionViewToShow;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$1) self).val$captionViewToShow;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                case 2:
                    return;
            }
        }
    }
}
