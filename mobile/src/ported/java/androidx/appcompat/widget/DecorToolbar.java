package androidx.appcompat.widget;

/** DecorToolbar.java */
public interface DecorToolbar {
    void animateToVisibility(int value);

    boolean canShowOverflowMenu();

    void collapseActionView();

    void dismissPopupMenus();

    android.content.Context getContext();

    android.view.View getCustomView();

    int getDisplayOptions();

    int getDropdownItemCount();

    int getDropdownSelectedPosition();

    int getHeight();

    android.view.Menu getMenu();

    int getNavigationMode();

    CharSequence getSubtitle();

    CharSequence getTitle();

    android.view.ViewGroup getViewGroup();

    int getVisibility();

    boolean hasEmbeddedTabs();

    boolean hasExpandedActionView();

    boolean hasIcon();

    boolean hasLogo();

    boolean hideOverflowMenu();

    void initIndeterminateProgress();

    void initProgress();

    boolean isOverflowMenuShowPending();

    boolean isOverflowMenuShowing();

    boolean isTitleTruncated();

    void restoreHierarchyState(android.util.SparseArray sparseArray);

    void saveHierarchyState(android.util.SparseArray sparseArray);

    void setBackgroundDrawable(android.graphics.drawable.Drawable drawable);

    void setCollapsible(boolean flag);

    void setCustomView(android.view.View view);

    void setDefaultNavigationContentDescription(int value);

    void setDefaultNavigationIcon(android.graphics.drawable.Drawable drawable);

    void setDisplayOptions(int value);

    void setDropdownParams(android.widget.SpinnerAdapter spinnerAdapter, android.widget.AdapterView.OnItemSelectedListener onItemSelectedListener);

    void setDropdownSelectedPosition(int value);

    void setEmbeddedTabView(androidx.appcompat.widget.ScrollingTabContainerView scrollingTabContainerView);

    void setHomeButtonEnabled(boolean flag);

    void setIcon(int value);

    void setIcon(android.graphics.drawable.Drawable drawable);

    void setLogo(int value);

    void setLogo(android.graphics.drawable.Drawable drawable);

    void setMenu(android.view.Menu menu, androidx.appcompat.view.menu.MenuPresenter$Callback callback);

    void setMenuCallbacks(androidx.appcompat.view.menu.MenuPresenter$Callback callback, androidx.appcompat.view.menu.MenuBuilder$Callback callback2);

    void setMenuPrepared();

    void setNavigationContentDescription(int value);

    void setNavigationContentDescription(CharSequence charSequence);

    void setNavigationIcon(int value);

    void setNavigationIcon(android.graphics.drawable.Drawable drawable);

    void setNavigationMode(int value);

    void setSubtitle(CharSequence charSequence);

    void setTitle(CharSequence charSequence);

    void setVisibility(int value);

    void setWindowCallback(android.view.Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    androidx.core.view.ViewPropertyAnimatorCompat setupAnimatorToVisibility(int value, long value2);

    boolean showOverflowMenu();
}
