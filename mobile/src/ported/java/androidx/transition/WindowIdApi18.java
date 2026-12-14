package androidx.transition;

/** WindowIdApi18.java */
class WindowIdApi18 implements androidx.transition.WindowIdImpl {
    private final android.view.WindowId mWindowId;

    public WindowIdApi18(android.view.View view) {
        android.view.WindowId windowId = view.getWindowId();
        this.mWindowId = windowId;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.transition.WindowIdApi18;
        if (!flag) {
            return false;
        }
        androidx.transition.WindowIdApi18 windowIdApi18 = (androidx.transition.WindowIdApi18) object;
        android.view.WindowId windowId = windowIdApi18.mWindowId;
        android.view.WindowId windowId2 = this.mWindowId;
        boolean flag2 = windowId.equals((Object) windowId2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.view.WindowId windowId = this.mWindowId;
        return windowId.hashCode();
    }
}
