package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
public final class AppCompatDelegateImpl$PanelFeatureState {
    int background;
    android.view.View createdPanelView;
    android.view.ViewGroup decorView;
    int featureId;
    android.os.Bundle frozenActionViewState;
    android.os.Bundle frozenMenuState;
    int gravity;
    boolean isHandled;
    boolean isOpen;
    boolean isPrepared;
    androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter;
    android.content.Context listPresenterContext;
    androidx.appcompat.view.menu.MenuBuilder menu;
    public boolean qwertyMode;
    boolean refreshDecorView;
    boolean refreshMenuContent;
    android.view.View shownPanelView;
    boolean wasLastOpen;
    int windowAnimations;
    int x;
    int y;

    public AppCompatDelegateImpl$PanelFeatureState(int value) {
        this.featureId = value;
        this.refreshDecorView = false;
    }

    public void applyFrozenState() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.menu;
        if (menuBuilder == null) {
            return;
        }
        android.os.Bundle bundle = this.frozenMenuState;
        if (bundle == null) {
            return;
        }
        menuBuilder.restorePresenterStates(bundle);
        this.frozenMenuState = null;
    }

    public void clearMenuPresenters() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.menu;
        if (menuBuilder == null) {
            this.listMenuPresenter = null;
            return;
        }
        androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter2 = this.listMenuPresenter;
        menuBuilder.removeMenuPresenter((androidx.appcompat.view.menu.MenuPresenter) listMenuPresenter2);
        this.listMenuPresenter = null;
    }

    public androidx.appcompat.view.menu.MenuView getListMenuView(androidx.appcompat.view.menu.MenuPresenter$Callback callback) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.menu;
        if (menuBuilder != null) {
            androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter2 = this.listMenuPresenter;
            if (listMenuPresenter2 != null) {
                androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter3 = this.listMenuPresenter;
                android.view.ViewGroup viewGroup = this.decorView;
                return listMenuPresenter3.getMenuView(viewGroup);
            }
            android.content.Context context = this.listPresenterContext;
            int value = androidx.appcompat.R.layout.abc_list_menu_item_layout;
            androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter4 = new androidx.appcompat.view.menu.ListMenuPresenter(context, value);
            this.listMenuPresenter = listMenuPresenter4;
            listMenuPresenter4.setCallback(callback);
            androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.menu;
            androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter5 = this.listMenuPresenter;
            menuBuilder2.addMenuPresenter((androidx.appcompat.view.menu.MenuPresenter) listMenuPresenter5);
            androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter6 = this.listMenuPresenter;
            android.view.ViewGroup viewGroup2 = this.decorView;
            return listMenuPresenter6.getMenuView(viewGroup2);
        }
        return null;
    }

    public boolean hasPanelItems() {
        android.view.View view = this.shownPanelView;
        if (view != null) {
            android.view.View view2 = this.createdPanelView;
            if (view2 == null) {
                androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter2 = this.listMenuPresenter;
                android.widget.ListAdapter listAdapter = listMenuPresenter2.getAdapter();
                int value = ((android.widget.Adapter) listAdapter).getCount();
                if (value <= 0) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public void onRestoreInstanceState(android.os.Parcelable parcelable) {
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState savedState = (androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState) parcelable;
        int value = savedState.featureId;
        this.featureId = value;
        boolean flag = savedState.isOpen;
        this.wasLastOpen = flag;
        android.os.Bundle bundle = savedState.menuState;
        this.frozenMenuState = bundle;
        this.shownPanelView = null;
        this.decorView = null;
    }

    public android.os.Parcelable onSaveInstanceState() {
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState savedState = new androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState();
        int value = this.featureId;
        savedState.featureId = value;
        boolean flag = this.isOpen;
        savedState.isOpen = flag;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.menu;
        if (menuBuilder == null) {
            return savedState;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        savedState.menuState = bundle;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.menu;
        menuBuilder2.savePresenterStates(bundle);
        return savedState;
    }

    public void setMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.menu;
        if (menuBuilder != menuBuilder2) {
            if (menuBuilder2 == null) {
                this.menu = menuBuilder;
                if (menuBuilder == null) {
                    return;
                }
                androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter2 = this.listMenuPresenter;
                if (listMenuPresenter2 == null) {
                    return;
                }
                menuBuilder.addMenuPresenter((androidx.appcompat.view.menu.MenuPresenter) listMenuPresenter2);
                return;
            }
            androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter3 = this.listMenuPresenter;
            menuBuilder2.removeMenuPresenter((androidx.appcompat.view.menu.MenuPresenter) listMenuPresenter3);
            this.menu = menuBuilder;
            if (menuBuilder == null) {
                return;
            }
            androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter4 = this.listMenuPresenter;
            if (listMenuPresenter4 == null) {
                return;
            }
            menuBuilder.addMenuPresenter((androidx.appcompat.view.menu.MenuPresenter) listMenuPresenter4);
            return;
        }
    }

    public void setStyle(android.content.Context context) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        android.content.res.Resources resources = context.getResources();
        android.content.res.Resources.Theme theme = resources.newTheme();
        android.content.res.Resources.Theme theme2 = context.getTheme();
        theme.setTo(theme2);
        int value = androidx.appcompat.R.attr.actionBarPopupTheme;
        theme.resolveAttribute(value, typedValue, true);
        int value2 = typedValue.resourceId;
        if (value2 == 0) {
            int value3 = androidx.appcompat.R.attr.panelMenuListTheme;
            theme.resolveAttribute(value3, typedValue, true);
            int value4 = typedValue.resourceId;
            if (value4 == 0) {
                int value5 = androidx.appcompat.R.style.Theme_AppCompat_CompactMenu;
                theme.applyStyle(value5, true);
                androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
                android.content.res.Resources.Theme theme3 = ((android.content.Context) contextThemeWrapper).getTheme();
                theme3.setTo(theme);
                this.listPresenterContext = contextThemeWrapper;
                int[] array = androidx.appcompat.R.styleable.AppCompatTheme;
                android.content.res.TypedArray typedArray = ((android.content.Context) contextThemeWrapper).obtainStyledAttributes(array);
                int value6 = androidx.appcompat.R.styleable.AppCompatTheme_panelBackground;
                int value7 = typedArray.getResourceId(value6, 0);
                this.background = value7;
                int value8 = androidx.appcompat.R.styleable.AppCompatTheme_android_windowAnimationStyle;
                int value9 = typedArray.getResourceId(value8, 0);
                this.windowAnimations = value9;
                typedArray.recycle();
                return;
            }
            theme.applyStyle(value4, true);
            androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper2 = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
            android.content.res.Resources.Theme theme4 = ((android.content.Context) contextThemeWrapper2).getTheme();
            theme4.setTo(theme);
            this.listPresenterContext = contextThemeWrapper2;
            int[] array2 = androidx.appcompat.R.styleable.AppCompatTheme;
            android.content.res.TypedArray typedArray2 = ((android.content.Context) contextThemeWrapper2).obtainStyledAttributes(array2);
            int value10 = androidx.appcompat.R.styleable.AppCompatTheme_panelBackground;
            int value11 = typedArray2.getResourceId(value10, 0);
            this.background = value11;
            int value12 = androidx.appcompat.R.styleable.AppCompatTheme_android_windowAnimationStyle;
            int value13 = typedArray2.getResourceId(value12, 0);
            this.windowAnimations = value13;
            typedArray2.recycle();
            return;
        }
        theme.applyStyle(value2, true);
        int value14 = androidx.appcompat.R.attr.panelMenuListTheme;
        theme.resolveAttribute(value14, typedValue, true);
        int value15 = typedValue.resourceId;
        if (value15 == 0) {
            int value16 = androidx.appcompat.R.style.Theme_AppCompat_CompactMenu;
            theme.applyStyle(value16, true);
            androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper3 = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
            android.content.res.Resources.Theme theme5 = ((android.content.Context) contextThemeWrapper3).getTheme();
            theme5.setTo(theme);
            this.listPresenterContext = contextThemeWrapper3;
            int[] array3 = androidx.appcompat.R.styleable.AppCompatTheme;
            android.content.res.TypedArray typedArray3 = ((android.content.Context) contextThemeWrapper3).obtainStyledAttributes(array3);
            int value17 = androidx.appcompat.R.styleable.AppCompatTheme_panelBackground;
            int value18 = typedArray3.getResourceId(value17, 0);
            this.background = value18;
            int value19 = androidx.appcompat.R.styleable.AppCompatTheme_android_windowAnimationStyle;
            int value20 = typedArray3.getResourceId(value19, 0);
            this.windowAnimations = value20;
            typedArray3.recycle();
            return;
        }
        theme.applyStyle(value15, true);
        androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper4 = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
        android.content.res.Resources.Theme theme6 = ((android.content.Context) contextThemeWrapper4).getTheme();
        theme6.setTo(theme);
        this.listPresenterContext = contextThemeWrapper4;
        int[] array4 = androidx.appcompat.R.styleable.AppCompatTheme;
        android.content.res.TypedArray typedArray4 = ((android.content.Context) contextThemeWrapper4).obtainStyledAttributes(array4);
        int value21 = androidx.appcompat.R.styleable.AppCompatTheme_panelBackground;
        int value22 = typedArray4.getResourceId(value21, 0);
        this.background = value22;
        int value23 = androidx.appcompat.R.styleable.AppCompatTheme_android_windowAnimationStyle;
        int value24 = typedArray4.getResourceId(value23, 0);
        this.windowAnimations = value24;
        typedArray4.recycle();
    }
}
