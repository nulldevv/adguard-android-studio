package lowered.androidx.appcompat.app;

/** AppCompatDelegateImpl.java (androidx.appcompat.app.AppCompatDelegateImpl$6$1) */
public final class AppCompatDelegateImpl$6$1 {
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$6; */
    public Object this$1;

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl$6;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$6$1) self).this$1 = arg1;
        ((api.androidx.core.view.ViewPropertyAnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/view/View;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6$1) self).this$1;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6) arg1).this$0;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mActionModeView;
        i0 = 0x3f800000;
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6$1) self).this$1;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6) arg1).this$0;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mFadeAnim;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).setListener(o0);
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6$1) self).this$1;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6) arg1).this$0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mFadeAnim = o0;
        return;
    }

    /** onAnimationStart(Landroid/view/View;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6$1) self).this$1;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$6) arg1).this$0;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mActionModeView;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarContextView) arg1).setVisibility(i0);
        return;
    }
}
