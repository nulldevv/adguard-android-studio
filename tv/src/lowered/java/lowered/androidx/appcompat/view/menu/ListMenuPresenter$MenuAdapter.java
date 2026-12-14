package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter */
public final class ListMenuPresenter$MenuAdapter {
    public int mExpandedIndex;
    /** Landroidx/appcompat/view/menu/ListMenuPresenter; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/view/menu/ListMenuPresenter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0 = arg1;
        ((api.android.widget.BaseAdapter) self).$init();
        iA1 = -1;
        ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).mExpandedIndex = iA1;
        ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).findExpandedIndex();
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
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) o0).mMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getExpandedItem();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0;
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) o1).mMenu;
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
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).mExpandedIndex = i3;
                    return;
                case 5:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 6:
                    i0 = -1;
                    ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).mExpandedIndex = i0;
                    return;
            }
        }
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) o0).mMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getNonActionItems();
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0;
                    i1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) o1).mItemIndexOffset;
                    i0 = i0 - i1;
                    i1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).mExpandedIndex;
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = i0 + -1;
                    return i0;
            }
        }
    }

    /** getItem(I)Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) o0).mMenu;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getNonActionItems();
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0;
                    i1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) o1).mItemIndexOffset;
                    arg1 = arg1 + i1;
                    i1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).mExpandedIndex;
                    if (i1 < 0) { block = 3; continue; }
                case 1:
                    if (arg1 < i1) { block = 3; continue; }
                case 2:
                    arg1 = arg1 + 1;
                case 3:
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    return oA1;
            }
        }
    }

    /** getItem(I)Ljava/lang/Object; */
    public static Object getItem$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).getItem(arg1);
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
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).this$0;
                    o1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) arg2).mInflater;
                    iA2 = ((api.androidx.appcompat.view.menu.ListMenuPresenter) arg2).mItemLayoutRes;
                    arg2 = ((api.android.view.LayoutInflater) o1).inflate(iA2, arg3, i0);
                case 2:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.appcompat.view.menu.MenuView$ItemView.class);
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).getItem(arg1);
                    ((api.androidx.appcompat.view.menu.MenuView$ItemView) arg3).initialize(oA1, i0);
                    return arg2;
            }
        }
    }

    /** notifyDataSetChanged()V */
    public static void notifyDataSetChanged(Object self) throws Throwable {
        ((api.androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter) self).findExpandedIndex();
        ((api.android.widget.BaseAdapter) self).$parent$notifyDataSetChanged();
        return;
    }
}
