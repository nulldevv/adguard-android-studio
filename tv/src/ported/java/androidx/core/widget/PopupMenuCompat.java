package androidx.core.widget;

/** PopupMenuCompat.java */
public final class PopupMenuCompat {
    private PopupMenuCompat() {}

    public static android.view.View.OnTouchListener getDragToOpenListener(Object object) {
        android.widget.PopupMenu popupMenu = (android.widget.PopupMenu) object;
        return popupMenu.getDragToOpenListener();
    }
}
