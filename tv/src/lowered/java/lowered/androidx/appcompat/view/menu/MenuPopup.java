package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.MenuPopup */
public abstract class MenuPopup {
    /** Landroid/graphics/Rect; */
    public Object mEpicenterBounds;

    /** addMenu(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public abstract void addMenu(Object arg1);

    /** setAnchorView(Landroid/view/View;)V */
    public abstract void setAnchorView(Object arg1);

    /** setForceShowIcon(Z)V */
    public abstract void setForceShowIcon(boolean arg1);

    /** setGravity(I)V */
    public abstract void setGravity(int arg1);

    /** setHorizontalOffset(I)V */
    public abstract void setHorizontalOffset(int arg1);

    /** setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V */
    public abstract void setOnDismissListener(Object arg1);

    /** setShowTitle(Z)V */
    public abstract void setShowTitle(boolean arg1);

    /** setVerticalOffset(I)V */
    public abstract void setVerticalOffset(int arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** measureIndividualMenuWidth(Landroid/widget/ListAdapter;Landroid/view/ViewGroup;Landroid/content/Context;I)I */
    public static int measureIndividualMenuWidth(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i0);
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i0);
                    i3 = ((api.android.widget.Adapter) arg1).getCount();
                    i4 = 0;
                    o4 = null;
                    i5 = i0;
                    i6 = i5;
                    o7 = o4;
                case 1:
                    if (i0 >= i3) { block = 11; continue; }
                case 2:
                    i8 = ((api.android.widget.Adapter) arg1).getItemViewType(i0);
                    if (i8 == i6) { block = 4; continue; }
                case 3:
                    o7 = o4;
                    i6 = i8;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = api.android.widget.FrameLayout.$allocate();
                    ((api.android.widget.FrameLayout) arg2).$init(arg3);
                case 6:
                    o7 = ((api.android.widget.Adapter) arg1).getView(i0, o7, arg2);
                    ((api.android.view.View) o7).measure(i1, i2);
                    i8 = ((api.android.view.View) o7).getMeasuredWidth();
                    if (i8 < arg4) { block = 8; continue; }
                case 7:
                    return arg4;
                case 8:
                    if (i8 <= i5) { block = 10; continue; }
                case 9:
                    i5 = i8;
                case 10:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 11:
                    return i5;
            }
        }
    }

    /** shouldPreserveIconSpacing(Landroidx/appcompat/view/menu/MenuBuilder;)Z */
    public static int shouldPreserveIconSpacing(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).getItem(i2);
                    i4 = ((api.android.view.MenuItem) o3).isVisible();
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.android.view.MenuItem) o3).getIcon();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i1 = 1;
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** toMenuAdapter(Landroid/widget/ListAdapter;)Landroidx/appcompat/view/menu/MenuAdapter; */
    public static Object toMenuAdapter(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.widget.HeaderViewListAdapter ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.HeaderViewListAdapter.class);
                    arg1 = ((api.android.widget.HeaderViewListAdapter) arg1).getWrappedAdapter();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuAdapter.class);
                    return arg1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuAdapter.class);
                    return arg1;
            }
        }
    }

    /** closeMenuOnSubMenuOpened()Z */
    public static int closeMenuOnSubMenuOpened(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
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

    /** getEpicenterBounds()Landroid/graphics/Rect; */
    public static Object getEpicenterBounds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuPopup) self).mEpicenterBounds;
        return o0;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getMenuView(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/MenuView; */
    public static Object getMenuView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "MenuPopups manage their own views";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** initForMenu(Landroid/content/Context;Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initForMenu(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V */
    public static void onItemClick(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.widget.AdapterView) arg1).getAdapter();
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ListAdapter.class);
                    arg2 = api.androidx.appcompat.view.menu.MenuPopup.toMenuAdapter(arg1);
                    arg2 = ((api.androidx.appcompat.view.menu.MenuAdapter) arg2).mAdapterMenu;
                    arg1 = ((api.android.widget.Adapter) arg1).getItem(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.MenuItem.class);
                    arg3 = ((api.androidx.appcompat.view.menu.MenuPopup) self).closeMenuOnSubMenuOpened();
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                    block = 3; continue;
                case 2:
                    arg3 = 4;
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg2).performItemAction(arg1, self, arg3);
                    return;
            }
        }
    }

    /** setEpicenterBounds(Landroid/graphics/Rect;)V */
    public static void setEpicenterBounds(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuPopup) self).mEpicenterBounds = arg1;
        return;
    }
}
