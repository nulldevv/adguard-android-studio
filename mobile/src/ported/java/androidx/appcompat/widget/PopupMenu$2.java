package androidx.appcompat.widget;

/** PopupMenu.java */
class PopupMenu$2 implements android.widget.PopupWindow.OnDismissListener {
    final androidx.appcompat.widget.PopupMenu this$0;

    public PopupMenu$2(androidx.appcompat.widget.PopupMenu popupMenu) {
        this.this$0 = popupMenu;
    }

    public void onDismiss() {
        androidx.appcompat.widget.PopupMenu popupMenu = this.this$0;
        androidx.appcompat.widget.PopupMenu$OnDismissListener onDismissListener = popupMenu.mOnDismissListener;
        if (onDismissListener == null) {
            return;
        }
        onDismissListener.onDismiss(popupMenu);
    }
}
