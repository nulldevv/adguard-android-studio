package androidx.appcompat.app;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.Window.Callback;
import androidx.appcompat.app.AppCompatDelegateImpl$ActionBarMenuCallback;
import androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import java.util.List;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$AppCompatWindowCallback extends WindowCallbackWrapper {
    private AppCompatDelegateImpl$ActionBarMenuCallback mActionBarCallback;
    private boolean mDispatchKeyEventBypassEnabled;
    private boolean mOnContentChangedBypassEnabled;
    private boolean mOnPanelClosedBypassEnabled;
    final AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$AppCompatWindowCallback(AppCompatDelegateImpl this$0, Callback callback) {
        super(callback);
        this.this$0 = this$0;
    }

    public boolean bypassDispatchKeyEvent(Callback callback, KeyEvent keyEvent) {
        boolean flag;
        try {
            this.mDispatchKeyEventBypassEnabled = true;
            flag = callback.dispatchKeyEvent(keyEvent);
        } finally {
            this.mDispatchKeyEventBypassEnabled = false;
        }

        return flag;
    }

    public void bypassOnContentChanged(Callback callback) {
        try {
            this.mOnContentChangedBypassEnabled = true;
            callback.onContentChanged();
        } finally {
            this.mOnContentChangedBypassEnabled = false;
        }
    }

    public void bypassOnPanelClosed(Callback callback, int number, Menu menu) {
        try {
            this.mOnPanelClosedBypassEnabled = true;
            callback.onPanelClosed(number, menu);
        } finally {
            this.mOnPanelClosedBypassEnabled = false;
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.mDispatchKeyEventBypassEnabled) {
            return this.getWrapped().dispatchKeyEvent(keyEvent);
        } else {
            boolean flag;
            if (!this.this$0.dispatchKeyEvent(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                flag = false;
            } else {
                flag = true;
            }

            return flag;
        }
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean flag;
        if (!super.dispatchKeyShortcutEvent(keyEvent) && !this.this$0.onKeyShortcut(keyEvent.getKeyCode(), keyEvent)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public void onContentChanged() {
        if (this.mOnContentChangedBypassEnabled) {
            this.getWrapped().onContentChanged();
        }
    }

    public boolean onCreatePanelMenu(int number, Menu menu) {
        return number == 0 && !(menu instanceof MenuBuilder) ? false : super.onCreatePanelMenu(number, menu);
    }

    public View onCreatePanelView(int number) {
        AppCompatDelegateImpl$ActionBarMenuCallback mActionBarCallback = this.mActionBarCallback;
        if (mActionBarCallback != null) {
            View view = mActionBarCallback.onCreatePanelView(number);
            if (view != null) {
                return view;
            }
        }

        return super.onCreatePanelView(number);
    }

    public boolean onMenuOpened(int number, Menu menu) {
        super.onMenuOpened(number, menu);
        this.this$0.onMenuOpened(number);
        return true;
    }

    public void onPanelClosed(int number, Menu menu) {
        if (this.mOnPanelClosedBypassEnabled) {
            this.getWrapped().onPanelClosed(number, menu);
        } else {
            super.onPanelClosed(number, menu);
            this.this$0.onPanelClosed(number);
        }
    }

    public boolean onPreparePanel(int number, View view, Menu menu) {
        MenuBuilder menuBuilder;
        if (menu instanceof MenuBuilder) {
            menuBuilder = (MenuBuilder)menu;
        } else {
            menuBuilder = null;
        }

        if (number == 0 && menuBuilder == null) {
            return false;
        } else {
            boolean flag = true;
            if (menuBuilder != null) {
                menuBuilder.setOverrideVisibleItems(true);
            }

            AppCompatDelegateImpl$ActionBarMenuCallback mActionBarCallback = this.mActionBarCallback;
            if (mActionBarCallback == null || !mActionBarCallback.onPreparePanel(number)) {
                flag = false;
            }

            boolean flag2 = flag;
            if (!flag) {
                flag2 = super.onPreparePanel(number, view, menu);
            }

            if (menuBuilder != null) {
                menuBuilder.setOverrideVisibleItems(false);
            }

            return flag2;
        }
    }

    public void onProvideKeyboardShortcuts(List list, Menu menu, int number) {
        AppCompatDelegateImpl$PanelFeatureState panelState = this.this$0.getPanelState(0, true);
        if (panelState != null) {
            MenuBuilder menuBuilder = panelState.menu;
            if (menuBuilder != null) {
                super.onProvideKeyboardShortcuts(list, menuBuilder, number);
                return;
            }
        }

        super.onProvideKeyboardShortcuts(list, menu, number);
    }

    public ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
        return null;
    }

    public ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int number) {
        return this.this$0.isHandleNativeActionModesEnabled() && number == 0 ? this.startAsSupportActionMode(callback) : super.onWindowStartingActionMode(callback, number);
    }

    public void setActionBarCallback(AppCompatDelegateImpl$ActionBarMenuCallback mActionBarCallback) {
        this.mActionBarCallback = mActionBarCallback;
    }

    public final ActionMode startAsSupportActionMode(android.view.ActionMode.Callback callback) {
        SupportActionModeWrapper$CallbackWrapper callbackWrapper = new SupportActionModeWrapper$CallbackWrapper(this.this$0.mContext, callback);
        androidx.appcompat.view.ActionMode actionMode = this.this$0.startSupportActionMode(callbackWrapper);
        return actionMode != null ? callbackWrapper.getActionModeWrapper(actionMode) : null;
    }
}
