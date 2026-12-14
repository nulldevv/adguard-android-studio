package lowered.androidx.browser.browseractions;

/** androidx.browser.browseractions.BrowserActionsFallbackMenuDialog$1 */
public final class BrowserActionsFallbackMenuDialog$1 {
    /** Landroidx/browser/browseractions/BrowserActionsFallbackMenuDialog; */
    public Object this$0;
    public boolean val$isEnterAnimation;

    /** <init>(Landroidx/browser/browseractions/BrowserActionsFallbackMenuDialog;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog$1) self).this$0 = arg1;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog$1) self).val$isEnterAnimation = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog$1) self).val$isEnterAnimation;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog$1) self).this$0;
                    api.androidx.browser.browseractions.BrowserActionsFallbackMenuDialog.access$001(arg1);
                case 2:
                    return;
            }
        }
    }
}
