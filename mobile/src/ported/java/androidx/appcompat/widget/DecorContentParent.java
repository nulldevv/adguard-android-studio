package androidx.appcompat.widget;

/** DecorContentParent.java */
public interface DecorContentParent {
    boolean canShowOverflowMenu();

    void dismissPopups();

    CharSequence getTitle();

    boolean hasIcon();

    boolean hasLogo();

    boolean hideOverflowMenu();

    void initFeature(int value);

    boolean isOverflowMenuShowPending();

    boolean isOverflowMenuShowing();

    void restoreToolbarHierarchyState(android.util.SparseArray sparseArray);

    void saveToolbarHierarchyState(android.util.SparseArray sparseArray);

    void setIcon(int value);

    void setIcon(android.graphics.drawable.Drawable drawable);

    void setLogo(int value);

    void setMenu(android.view.Menu menu, androidx.appcompat.view.menu.MenuPresenter$Callback callback);

    void setMenuPrepared();

    void setUiOptions(int value);

    void setWindowCallback(android.view.Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    boolean showOverflowMenu();
}
