package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1 */
public final class AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1 {
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$ActionModeCallbackWrapperV9; */
    public Object this$1;

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl$ActionModeCallbackWrapperV9;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1) self).this$1 = arg1;
        ((api.androidx.core.view.ViewPropertyAnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/view/View;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1) self).this$1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) arg1).this$0;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mActionModeView;
                    i0 = 8;
                    ((api.androidx.appcompat.widget.ActionBarContextView) arg1).setVisibility(i0);
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1) self).this$1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) arg1).this$0;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mActionModePopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.PopupWindow) o0).dismiss();
                    block = 4; continue;
                case 2:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mActionModeView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    iA1 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1) self).this$1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) arg1).this$0;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mActionModeView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    api.androidx.core.view.ViewCompat.requestApplyInsets(arg1);
                case 4:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1) self).this$1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) arg1).this$0;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mActionModeView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) arg1).killMode();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1) self).this$1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) arg1).this$0;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mFadeAnim;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).setListener(o0);
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1) self).this$1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) arg1).this$0;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mFadeAnim = o0;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).mSubDecor;
                    api.androidx.core.view.ViewCompat.requestApplyInsets(arg1);
                    return;
            }
        }
    }
}
