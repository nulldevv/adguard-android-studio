package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$ActionModeCallbackWrapperV9 implements androidx.appcompat.view.ActionMode$Callback {
    private androidx.appcompat.view.ActionMode$Callback mWrapped;
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$ActionModeCallbackWrapperV9(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl, androidx.appcompat.view.ActionMode$Callback callback) {
        this.this$0 = appCompatDelegateImpl;
        this.mWrapped = callback;
    }

    public boolean onActionItemClicked(androidx.appcompat.view.ActionMode actionMode, android.view.MenuItem menuItem) {
        androidx.appcompat.view.ActionMode$Callback callback = this.mWrapped;
        return callback.onActionItemClicked(actionMode, menuItem);
    }

    public boolean onCreateActionMode(androidx.appcompat.view.ActionMode actionMode, android.view.Menu menu) {
        androidx.appcompat.view.ActionMode$Callback callback = this.mWrapped;
        return callback.onCreateActionMode(actionMode, menu);
    }

    public void onDestroyActionMode(androidx.appcompat.view.ActionMode actionMode) {
        androidx.appcompat.view.ActionMode$Callback callback = this.mWrapped;
        callback.onDestroyActionMode(actionMode);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        android.widget.PopupWindow popupWindow = appCompatDelegateImpl.mActionModePopup;
        if (popupWindow == null) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl2 = this.this$0;
            androidx.appcompat.widget.ActionBarContextView actionBarContextView = appCompatDelegateImpl2.mActionModeView;
            if (actionBarContextView == null) {
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl3 = this.this$0;
                androidx.appcompat.app.AppCompatCallback appCompatCallback = appCompatDelegateImpl3.mAppCompatCallback;
                if (appCompatCallback == null) {
                    androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl4 = this.this$0;
                    appCompatDelegateImpl4.mActionMode = null;
                    android.view.ViewGroup viewGroup = appCompatDelegateImpl4.mSubDecor;
                    androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup);
                    androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl5 = this.this$0;
                    appCompatDelegateImpl5.updateBackInvokedCallbackState();
                    return;
                }
                androidx.appcompat.view.ActionMode actionMode2 = appCompatDelegateImpl3.mActionMode;
                appCompatCallback.onSupportActionModeFinished(actionMode2);
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl6 = this.this$0;
                appCompatDelegateImpl6.mActionMode = null;
                android.view.ViewGroup viewGroup2 = appCompatDelegateImpl6.mSubDecor;
                androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup2);
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl7 = this.this$0;
                appCompatDelegateImpl7.updateBackInvokedCallbackState();
                return;
            }
            appCompatDelegateImpl2.endOnGoingFadeAnimation();
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl8 = this.this$0;
            androidx.appcompat.widget.ActionBarContextView actionBarContextView2 = appCompatDelegateImpl8.mActionModeView;
            androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = androidx.core.view.ViewCompat.animate((android.view.View) actionBarContextView2);
            androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = viewPropertyAnimatorCompat.alpha(0.0f);
            appCompatDelegateImpl8.mFadeAnim = viewPropertyAnimatorCompat2;
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl9 = this.this$0;
            androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat3 = appCompatDelegateImpl9.mFadeAnim;
            androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1 item = new androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1(this);
            viewPropertyAnimatorCompat3.setListener((androidx.core.view.ViewPropertyAnimatorListener) item);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl10 = this.this$0;
            androidx.appcompat.app.AppCompatCallback appCompatCallback2 = appCompatDelegateImpl10.mAppCompatCallback;
            if (appCompatCallback2 == null) {
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl11 = this.this$0;
                appCompatDelegateImpl11.mActionMode = null;
                android.view.ViewGroup viewGroup3 = appCompatDelegateImpl11.mSubDecor;
                androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup3);
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl12 = this.this$0;
                appCompatDelegateImpl12.updateBackInvokedCallbackState();
                return;
            }
            androidx.appcompat.view.ActionMode actionMode3 = appCompatDelegateImpl10.mActionMode;
            appCompatCallback2.onSupportActionModeFinished(actionMode3);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl13 = this.this$0;
            appCompatDelegateImpl13.mActionMode = null;
            android.view.ViewGroup viewGroup4 = appCompatDelegateImpl13.mSubDecor;
            androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup4);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl14 = this.this$0;
            appCompatDelegateImpl14.updateBackInvokedCallbackState();
            return;
        }
        android.view.Window window = appCompatDelegateImpl.mWindow;
        android.view.View view = window.getDecorView();
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl15 = this.this$0;
        Runnable runnable = appCompatDelegateImpl15.mShowActionModePopup;
        view.removeCallbacks(runnable);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl16 = this.this$0;
        androidx.appcompat.widget.ActionBarContextView actionBarContextView3 = appCompatDelegateImpl16.mActionModeView;
        if (actionBarContextView3 == null) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl17 = this.this$0;
            androidx.appcompat.app.AppCompatCallback appCompatCallback3 = appCompatDelegateImpl17.mAppCompatCallback;
            if (appCompatCallback3 == null) {
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl18 = this.this$0;
                appCompatDelegateImpl18.mActionMode = null;
                android.view.ViewGroup viewGroup5 = appCompatDelegateImpl18.mSubDecor;
                androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup5);
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl19 = this.this$0;
                appCompatDelegateImpl19.updateBackInvokedCallbackState();
                return;
            }
            androidx.appcompat.view.ActionMode actionMode4 = appCompatDelegateImpl17.mActionMode;
            appCompatCallback3.onSupportActionModeFinished(actionMode4);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl20 = this.this$0;
            appCompatDelegateImpl20.mActionMode = null;
            android.view.ViewGroup viewGroup6 = appCompatDelegateImpl20.mSubDecor;
            androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup6);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl21 = this.this$0;
            appCompatDelegateImpl21.updateBackInvokedCallbackState();
            return;
        }
        appCompatDelegateImpl16.endOnGoingFadeAnimation();
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl22 = this.this$0;
        androidx.appcompat.widget.ActionBarContextView actionBarContextView4 = appCompatDelegateImpl22.mActionModeView;
        androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat4 = androidx.core.view.ViewCompat.animate((android.view.View) actionBarContextView4);
        androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat5 = viewPropertyAnimatorCompat4.alpha(0.0f);
        appCompatDelegateImpl22.mFadeAnim = viewPropertyAnimatorCompat5;
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl23 = this.this$0;
        androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat6 = appCompatDelegateImpl23.mFadeAnim;
        androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1 item2 = new androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1(this);
        viewPropertyAnimatorCompat6.setListener((androidx.core.view.ViewPropertyAnimatorListener) item2);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl24 = this.this$0;
        androidx.appcompat.app.AppCompatCallback appCompatCallback4 = appCompatDelegateImpl24.mAppCompatCallback;
        if (appCompatCallback4 == null) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl25 = this.this$0;
            appCompatDelegateImpl25.mActionMode = null;
            android.view.ViewGroup viewGroup7 = appCompatDelegateImpl25.mSubDecor;
            androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup7);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl26 = this.this$0;
            appCompatDelegateImpl26.updateBackInvokedCallbackState();
            return;
        }
        androidx.appcompat.view.ActionMode actionMode5 = appCompatDelegateImpl24.mActionMode;
        appCompatCallback4.onSupportActionModeFinished(actionMode5);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl27 = this.this$0;
        appCompatDelegateImpl27.mActionMode = null;
        android.view.ViewGroup viewGroup8 = appCompatDelegateImpl27.mSubDecor;
        androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup8);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl28 = this.this$0;
        appCompatDelegateImpl28.updateBackInvokedCallbackState();
    }

    public boolean onPrepareActionMode(androidx.appcompat.view.ActionMode actionMode, android.view.Menu menu) {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        android.view.ViewGroup viewGroup = appCompatDelegateImpl.mSubDecor;
        androidx.core.view.ViewCompat.requestApplyInsets((android.view.View) viewGroup);
        androidx.appcompat.view.ActionMode$Callback callback = this.mWrapped;
        return callback.onPrepareActionMode(actionMode, menu);
    }
}
