package androidx.appcompat.view.menu;

/** ShowableListMenu.java */
public interface ShowableListMenu {
    void dismiss();

    android.widget.ListView getListView();

    boolean isShowing();

    void show();
}
