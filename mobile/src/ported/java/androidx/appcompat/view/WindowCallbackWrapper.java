package androidx.appcompat.view;

/** WindowCallbackWrapper.java */
public class WindowCallbackWrapper implements android.view.Window.Callback {
    final android.view.Window.Callback mWrapped;

    public WindowCallbackWrapper(android.view.Window.Callback callback) {
        if (callback == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Window callback may not be null");
            throw illegalArgumentException;
        }
        this.mWrapped = callback;
    }

    public boolean dispatchGenericMotionEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.dispatchGenericMotionEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent keyEvent) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchKeyShortcutEvent(android.view.KeyEvent keyEvent) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.dispatchKeyShortcutEvent(keyEvent);
    }

    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.dispatchTouchEvent(motionEvent);
    }

    public boolean dispatchTrackballEvent(android.view.MotionEvent motionEvent) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.dispatchTrackballEvent(motionEvent);
    }

    public final android.view.Window.Callback getWrapped() {
        return this.mWrapped;
    }

    public void onActionModeFinished(android.view.ActionMode actionMode) {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onActionModeFinished(actionMode);
    }

    public void onActionModeStarted(android.view.ActionMode actionMode) {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onActionModeStarted(actionMode);
    }

    public void onAttachedToWindow() {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onAttachedToWindow();
    }

    public void onContentChanged() {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onContentChanged();
    }

    public boolean onCreatePanelMenu(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.onCreatePanelMenu(value, menu);
    }

    public android.view.View onCreatePanelView(int value) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.onCreatePanelView(value);
    }

    public void onDetachedFromWindow() {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onDetachedFromWindow();
    }

    public boolean onMenuItemSelected(int value, android.view.MenuItem menuItem) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.onMenuItemSelected(value, menuItem);
    }

    public boolean onMenuOpened(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.onMenuOpened(value, menu);
    }

    public void onPanelClosed(int value, android.view.Menu menu) {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onPanelClosed(value, menu);
    }

    public void onPointerCaptureChanged(boolean flag) {
        android.view.Window.Callback callback = this.mWrapped;
        androidx.appcompat.view.WindowCallbackWrapper$Api26Impl.onPointerCaptureChanged(callback, flag);
    }

    public boolean onPreparePanel(int value, android.view.View view, android.view.Menu menu) {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.onPreparePanel(value, view, menu);
    }

    public void onProvideKeyboardShortcuts(java.util.List list, android.view.Menu menu, int value) {
        android.view.Window.Callback callback = this.mWrapped;
        androidx.appcompat.view.WindowCallbackWrapper$Api24Impl.onProvideKeyboardShortcuts(callback, list, menu, value);
    }

    public boolean onSearchRequested() {
        android.view.Window.Callback callback = this.mWrapped;
        return callback.onSearchRequested();
    }

    public boolean onSearchRequested(android.view.SearchEvent searchEvent) {
        android.view.Window.Callback callback = this.mWrapped;
        return androidx.appcompat.view.WindowCallbackWrapper$Api23Impl.onSearchRequested(callback, searchEvent);
    }

    public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams layoutParams) {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onWindowAttributesChanged(layoutParams);
    }

    public void onWindowFocusChanged(boolean flag) {
        android.view.Window.Callback callback = this.mWrapped;
        callback.onWindowFocusChanged(flag);
    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
        android.view.Window.Callback callback2 = this.mWrapped;
        return callback2.onWindowStartingActionMode(callback);
    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int value) {
        android.view.Window.Callback callback2 = this.mWrapped;
        return androidx.appcompat.view.WindowCallbackWrapper$Api23Impl.onWindowStartingActionMode(callback2, callback, value);
    }
}
