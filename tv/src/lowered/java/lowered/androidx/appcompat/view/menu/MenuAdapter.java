package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.MenuAdapter */
public final class MenuAdapter {
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mAdapterMenu;
    public int mExpandedIndex;
    public boolean mForceShowIcon;
    /** Landroid/view/LayoutInflater; */
    public Object mInflater;
    public int mItemLayoutRes;
    public boolean mOverflowOnly;

    /** <init>(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/LayoutInflater;ZI)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        ((api.android.widget.BaseAdapter) self).$init();
        i0 = -1;
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).mExpandedIndex = i0;
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).mOverflowOnly = arg3;
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).mInflater = arg2;
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu = arg1;
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).mItemLayoutRes = arg4;
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).findExpandedIndex();
        return;
    }

    /** findExpandedIndex()V */
    public static void findExpandedIndex(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getExpandedItem();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o1).getNonActionItems();
                    i2 = ((api.java.util.ArrayList) o1).size();
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i2) { block = 6; continue; }
                case 3:
                    o4 = ((api.java.util.ArrayList) o1).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    if (o4 != o0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.view.menu.MenuAdapter) self).mExpandedIndex = i3;
                    return;
                case 5:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 6:
                    i0 = -1;
                    ((api.androidx.appcompat.view.menu.MenuAdapter) self).mExpandedIndex = i0;
                    return;
            }
        }
    }

    /** getAdapterMenu()Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object getAdapterMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
        return o0;
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mOverflowOnly;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getNonActionItems();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getVisibleItems();
                case 3:
                    i1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mExpandedIndex;
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    return i0;
                case 5:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                    return i0;
            }
        }
    }

    /** getForceShowIcon()Z */
    public static int getForceShowIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mForceShowIcon;
        return i0;
    }

    /** getItem(I)Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mOverflowOnly;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getNonActionItems();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getVisibleItems();
                case 3:
                    i1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mExpandedIndex;
                    if (i1 < 0) { block = 6; continue; }
                case 4:
                    if (arg1 < i1) { block = 6; continue; }
                case 5:
                    arg1 = arg1 + 1;
                case 6:
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    return oA1;
            }
        }
    }

    /** getItem(I)Ljava/lang/Object; */
    public static Object getItem$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).getItem(arg1);
        return oA1;
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg1;
        return l0;
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mInflater;
                    i1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mItemLayoutRes;
                    arg2 = ((api.android.view.LayoutInflater) arg2).inflate(i1, arg3, i0);
                case 2:
                    arg3 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).getItem(arg1);
                    iA3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg3).getGroupId();
                    i1 = arg1 + -1;
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).getItem(i1);
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o1).getGroupId();
                    block = 5; continue;
                case 4:
                    i1 = iA3;
                case 5:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.ListMenuItemView.class);
                    o3 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mAdapterMenu;
                    i3 = ((api.androidx.appcompat.view.menu.MenuBuilder) o3).isGroupDividerEnabled();
                    i4 = 1;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    if (iA3 == i1) { block = 8; continue; }
                case 7:
                    iA3 = i4;
                    block = 9; continue;
                case 8:
                    iA3 = i0;
                case 9:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) o2).setGroupDividerEnabled(iA3);
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.appcompat.view.menu.MenuView$ItemView.class);
                    i1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).mForceShowIcon;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.appcompat.view.menu.ListMenuItemView) o2).setForceShowIcon(i4);
                case 11:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuAdapter) self).getItem(arg1);
                    ((api.androidx.appcompat.view.menu.MenuView$ItemView) arg3).initialize(oA1, i0);
                    return arg2;
            }
        }
    }

    /** notifyDataSetChanged()V */
    public static void notifyDataSetChanged(Object self) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).findExpandedIndex();
        ((api.android.widget.BaseAdapter) self).$parent$notifyDataSetChanged();
        return;
    }

    /** setForceShowIcon(Z)V */
    public static void setForceShowIcon(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuAdapter) self).mForceShowIcon = arg1;
        return;
    }
}
