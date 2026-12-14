package io.sentry.android.core.internal.gestures;

/** NoOpWindowCallback.java */
public final class b implements android.view.Window.Callback {
    public b() {}

    public boolean dispatchGenericMotionEvent(android.view.MotionEvent motionEvent) {
        return false;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent keyEvent) {
        return false;
    }

    public boolean dispatchKeyShortcutEvent(android.view.KeyEvent keyEvent) {
        return false;
    }

    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent motionEvent) {
        return false;
    }

    public boolean dispatchTrackballEvent(android.view.MotionEvent motionEvent) {
        return false;
    }

    public void onActionModeFinished(android.view.ActionMode actionMode) {

    }

    public void onActionModeStarted(android.view.ActionMode actionMode) {

    }

    public void onAttachedToWindow() {

    }

    public void onContentChanged() {

    }

    public boolean onCreatePanelMenu(int value, android.view.Menu menu) {
        return false;
    }

    public android.view.View onCreatePanelView(int value) {
        return null;
    }

    public void onDetachedFromWindow() {

    }

    public boolean onMenuItemSelected(int value, android.view.MenuItem menuItem) {
        return false;
    }

    public boolean onMenuOpened(int value, android.view.Menu menu) {
        return false;
    }

    public void onPanelClosed(int value, android.view.Menu menu) {

    }

    public boolean onPreparePanel(int value, android.view.View view, android.view.Menu menu) {
        return false;
    }

    public boolean onSearchRequested() {
        return false;
    }

    public boolean onSearchRequested(android.view.SearchEvent searchEvent) {
        return false;
    }

    public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams layoutParams) {

    }

    public void onWindowFocusChanged(boolean flag) {

    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
        return null;
    }

    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int value) {
        return null;
    }
}
