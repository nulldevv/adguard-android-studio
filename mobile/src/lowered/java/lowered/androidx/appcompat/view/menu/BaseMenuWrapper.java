package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.BaseMenuWrapper */
public final class BaseMenuWrapper {
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mMenuItems;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mSubMenus;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mContext = arg1;
        return;
    }

    /** getMenuItemWrapper(Landroid/view/MenuItem;)Landroid/view/MenuItem; */
    public static Object getMenuItemWrapper(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.collection.SimpleArrayMap.$allocate();
                    ((api.androidx.collection.SimpleArrayMap) o0).$init();
                    ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems = o0;
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.MenuItem.class);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.appcompat.view.menu.MenuItemWrapperICS.$allocate();
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mContext;
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) o0).$init(o1, arg1);
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 5:
                    return o0;
                case 6:
                    return arg1;
            }
        }
    }

    /** getSubMenuWrapper(Landroid/view/SubMenu;)Landroid/view/SubMenu; */
    public static Object getSubMenuWrapper(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportSubMenu ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportSubMenu.class);
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mSubMenus;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.collection.SimpleArrayMap.$allocate();
                    ((api.androidx.collection.SimpleArrayMap) o0).$init();
                    ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mSubMenus = o0;
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mSubMenus;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.SubMenu.class);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.appcompat.view.menu.SubMenuWrapperICS.$allocate();
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mContext;
                    ((api.androidx.appcompat.view.menu.SubMenuWrapperICS) o0).$init(o1, arg1);
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mSubMenus;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 5:
                    return o0;
                case 6:
                    return arg1;
            }
        }
    }

    /** internalClear()V */
    public static void internalClear(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SimpleArrayMap) o0).clear();
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mSubMenus;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.collection.SimpleArrayMap) o0).clear();
                case 4:
                    return;
            }
        }
    }

    /** internalRemoveGroup(I)V */
    public static void internalRemoveGroup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    i1 = ((api.androidx.collection.SimpleArrayMap) o1).size();
                    if (i0 >= i1) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o1).keyAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.internal.view.SupportMenuItem.class);
                    i1 = ((api.android.view.MenuItem) o1).getGroupId();
                    if (i1 != arg1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    ((api.androidx.collection.SimpleArrayMap) o1).removeAt(i0);
                    i0 = i0 + -1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** internalRemoveItem(I)V */
    public static void internalRemoveItem(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    i1 = ((api.androidx.collection.SimpleArrayMap) o1).size();
                    if (i0 >= i1) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o1).keyAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.internal.view.SupportMenuItem.class);
                    i1 = ((api.android.view.MenuItem) o1).getItemId();
                    if (i1 != arg1) { block = 6; continue; }
                case 5:
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mMenuItems;
                    ((api.androidx.collection.SimpleArrayMap) oA1).removeAt(i0);
                    block = 7; continue;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }
}
