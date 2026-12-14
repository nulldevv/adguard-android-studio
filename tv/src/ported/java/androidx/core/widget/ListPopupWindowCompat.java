package androidx.core.widget;

/** ListPopupWindowCompat.java */
public final class ListPopupWindowCompat {
    private ListPopupWindowCompat() {}

    public static android.view.View.OnTouchListener createDragToOpenListener(android.widget.ListPopupWindow listPopupWindow, android.view.View view) {
        return listPopupWindow.createDragToOpenListener(view);
    }

    public static android.view.View.OnTouchListener createDragToOpenListener(Object object, android.view.View view) {
        android.widget.ListPopupWindow listPopupWindow = (android.widget.ListPopupWindow) object;
        return androidx.core.widget.ListPopupWindowCompat.createDragToOpenListener(listPopupWindow, view);
    }
}
