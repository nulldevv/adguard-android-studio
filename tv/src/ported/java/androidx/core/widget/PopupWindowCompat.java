package androidx.core.widget;

/** PopupWindowCompat.java */
public final class PopupWindowCompat {
    private static final String TAG = "PopupWindowCompatApi21";
    private static java.lang.reflect.Method sGetWindowLayoutTypeMethod;
    private static boolean sGetWindowLayoutTypeMethodAttempted;
    private static java.lang.reflect.Field sOverlapAnchorField;
    private static boolean sOverlapAnchorFieldAttempted;
    private static java.lang.reflect.Method sSetWindowLayoutTypeMethod;
    private static boolean sSetWindowLayoutTypeMethodAttempted;

    private PopupWindowCompat() {}

    public static boolean getOverlapAnchor(android.widget.PopupWindow popupWindow) {
        return androidx.core.widget.PopupWindowCompat$Api23Impl.getOverlapAnchor(popupWindow);
    }

    public static int getWindowLayoutType(android.widget.PopupWindow popupWindow) {
        return androidx.core.widget.PopupWindowCompat$Api23Impl.getWindowLayoutType(popupWindow);
    }

    public static void setOverlapAnchor(android.widget.PopupWindow popupWindow, boolean flag) {
        androidx.core.widget.PopupWindowCompat$Api23Impl.setOverlapAnchor(popupWindow, flag);
    }

    public static void setWindowLayoutType(android.widget.PopupWindow popupWindow, int value) {
        androidx.core.widget.PopupWindowCompat$Api23Impl.setWindowLayoutType(popupWindow, value);
    }

    public static void showAsDropDown(android.widget.PopupWindow popupWindow, android.view.View view, int value, int value2, int value3) {
        popupWindow.showAsDropDown(view, value, value2, value3);
    }
}
