package androidx.core.widget;

/** PopupWindowCompat.java */
class PopupWindowCompat$Api23Impl {
    private PopupWindowCompat$Api23Impl() {}

    public static boolean getOverlapAnchor(android.widget.PopupWindow popupWindow) {
        return popupWindow.getOverlapAnchor();
    }

    public static int getWindowLayoutType(android.widget.PopupWindow popupWindow) {
        return popupWindow.getWindowLayoutType();
    }

    public static void setOverlapAnchor(android.widget.PopupWindow popupWindow, boolean flag) {
        popupWindow.setOverlapAnchor(flag);
    }

    public static void setWindowLayoutType(android.widget.PopupWindow popupWindow, int value) {
        popupWindow.setWindowLayoutType(value);
    }
}
