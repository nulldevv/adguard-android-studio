package lowered.androidx.appcompat.view.menu;

/** BaseMenuPresenter.java (androidx.appcompat.view.menu.BaseMenuPresenter) */
public abstract class BaseMenuPresenter {
    /** Landroidx/appcompat/view/menu/MenuPresenter$Callback; */
    public Object mCallback;
    /** Landroid/content/Context; */
    public Object mContext;
    public int mId;
    /** Landroid/view/LayoutInflater; */
    public Object mInflater;
    public int mItemLayoutRes;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;
    public int mMenuLayoutRes;
    /** Landroidx/appcompat/view/menu/MenuView; */
    public Object mMenuView;
    /** Landroid/content/Context; */
    public Object mSystemContext;
    /** Landroid/view/LayoutInflater; */
    public Object mSystemInflater;

    /** bindItemView(Landroidx/appcompat/view/menu/MenuItemImpl;Landroidx/appcompat/view/menu/MenuView$ItemView;)V */
    public abstract void bindItemView(Object arg1, Object arg2);

    /** <init>(Landroid/content/Context;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mSystemContext = arg1;
        arg1 = api.android.view.LayoutInflater.from(arg1);
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mSystemInflater = arg1;
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuLayoutRes = arg2;
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mItemLayoutRes = arg3;
        return;
    }

    /** addItemView(Landroid/view/View;I)V */
    public static void addItemView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.android.view.ViewGroup) o0).addView(arg1, arg2);
                    return;
            }
        }
    }

    /** collapseItemActionView(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int collapseItemActionView(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** createItemView(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/MenuView$ItemView; */
    public static Object createItemView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mSystemInflater;
        i1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mItemLayoutRes;
        i2 = 0;
        o2 = null;
        arg1 = ((api.android.view.LayoutInflater) o0).inflate(i1, arg1, i2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuView$ItemView.class);
        return arg1;
    }

    /** expandItemActionView(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int expandItemActionView(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** filterLeftoverView(Landroid/view/ViewGroup;I)Z */
    public static int filterLeftoverView(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.android.view.ViewGroup) arg1).removeViewAt(arg2);
        iA1 = 1;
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

    /** getCallback()Landroidx/appcompat/view/menu/MenuPresenter$Callback; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mCallback;
        return o0;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mId;
        return i0;
    }

    /** getItemView(Landroidx/appcompat/view/menu/MenuItemImpl;Landroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getItemView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.androidx.appcompat.view.menu.MenuView$ItemView ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.view.menu.MenuView$ItemView.class);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).createItemView(arg3);
                case 3:
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).bindItemView(arg1, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
                    return arg2;
            }
        }
    }

    /** getMenuView(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/MenuView; */
    public static Object getMenuView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mSystemInflater;
                    i1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuLayoutRes;
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.android.view.LayoutInflater) o0).inflate(i1, arg1, i2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuView.class);
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView = arg1;
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuView) arg1).initialize(o0);
                    iA1 = 1;
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).updateMenuView(iA1);
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    return arg1;
            }
        }
    }

    /** initForMenu(Landroid/content/Context;Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initForMenu(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mContext = arg1;
        arg1 = api.android.view.LayoutInflater.from(arg1);
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mInflater = arg1;
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu = arg2;
        return;
    }

    /** onCloseMenu(Landroidx/appcompat/view/menu/MenuBuilder;Z)V */
    public static void onCloseMenu(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) o0).onCloseMenu(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onSubMenuSelected(Landroidx/appcompat/view/menu/SubMenuBuilder;)Z */
    public static int onSubMenuSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mCallback;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                case 4:
                    iA1 = ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) o0).onOpenSubMenu(arg1);
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setCallback(Landroidx/appcompat/view/menu/MenuPresenter$Callback;)V */
    public static void setCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mCallback = arg1;
        return;
    }

    /** setId(I)V */
    public static void setId(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mId = arg1;
        return;
    }

    /** shouldIncludeItem(ILandroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int shouldIncludeItem(Object self, int arg1, Object arg2) throws Throwable {
        arg1 = 1;
        return arg1;
    }

    /** updateMenuView(Z)V */
    public static void updateMenuView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.ViewGroup.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 16; continue; }
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).flagActionItems();
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getVisibleItems();
                    i2 = ((api.java.util.ArrayList) o0).size();
                    i3 = i1;
                    i4 = i3;
                case 4:
                    if (i3 >= i2) { block = 15; continue; }
                case 5:
                    o5 = ((api.java.util.ArrayList) o0).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i6 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).shouldIncludeItem(i4, o5);
                    if (i6 == 0) { block = 14; continue; }
                case 6:
                    o6 = ((api.android.view.ViewGroup) oA1).getChildAt(i4);
                    i7 = (o6 instanceof api.androidx.appcompat.view.menu.MenuView$ItemView ? 1 : 0);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.androidx.appcompat.view.menu.MenuView$ItemView.class);
                    o7 = ((api.androidx.appcompat.view.menu.MenuView$ItemView) o7).getItemData();
                    block = 9; continue;
                case 8:
                    i7 = 0;
                    o7 = null;
                case 9:
                    o8 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).getItemView(o5, o6, oA1);
                    if (o5 == o7) { block = 11; continue; }
                case 10:
                    ((api.android.view.View) o8).setPressed(i1);
                    ((api.android.view.View) o8).jumpDrawablesToCurrentState();
                case 11:
                    if (o8 == o6) { block = 13; continue; }
                case 12:
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).addItemView(o8, i4);
                case 13:
                    i4 = i4 + 1;
                case 14:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 15:
                    i1 = i4;
                case 16:
                    i0 = ((api.android.view.ViewGroup) oA1).getChildCount();
                    if (i1 >= i0) { block = 19; continue; }
                case 17:
                    i0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).filterLeftoverView(oA1, i1);
                    if (i0 != 0) { block = 16; continue; }
                case 18:
                    i1 = i1 + 1;
                    block = 16; continue;
                case 19:
                    return;
            }
        }
    }
}
