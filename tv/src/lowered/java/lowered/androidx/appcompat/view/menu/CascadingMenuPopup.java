package lowered.androidx.appcompat.view.menu;

/** CascadingMenuPopup.java (androidx.appcompat.view.menu.CascadingMenuPopup) */
public final class CascadingMenuPopup {
    public static final int HORIZ_POSITION_LEFT = 0;
    public static final int HORIZ_POSITION_RIGHT = 1;
    public static final int ITEM_LAYOUT = 0;
    public static final int SUBMENU_TIMEOUT_MS = 200;
    /** Landroid/view/View; */
    public Object mAnchorView;
    /** Landroid/view/View$OnAttachStateChangeListener; */
    public Object mAttachStateChangeListener;
    /** Landroid/content/Context; */
    public Object mContext;
    public int mDropDownGravity;
    public boolean mForceShowIcon;
    /** Landroid/view/ViewTreeObserver$OnGlobalLayoutListener; */
    public Object mGlobalLayoutListener;
    public boolean mHasXOffset;
    public boolean mHasYOffset;
    public int mLastPosition;
    /** Landroidx/appcompat/widget/MenuItemHoverListener; */
    public Object mMenuItemHoverListener;
    public int mMenuMaxWidth;
    /** Landroid/widget/PopupWindow$OnDismissListener; */
    public Object mOnDismissListener;
    public boolean mOverflowOnly;
    /** Ljava/util/List; */
    public Object mPendingMenus;
    public int mPopupStyleAttr;
    public int mPopupStyleRes;
    /** Landroidx/appcompat/view/menu/MenuPresenter$Callback; */
    public Object mPresenterCallback;
    public int mRawDropDownGravity;
    public boolean mShouldCloseImmediately;
    public boolean mShowTitle;
    /** Ljava/util/List; */
    public Object mShowingMenus;
    /** Landroid/view/View; */
    public Object mShownAnchorView;
    /** Landroid/os/Handler; */
    public Object mSubMenuHoverHandler;
    /** Landroid/view/ViewTreeObserver; */
    public Object mTreeObserver;
    public int mXOffset;
    public int mYOffset;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$layout.abc_cascading_menu_item_layout;
        api.androidx.appcompat.view.menu.CascadingMenuPopup.ITEM_LAYOUT = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/view/View;IIZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.androidx.appcompat.view.menu.MenuPopup) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPendingMenus = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus = o0;
        o0 = api.androidx.appcompat.view.menu.CascadingMenuPopup$1.$allocate();
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) o0).$init(self);
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mGlobalLayoutListener = o0;
        o0 = api.androidx.appcompat.view.menu.CascadingMenuPopup$2.$allocate();
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup$2) o0).$init(self);
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAttachStateChangeListener = o0;
        o0 = api.androidx.appcompat.view.menu.CascadingMenuPopup$3.$allocate();
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) o0).$init(self);
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mMenuItemHoverListener = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mRawDropDownGravity = i0;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mDropDownGravity = i0;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mContext = arg1;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAnchorView = arg2;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPopupStyleAttr = arg3;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPopupStyleRes = arg4;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mOverflowOnly = arg5;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mForceShowIcon = i0;
        iA2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).getInitialMenuPosition();
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mLastPosition = iA2;
        arg1 = ((api.android.content.Context) arg1).getResources();
        arg2 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
        iA2 = ((api.android.util.DisplayMetrics) arg2).widthPixels;
        iA2 = iA2 / 2;
        arg3 = api.androidx.appcompat.R$dimen.abc_config_prefDialogWidth;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(arg3);
        iA1 = api.java.lang.Math.max(iA2, iA1);
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mMenuMaxWidth = iA1;
        arg1 = api.android.os.Handler.$allocate();
        ((api.android.os.Handler) arg1).$init();
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mSubMenuHoverHandler = arg1;
        return;
    }

    /** createPopupWindow()Landroidx/appcompat/widget/MenuPopupWindow; */
    public static Object createPopupWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = api.androidx.appcompat.widget.MenuPopupWindow.$allocate();
        o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mContext;
        i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPopupStyleAttr;
        i3 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPopupStyleRes;
        i4 = 0;
        o4 = null;
        ((api.androidx.appcompat.widget.MenuPopupWindow) o0).$init(o1, o4, i2, i3);
        o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mMenuItemHoverListener;
        ((api.androidx.appcompat.widget.MenuPopupWindow) o0).setHoverListener(o1);
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setOnItemClickListener(self);
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setOnDismissListener(self);
        o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAnchorView;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setAnchorView(o1);
        i1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mDropDownGravity;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setDropDownGravity(i1);
        i1 = 1;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setModal(i1);
        i1 = 2;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setInputMethodMode(i1);
        return o0;
    }

    /** findIndexOfAddedMenu(Landroidx/appcompat/view/menu/MenuBuilder;)I */
    public static int findIndexOfAddedMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o2).menu;
                    if (arg1 != o2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** findMenuItemForSubmenu(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/view/menu/MenuBuilder;)Landroid/view/MenuItem; */
    public static Object findMenuItemForSubmenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).getItem(i1);
                    i3 = ((api.android.view.MenuItem) o2).hasSubMenu();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.android.view.MenuItem) o2).getSubMenu();
                    if (arg2 != o3) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findParentViewForSubmenu(Landroidx/appcompat/view/menu/CascadingMenuPopup$CascadingMenuInfo;Landroidx/appcompat/view/menu/MenuBuilder;)Landroid/view/View; */
    public static Object findParentViewForSubmenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) arg1).menu;
                    arg2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).findMenuItemForSubmenu(o0, arg2);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) arg1).getListView();
                    o1 = ((api.android.widget.ListView) arg1).getAdapter();
                    i2 = (o1 instanceof api.android.widget.HeaderViewListAdapter ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.android.widget.HeaderViewListAdapter.class);
                    i2 = ((api.android.widget.HeaderViewListAdapter) o1).getHeadersCount();
                    o1 = ((api.android.widget.HeaderViewListAdapter) o1).getWrappedAdapter();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.MenuAdapter.class);
                    block = 5; continue;
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.MenuAdapter.class);
                    i2 = i3;
                case 5:
                    i4 = ((api.androidx.appcompat.view.menu.MenuAdapter) o1).getCount();
                case 6:
                    i5 = -1;
                    if (i3 >= i4) { block = 10; continue; }
                case 7:
                    o6 = ((api.androidx.appcompat.view.menu.MenuAdapter) o1).getItem(i3);
                    if (arg2 != o6) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 10:
                    i3 = i5;
                case 11:
                    if (i3 != i5) { block = 13; continue; }
                case 12:
                    return o0;
                case 13:
                    i3 = i3 + i2;
                    iA2 = ((api.android.widget.AdapterView) arg1).getFirstVisiblePosition();
                    i3 = i3 - iA2;
                    if (i3 < 0) { block = 17; continue; }
                case 14:
                    iA2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i3 < iA2) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i3);
                    return arg1;
                case 17:
                    return o0;
            }
        }
    }

    /** getInitialMenuPosition()I */
    public static int getInitialMenuPosition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAnchorView;
                    i0 = ((api.android.view.View) o0).getLayoutDirection();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    return i1;
            }
        }
    }

    /** getNextMenuPosition(I)I */
    public static int getNextMenuPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).getListView();
                    i1 = 2;
                    o1 = new int[i1];
                    ((api.android.view.View) o0).getLocationOnScreen(o1);
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init();
                    o4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShownAnchorView;
                    ((api.android.view.View) o4).getWindowVisibleDisplayFrame(o3);
                    i4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mLastPosition;
                    i5 = 0;
                    o5 = null;
                    if (i4 != i2) { block = 4; continue; }
                case 1:
                    i1 = ((int[]) o1)[i5];
                    i0 = ((api.android.view.View) o0).getWidth();
                    i1 = i1 + i0;
                    i1 = i1 + arg1;
                    arg1 = ((api.android.graphics.Rect) o3).right;
                    if (i1 <= arg1) { block = 3; continue; }
                case 2:
                    return i5;
                case 3:
                    return i2;
                case 4:
                    i0 = ((int[]) o1)[i5];
                    i0 = i0 - arg1;
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i5;
            }
        }
    }

    /** showMenu(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void showMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mContext;
                    o0 = api.android.view.LayoutInflater.from(o0);
                    o1 = api.androidx.appcompat.view.menu.MenuAdapter.$allocate();
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mOverflowOnly;
                    i3 = api.androidx.appcompat.view.menu.CascadingMenuPopup.ITEM_LAYOUT;
                    ((api.androidx.appcompat.view.menu.MenuAdapter) o1).$init(arg1, o0, i2, i3);
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).isShowing();
                    i3 = 1;
                    if (i2 != 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mForceShowIcon;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuAdapter) o1).setForceShowIcon(i3);
                    block = 5; continue;
                case 3:
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).isShowing();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = api.androidx.appcompat.view.menu.MenuPopup.shouldPreserveIconSpacing(arg1);
                    ((api.androidx.appcompat.view.menu.MenuAdapter) o1).setForceShowIcon(i2);
                case 5:
                    o2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mContext;
                    i4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mMenuMaxWidth;
                    i5 = 0;
                    o5 = null;
                    i2 = api.androidx.appcompat.view.menu.MenuPopup.measureIndividualMenuWidth(o1, o5, o2, i4);
                    o4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).createPopupWindow();
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setAdapter(o1);
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setContentWidth(i2);
                    i1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mDropDownGravity;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setDropDownGravity(i1);
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i1 = ((api.java.util.List) o1).size();
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i6 = ((api.java.util.List) o1).size();
                    i6 = i6 - i3;
                    o1 = ((api.java.util.List) o1).get(i6);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o6 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).findParentViewForSubmenu(o1, arg1);
                    block = 8; continue;
                case 7:
                    o1 = o5;
                    o6 = o1;
                case 8:
                    i7 = 0;
                    o7 = null;
                    if (o6 == null) { block = 20; continue; }
                case 9:
                    ((api.androidx.appcompat.widget.MenuPopupWindow) o4).setTouchModal(i7);
                    ((api.androidx.appcompat.widget.MenuPopupWindow) o4).setEnterTransition(o5);
                    i8 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).getNextMenuPosition(i2);
                    if (i8 != i3) { block = 11; continue; }
                case 10:
                    i9 = i3;
                    block = 12; continue;
                case 11:
                    i9 = i7;
                case 12:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mLastPosition = i8;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setAnchorView(o6);
                    i8 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mDropDownGravity;
                    i10 = 5;
                    i8 = i8 & i10;
                    if (i8 != i10) { block = 16; continue; }
                case 13:
                    if (i9 == 0) { block = 15; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    i2 = ((api.android.view.View) o6).getWidth();
                    i2 = 0 - i2;
                    block = 19; continue;
                case 16:
                    if (i9 == 0) { block = 18; continue; }
                case 17:
                    i2 = ((api.android.view.View) o6).getWidth();
                    block = 19; continue;
                case 18:
                    i2 = 0 - i2;
                case 19:
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setHorizontalOffset(i2);
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setOverlapAnchor(i3);
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setVerticalOffset(i7);
                    block = 25; continue;
                case 20:
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mHasXOffset;
                    if (i2 == 0) { block = 22; continue; }
                case 21:
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mXOffset;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setHorizontalOffset(i2);
                case 22:
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mHasYOffset;
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    i2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mYOffset;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setVerticalOffset(i2);
                case 24:
                    o2 = ((api.androidx.appcompat.view.menu.MenuPopup) self).getEpicenterBounds();
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).setEpicenterBounds(o2);
                case 25:
                    o2 = api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.$allocate();
                    i3 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mLastPosition;
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o2).$init(o4, arg1, i3);
                    o3 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    ((api.java.util.List) o3).add(o2);
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).show();
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) o4).getListView();
                    ((api.android.view.View) o2).setOnKeyListener(self);
                    if (o1 != null) { block = 29; continue; }
                case 26:
                    i1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowTitle;
                    if (i1 == 0) { block = 29; continue; }
                case 27:
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).getHeaderTitle();
                    if (o1 == null) { block = 29; continue; }
                case 28:
                    i1 = api.androidx.appcompat.R$layout.abc_popup_menu_header_item_layout;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o2, i7);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    i1 = 0x1020016;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.android.view.View) o0).setEnabled(i7);
                    arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).getHeaderTitle();
                    ((api.android.widget.TextView) o1).setText(arg1);
                    ((api.android.widget.ListView) o2).addHeaderView(o0, o5, i7);
                    ((api.androidx.appcompat.widget.ListPopupWindow) o4).show();
                case 29:
                    return;
            }
        }
    }

    /** addMenu(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void addMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mContext;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).addMenuPresenter(self, o0);
                    i0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).isShowing();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).showMenu(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPendingMenus;
                    ((api.java.util.List) o0).add(arg1);
                case 3:
                    return;
            }
        }
    }

    /** closeMenuOnSubMenuOpened()Z */
    public static int closeMenuOnSubMenuOpened(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    o2 = new api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo[i0];
                    o1 = ((api.java.util.List) o1).toArray(o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo[].class);
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 6; continue; }
                case 3:
                    o2 = ((Object[]) o1)[i0];
                    o3 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o2).window;
                    i3 = ((api.androidx.appcompat.widget.ListPopupWindow) o3).isShowing();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o2).window;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o2).dismiss();
                case 5:
                    i0 = i0 + -1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** flagActionItems()Z */
    public static int flagActionItems(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getListView()Landroid/widget/ListView; */
    public static Object getListView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).getListView();
                case 3:
                    return o0;
            }
        }
    }

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).window;
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).isShowing();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** onCloseMenu(Landroidx/appcompat/view/menu/MenuBuilder;Z)V */
    public static void onCloseMenu(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).findIndexOfAddedMenu(arg1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = i0 + 1;
                    o2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i2 = ((api.java.util.List) o2).size();
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    o1 = ((api.java.util.List) o2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).close(i3);
                case 4:
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    o0 = ((api.java.util.List) o1).remove(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).removeMenuPresenter(self);
                    i1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShouldCloseImmediately;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).window;
                    ((api.androidx.appcompat.widget.MenuPopupWindow) o1).setExitTransition(o2);
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).window;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o1).setAnimationStyle(i3);
                case 6:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).window;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).dismiss();
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i4 = i0 + -1;
                    o1 = ((api.java.util.List) o1).get(i4);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    i1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o1).position;
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mLastPosition = i1;
                    block = 9; continue;
                case 8:
                    i1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).getInitialMenuPosition();
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mLastPosition = i1;
                case 9:
                    if (i0 != 0) { block = 17; continue; }
                case 10:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).dismiss();
                    oA2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPresenterCallback;
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) oA2).onCloseMenu(arg1, i0);
                case 12:
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mTreeObserver;
                    if (arg1 == null) { block = 16; continue; }
                case 13:
                    iA1 = ((api.android.view.ViewTreeObserver) arg1).isAlive();
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mTreeObserver;
                    oA2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mGlobalLayoutListener;
                    ((api.android.view.ViewTreeObserver) arg1).removeGlobalOnLayoutListener(oA2);
                case 15:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mTreeObserver = o2;
                case 16:
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShownAnchorView;
                    oA2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAttachStateChangeListener;
                    ((api.android.view.View) arg1).removeOnAttachStateChangeListener(oA2);
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mOnDismissListener;
                    ((api.android.widget.PopupWindow$OnDismissListener) arg1).onDismiss();
                    block = 19; continue;
                case 17:
                    if (arg2 == 0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    arg1 = ((api.java.util.List) arg1).get(i3);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) arg1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).close(i3);
                case 19:
                    return;
            }
        }
    }

    /** onDismiss()V */
    public static void onDismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o3).window;
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) o4).isShowing();
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o3).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).close(i1);
                case 8:
                    return;
            }
        }
    }

    /** onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z */
    public static int onKey(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.KeyEvent) arg3).getAction();
                    iA3 = 1;
                    if (iA1 != iA3) { block = 3; continue; }
                case 1:
                    iA1 = 82;
                    if (arg2 != iA1) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).dismiss();
                    return iA3;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onSubMenuSelected(Landroidx/appcompat/view/menu/SubMenuBuilder;)Z */
    public static int onSubMenuSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o3 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o1).menu;
                    if (arg1 != o3) { block = 1; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o1).getListView();
                    ((api.android.view.View) arg1).requestFocus();
                    return i2;
                case 4:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).hasVisibleItems();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).addMenu(arg1);
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPresenterCallback;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) o0).onOpenSubMenu(arg1);
                case 7:
                    return i2;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setAnchorView(Landroid/view/View;)V */
    public static void setAnchorView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAnchorView;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAnchorView = arg1;
                    i0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mRawDropDownGravity;
                    iA1 = ((api.android.view.View) arg1).getLayoutDirection();
                    iA1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i0, iA1);
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mDropDownGravity = iA1;
                case 2:
                    return;
            }
        }
    }

    /** setCallback(Landroidx/appcompat/view/menu/MenuPresenter$Callback;)V */
    public static void setCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPresenterCallback = arg1;
        return;
    }

    /** setForceShowIcon(Z)V */
    public static void setForceShowIcon(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mForceShowIcon = arg1;
        return;
    }

    /** setGravity(I)V */
    public static void setGravity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mRawDropDownGravity;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mRawDropDownGravity = arg1;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAnchorView;
                    i0 = ((api.android.view.View) o0).getLayoutDirection();
                    arg1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(arg1, i0);
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mDropDownGravity = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setHorizontalOffset(I)V */
    public static void setHorizontalOffset(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mHasXOffset = i0;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mXOffset = arg1;
        return;
    }

    /** setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V */
    public static void setOnDismissListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mOnDismissListener = arg1;
        return;
    }

    /** setShowTitle(Z)V */
    public static void setShowTitle(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowTitle = arg1;
        return;
    }

    /** setVerticalOffset(I)V */
    public static void setVerticalOffset(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mHasYOffset = i0;
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mYOffset = arg1;
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).isShowing();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPendingMenus;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).showMenu(o1);
                    block = 3; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mPendingMenus;
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAnchorView;
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShownAnchorView = o0;
                    if (o0 == null) { block = 12; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mTreeObserver;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = 1;
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mTreeObserver = o0;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mGlobalLayoutListener;
                    ((api.android.view.ViewTreeObserver) o0).addOnGlobalLayoutListener(o1);
                case 11:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShownAnchorView;
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mAttachStateChangeListener;
                    ((api.android.view.View) o0).addOnAttachStateChangeListener(o1);
                case 12:
                    return;
            }
        }
    }

    /** updateMenuView(Z)V */
    public static void updateMenuView(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) self).mShowingMenus;
                    oA1 = ((api.java.util.List) oA1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).getListView();
                    o0 = ((api.android.widget.ListView) o0).getAdapter();
                    o0 = api.androidx.appcompat.view.menu.MenuPopup.toMenuAdapter(o0);
                    ((api.androidx.appcompat.view.menu.MenuAdapter) o0).notifyDataSetChanged();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
