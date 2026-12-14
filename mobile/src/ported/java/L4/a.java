package L4;

/** PopupInterface.kt */
public final class a implements L4.b {
    public final androidx.appcompat.widget.PopupMenu a;

    public a(androidx.appcompat.widget.PopupMenu menu) {
        kotlin.jvm.internal.p.g((Object) menu, "menu");
        this.a = menu;
    }

    public void show() {
        androidx.appcompat.widget.PopupMenu popupMenu = this.a;
        popupMenu.show();
    }
}
