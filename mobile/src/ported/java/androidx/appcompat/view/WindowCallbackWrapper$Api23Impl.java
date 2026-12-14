package androidx.appcompat.view;

/** WindowCallbackWrapper.java */
class WindowCallbackWrapper$Api23Impl {
    private WindowCallbackWrapper$Api23Impl() {}

    public static boolean onSearchRequested(android.view.Window.Callback callback, android.view.SearchEvent searchEvent) {
        return callback.onSearchRequested(searchEvent);
    }

    public static android.view.ActionMode onWindowStartingActionMode(android.view.Window.Callback callback, android.view.ActionMode.Callback callback2, int value) {
        return callback.onWindowStartingActionMode(callback2, value);
    }
}
