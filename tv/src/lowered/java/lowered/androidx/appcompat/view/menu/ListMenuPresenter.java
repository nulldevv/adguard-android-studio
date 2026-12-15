package lowered.androidx.appcompat.view.menu;

/** ListMenuPresenter.java (androidx.appcompat.view.menu.ListMenuPresenter) */
public final class ListMenuPresenter {
    public static final String TAG = "ListMenuPresenter";
    public static final String VIEWS_TAG = "android:menu:list";
    /** Landroidx/appcompat/view/menu/ListMenuPresenter$MenuAdapter; */
    public Object mAdapter;
    /** Landroidx/appcompat/view/menu/MenuPresenter$Callback; */
    public Object mCallback;
    /** Landroid/content/Context; */
    public Object mContext;
    public int mId;
    /** Landroid/view/LayoutInflater; */
    public Object mInflater;
    public int mItemIndexOffset;
    public int mItemLayoutRes;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;
    /** Landroidx/appcompat/view/menu/ExpandedMenuView; */
    public Object mMenuView;
    public int mThemeRes;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mItemLayoutRes = arg1;
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mThemeRes = arg2;
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).$init(arg2, i0);
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mContext = arg1;
        arg1 = api.android.view.LayoutInflater.from(arg1);
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mInflater = arg1;
        return;
    }

    /** collapseItemActionView(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int collapseItemActionView(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** expandItemActionView(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int expandItemActionView(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** flagActionItems()Z */
    public static int flagActionItems(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getAdapter()Landroid/widget/ListAdapter; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.$allocate();
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) o0).$init(self);
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter;
                    return o0;
            }
        }
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mId;
        return i0;
    }

    /** getItemIndexOffset()I */
    public static int getItemIndexOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mItemIndexOffset;
        return i0;
    }

    /** getMenuView(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/MenuView; */
    public static Object getMenuView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mInflater;
                    i1 = api.androidx.appcompat.R$layout.abc_expanded_menu_layout;
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.android.view.LayoutInflater) o0).inflate(i1, arg1, i2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.ExpandedMenuView.class);
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView = arg1;
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.$allocate();
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) arg1).$init(self);
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter = arg1;
                case 3:
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter;
                    ((api.android.widget.AbsListView) arg1).setAdapter(o0);
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    ((api.android.widget.AdapterView) arg1).setOnItemClickListener(self);
                case 4:
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    return arg1;
            }
        }
    }

    /** initForMenu(Landroid/content/Context;Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initForMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mThemeRes;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.ContextThemeWrapper.$allocate();
                    i1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mThemeRes;
                    ((api.android.view.ContextThemeWrapper) o0).$init(arg1, i1);
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mContext = o0;
                    arg1 = api.android.view.LayoutInflater.from(o0);
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mInflater = arg1;
                    block = 5; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mContext;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mContext = arg1;
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mInflater;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.android.view.LayoutInflater.from(arg1);
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mInflater = arg1;
                case 5:
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenu = arg2;
                    arg1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) arg1).notifyDataSetChanged();
                case 7:
                    return;
            }
        }
    }

    /** onCloseMenu(Landroidx/appcompat/view/menu/MenuBuilder;Z)V */
    public static void onCloseMenu(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) o0).onCloseMenu(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V */
    public static void onItemClick(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        Object oA3 = null;
        arg1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenu;
        arg2 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter;
        arg2 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) arg2).getItem(arg3);
        arg3 = 0;
        oA3 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).performItemAction(arg2, self, arg3);
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).restoreHierarchyState(arg1);
        return;
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).saveHierarchyState(o0);
                    return o0;
            }
        }
    }

    /** onSubMenuSelected(Landroidx/appcompat/view/menu/SubMenuBuilder;)Z */
    public static int onSubMenuSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).hasVisibleItems();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = api.androidx.appcompat.view.menu.MenuDialogHelper.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuDialogHelper) o0).$init(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.view.menu.MenuDialogHelper) o0).show(o1);
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mCallback;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) o0).onOpenSubMenu(arg1);
                case 4:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** restoreHierarchyState(Landroid/os/Bundle;)V */
    public static void restoreHierarchyState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android:menu:list";
                    arg1 = ((api.android.os.Bundle) arg1).getSparseParcelableArray(o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    ((api.android.view.View) o0).restoreHierarchyState(arg1);
                case 2:
                    return;
            }
        }
    }

    /** saveHierarchyState(Landroid/os/Bundle;)V */
    public static void saveHierarchyState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o0).$init();
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o1).saveHierarchyState(o0);
                case 2:
                    o1 = "android:menu:list";
                    ((api.android.os.Bundle) arg1).putSparseParcelableArray(o1, o0);
                    return;
            }
        }
    }

    /** setCallback(Landroidx/appcompat/view/menu/MenuPresenter$Callback;)V */
    public static void setCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mCallback = arg1;
        return;
    }

    /** setId(I)V */
    public static void setId(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mId = arg1;
        return;
    }

    /** setItemIndexOffset(I)V */
    public static void setItemIndexOffset(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mItemIndexOffset = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mMenuView;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).updateMenuView(arg1);
                case 2:
                    return;
            }
        }
    }

    /** updateMenuView(Z)V */
    public static void updateMenuView(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) self).mAdapter;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) oA1).notifyDataSetChanged();
                case 2:
                    return;
            }
        }
    }
}
