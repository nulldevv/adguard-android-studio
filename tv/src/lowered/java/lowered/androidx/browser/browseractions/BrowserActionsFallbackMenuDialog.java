package lowered.androidx.browser.browseractions;

/** BrowserActionsFallbackMenuDialog.java (androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) */
public final class BrowserActionsFallbackMenuDialog {
    public static final long ENTER_ANIMATION_DURATION_MS = 250L;
    public static final long EXIT_ANIMATION_DURATION_MS = 150L;
    /** Landroid/view/View; */
    public Object mContentView;

    /** <init>(Landroid/content/Context;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.app.Dialog) self).$init(arg1);
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) self).mContentView = arg2;
        return;
    }

    /** access$001(Landroidx/browser/browseractions/BrowserActionsFallbackMenuDialog;)V */
    public static void access$001(Object arg1) throws Throwable {
        ((api.android.app.Dialog) arg1).$parent$dismiss();
        return;
    }

    /** startAnimation(Z)V */
    public static void startAnimation(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    l3 = 250L;
                    block = 9; continue;
                case 8:
                    l3 = 150L;
                case 9:
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) self).mContentView;
                    ((api.android.view.View) o1).setScaleX(Float.intBitsToFloat(i2));
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) self).mContentView;
                    ((api.android.view.View) o1).setScaleY(Float.intBitsToFloat(i2));
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) self).mContentView;
                    o1 = ((api.android.view.View) o1).animate();
                    o1 = ((api.android.view.ViewPropertyAnimator) o1).scaleX(Float.intBitsToFloat(i0));
                    o0 = ((api.android.view.ViewPropertyAnimator) o1).scaleY(Float.intBitsToFloat(i0));
                    o0 = ((api.android.view.ViewPropertyAnimator) o0).setDuration(l3);
                    o1 = api.androidx.interpolator.view.animation.LinearOutSlowInInterpolator.$allocate();
                    ((api.androidx.interpolator.view.animation.LinearOutSlowInInterpolator) o1).$init();
                    o0 = ((api.android.view.ViewPropertyAnimator) o0).setInterpolator(o1);
                    o1 = api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog$1.$allocate();
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog$1) o1).$init(self, arg1);
                    oA1 = ((api.android.view.ViewPropertyAnimator) o0).setListener(o1);
                    ((api.android.view.ViewPropertyAnimator) oA1).start();
                    return;
            }
        }
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) self).startAnimation(i0);
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) self).dismiss();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.android.app.Dialog) self).getWindow();
        o1 = api.android.graphics.drawable.ColorDrawable.$allocate();
        i2 = 0;
        o2 = null;
        ((api.android.graphics.drawable.ColorDrawable) o1).$init(i2);
        ((api.android.view.Window) o0).setBackgroundDrawable(o1);
        i0 = 1;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog) self).startAnimation(i0);
        ((api.android.app.Dialog) self).$parent$show();
        return;
    }
}
