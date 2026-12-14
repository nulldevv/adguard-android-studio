package io.sentry.android.replay.util;

/** FixedWindowCallback.java */
public class h implements android.view.Window.Callback {
    public final android.view.Window.Callback e;

    public h(android.view.Window.Callback callback) {
        this.e = callback;
    }

    public boolean dispatchGenericMotionEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent keyEvent) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return false;
    }

    public boolean dispatchKeyShortcutEvent(android.view.KeyEvent keyEvent) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.dispatchKeyShortcutEvent(keyEvent);
        }
        return false;
    }

    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        return false;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public boolean dispatchTrackballEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.dispatchTrackballEvent(motionEvent);
        }
        return false;
    }

    public void onActionModeFinished(android.view.ActionMode actionMode) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onActionModeFinished(actionMode);
            return;
        }
    }

    public void onActionModeStarted(android.view.ActionMode actionMode) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onActionModeStarted(actionMode);
            return;
        }
    }

    public void onAttachedToWindow() {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onAttachedToWindow();
            return;
        }
    }

    public void onContentChanged() {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onContentChanged();
            return;
        }
    }

    public boolean onCreatePanelMenu(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.onCreatePanelMenu(value, menu);
        }
        return false;
    }

    public android.view.View onCreatePanelView(int value) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.onCreatePanelView(value);
        }
        return null;
    }

    public void onDetachedFromWindow() {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onDetachedFromWindow();
            return;
        }
    }

    public boolean onMenuItemSelected(int value, android.view.MenuItem menuItem) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.onMenuItemSelected(value, menuItem);
        }
        return false;
    }

    public boolean onMenuOpened(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.onMenuOpened(value, menu);
        }
        return false;
    }

    public void onPanelClosed(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onPanelClosed(value, menu);
            return;
        }
    }

    public void onPointerCaptureChanged(boolean flag) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onPointerCaptureChanged(flag);
            return;
        }
    }

    public boolean onPreparePanel(int value, android.view.View view, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.onPreparePanel(value, view, menu);
        }
        return false;
    }

    public void onProvideKeyboardShortcuts(java.util.List list, android.view.Menu menu, int value) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onProvideKeyboardShortcuts(list, menu, value);
            return;
        }
    }

    public boolean onSearchRequested() {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.onSearchRequested();
        }
        return false;
    }

    public boolean onSearchRequested(android.view.SearchEvent searchEvent) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            return callback.onSearchRequested(searchEvent);
        }
        return false;
    }

    public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams layoutParams) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onWindowAttributesChanged(layoutParams);
            return;
        }
    }

    public void onWindowFocusChanged(boolean flag) {
        android.view.Window.Callback callback = this.e;
        if (callback != null) {
            callback.onWindowFocusChanged(flag);
            return;
        }
    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
        android.view.Window.Callback callback2 = this.e;
        if (callback2 != null) {
            return callback2.onWindowStartingActionMode(callback);
        }
        return null;
    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int value) {
        android.view.Window.Callback callback2 = this.e;
        if (callback2 != null) {
            return callback2.onWindowStartingActionMode(callback, value);
        }
        return null;
    }
}
