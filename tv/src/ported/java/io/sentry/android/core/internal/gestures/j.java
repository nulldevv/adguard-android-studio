package io.sentry.android.core.internal.gestures;

/** WindowCallbackAdapter.java */
public class j implements android.view.Window.Callback {
    public final android.view.Window.Callback e;

    public j(android.view.Window.Callback callback) {
        this.e = callback;
    }

    public boolean dispatchGenericMotionEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.e;
        return callback.dispatchGenericMotionEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent keyEvent) {
        android.view.Window.Callback callback = this.e;
        return callback.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchKeyShortcutEvent(android.view.KeyEvent keyEvent) {
        android.view.Window.Callback callback = this.e;
        return callback.dispatchKeyShortcutEvent(keyEvent);
    }

    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        android.view.Window.Callback callback = this.e;
        return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.e;
        return callback.dispatchTouchEvent(motionEvent);
    }

    public boolean dispatchTrackballEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.e;
        return callback.dispatchTrackballEvent(motionEvent);
    }

    public void onActionModeFinished(android.view.ActionMode actionMode) {
        android.view.Window.Callback callback = this.e;
        callback.onActionModeFinished(actionMode);
    }

    public void onActionModeStarted(android.view.ActionMode actionMode) {
        android.view.Window.Callback callback = this.e;
        callback.onActionModeStarted(actionMode);
    }

    public void onAttachedToWindow() {
        android.view.Window.Callback callback = this.e;
        callback.onAttachedToWindow();
    }

    public void onContentChanged() {
        android.view.Window.Callback callback = this.e;
        callback.onContentChanged();
    }

    public boolean onCreatePanelMenu(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        return callback.onCreatePanelMenu(value, menu);
    }

    public android.view.View onCreatePanelView(int value) {
        android.view.Window.Callback callback = this.e;
        return callback.onCreatePanelView(value);
    }

    public void onDetachedFromWindow() {
        android.view.Window.Callback callback = this.e;
        callback.onDetachedFromWindow();
    }

    public boolean onMenuItemSelected(int value, android.view.MenuItem menuItem) {
        android.view.Window.Callback callback = this.e;
        return callback.onMenuItemSelected(value, menuItem);
    }

    public boolean onMenuOpened(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        return callback.onMenuOpened(value, menu);
    }

    public void onPanelClosed(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        callback.onPanelClosed(value, menu);
    }

    public boolean onPreparePanel(int value, android.view.View view, android.view.Menu menu) {
        android.view.Window.Callback callback = this.e;
        return callback.onPreparePanel(value, view, menu);
    }

    public boolean onSearchRequested() {
        android.view.Window.Callback callback = this.e;
        return callback.onSearchRequested();
    }

    public boolean onSearchRequested(android.view.SearchEvent searchEvent) {
        android.view.Window.Callback callback = this.e;
        return callback.onSearchRequested(searchEvent);
    }

    public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams layoutParams) {
        android.view.Window.Callback callback = this.e;
        callback.onWindowAttributesChanged(layoutParams);
    }

    public void onWindowFocusChanged(boolean flag) {
        android.view.Window.Callback callback = this.e;
        callback.onWindowFocusChanged(flag);
    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
        android.view.Window.Callback callback2 = this.e;
        return callback2.onWindowStartingActionMode(callback);
    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int value) {
        android.view.Window.Callback callback2 = this.e;
        return callback2.onWindowStartingActionMode(callback, value);
    }
}
