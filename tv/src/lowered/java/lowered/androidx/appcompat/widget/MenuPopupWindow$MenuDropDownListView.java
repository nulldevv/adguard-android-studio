package lowered.androidx.appcompat.widget;

/** MenuPopupWindow.java (androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) */
public final class MenuPopupWindow$MenuDropDownListView {
    public int mAdvanceKey;
    /** Landroidx/appcompat/widget/MenuItemHoverListener; */
    public Object mHoverListener;
    /** Landroid/view/MenuItem; */
    public Object mHoveredMenuItem;
    public int mRetreatKey;

    /** <init>(Landroid/content/Context;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.DropDownListView) self).$init(arg1, arg2);
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    arg2 = 1;
                    iA1 = ((api.android.content.res.Configuration) arg1).getLayoutDirection();
                    i0 = 22;
                    i1 = 21;
                    if (arg2 != iA1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mAdvanceKey = i1;
                    ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mRetreatKey = i0;
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mAdvanceKey = i0;
                    ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mRetreatKey = i1;
                case 3:
                    return;
            }
        }
    }

    /** clearSelection()V */
    public static void clearSelection(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.android.widget.AdapterView) self).setSelection(i0);
        return;
    }

    /** hasFocus()Z */
    public static int hasFocus(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$hasFocus();
        return i0;
    }

    /** hasWindowFocus()Z */
    public static int hasWindowFocus(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$hasWindowFocus();
        return i0;
    }

    /** isFocused()Z */
    public static int isFocused(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$isFocused();
        return i0;
    }

    /** isInTouchMode()Z */
    public static int isInTouchMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$isInTouchMode();
        return i0;
    }

    /** lookForSelectablePosition(IZ)I */
    public static int lookForSelectablePosition(Object self, int arg1, int arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$lookForSelectablePosition(arg1, arg2);
        return arg1;
    }

    /** measureHeightOfChildrenCompat(IIIII)I */
    public static int measureHeightOfChildrenCompat(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$measureHeightOfChildrenCompat(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** onForwardedEvent(Landroid/view/MotionEvent;I)Z */
    public static int onForwardedEvent(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$onForwardedEvent(arg1, arg2);
        return iA1;
    }

    /** onHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int onHoverEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mHoverListener;
                    if (o0 == null) { block = 15; continue; }
                case 1:
                    o0 = ((api.android.widget.ListView) self).getAdapter();
                    i1 = (o0 instanceof api.android.widget.HeaderViewListAdapter ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.HeaderViewListAdapter.class);
                    i1 = ((api.android.widget.HeaderViewListAdapter) o0).getHeadersCount();
                    o0 = ((api.android.widget.HeaderViewListAdapter) o0).getWrappedAdapter();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuAdapter.class);
                    block = 4; continue;
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuAdapter.class);
                    i1 = 0;
                    o1 = null;
                case 4:
                    i2 = ((api.android.view.MotionEvent) arg1).getAction();
                    i3 = 10;
                    if (i2 == i3) { block = 9; continue; }
                case 5:
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i3 = (int) Float.intBitsToFloat(i3);
                    i2 = ((api.android.widget.AbsListView) self).pointToPosition(i2, i3);
                    i3 = -1;
                    if (i2 == i3) { block = 9; continue; }
                case 6:
                    i2 = i2 - i1;
                    if (i2 < 0) { block = 9; continue; }
                case 7:
                    i1 = ((api.androidx.appcompat.view.menu.MenuAdapter) o0).getCount();
                    if (i2 >= i1) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.appcompat.view.menu.MenuAdapter) o0).getItem(i2);
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    o2 = ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mHoveredMenuItem;
                    if (o2 == o1) { block = 15; continue; }
                case 11:
                    o0 = ((api.androidx.appcompat.view.menu.MenuAdapter) o0).getAdapterMenu();
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    o3 = ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mHoverListener;
                    ((api.androidx.appcompat.widget.MenuItemHoverListener) o3).onItemHoverExit(o0, o2);
                case 13:
                    ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mHoveredMenuItem = o1;
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    o2 = ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mHoverListener;
                    ((api.androidx.appcompat.widget.MenuItemHoverListener) o2).onItemHoverEnter(o0, o1);
                case 15:
                    iA1 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$onHoverEvent(arg1);
                    return iA1;
            }
        }
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.AdapterView) self).getSelectedView();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.ListMenuItemView.class);
                    i1 = 1;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mAdvanceKey;
                    if (arg1 != i2) { block = 6; continue; }
                case 2:
                    arg1 = ((api.android.view.View) o0).isEnabled();
                    if (arg1 == 0) { block = 5; continue; }
                case 3:
                    oA1 = ((api.androidx.appcompat.view.menu.ListMenuItemView) o0).getItemData();
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).hasSubMenu();
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.widget.AdapterView) self).getSelectedItemPosition();
                    l2 = ((api.android.widget.AdapterView) self).getSelectedItemId();
                    ((api.android.widget.AdapterView) self).performItemClick(o0, arg1, l2);
                case 5:
                    return i1;
                case 6:
                    if (o0 == null) { block = 12; continue; }
                case 7:
                    i0 = ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mRetreatKey;
                    if (arg1 != i0) { block = 12; continue; }
                case 8:
                    arg1 = -1;
                    ((api.android.widget.AdapterView) self).setSelection(arg1);
                    oA1 = ((api.android.widget.ListView) self).getAdapter();
                    iA2 = (oA1 instanceof api.android.widget.HeaderViewListAdapter ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    oA1 = bridge.Runtime.cast(oA1, api.android.widget.HeaderViewListAdapter.class);
                    oA1 = ((api.android.widget.HeaderViewListAdapter) oA1).getWrappedAdapter();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuAdapter.class);
                    block = 11; continue;
                case 10:
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuAdapter.class);
                case 11:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuAdapter) oA1).getAdapterMenu();
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).close(iA2);
                    return i1;
                case 12:
                    arg1 = ((api.android.view.View) self).$parent$onKeyDown(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.widget.DropDownListView) self).$parent$onTouchEvent(arg1);
        return iA1;
    }

    /** setHoverListener(Landroidx/appcompat/widget/MenuItemHoverListener;)V */
    public static void setHoverListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView) self).mHoverListener = arg1;
        return;
    }

    /** setSelector(Landroid/graphics/drawable/Drawable;)V */
    public static void setSelector(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.DropDownListView) self).$parent$setSelector(arg1);
        return;
    }
}
