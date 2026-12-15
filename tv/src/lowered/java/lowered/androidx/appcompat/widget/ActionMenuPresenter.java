package lowered.androidx.appcompat.widget;

/** ActionMenuPresenter.java (androidx.appcompat.widget.ActionMenuPresenter) */
public final class ActionMenuPresenter {
    public static final String TAG = "ActionMenuPresenter";
    /** Landroid/util/SparseBooleanArray; */
    public Object mActionButtonGroups;
    /** Landroidx/appcompat/widget/ActionMenuPresenter$ActionButtonSubmenu; */
    public Object mActionButtonPopup;
    public int mActionItemWidthLimit;
    public boolean mExpandedActionViewsExclusive;
    public int mMaxItems;
    public boolean mMaxItemsSet;
    public int mMinCellSize;
    public int mOpenSubMenuId;
    /** Landroidx/appcompat/widget/ActionMenuPresenter$OverflowMenuButton; */
    public Object mOverflowButton;
    /** Landroidx/appcompat/widget/ActionMenuPresenter$OverflowPopup; */
    public Object mOverflowPopup;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mPendingOverflowIcon;
    public boolean mPendingOverflowIconSet;
    /** Landroidx/appcompat/widget/ActionMenuPresenter$ActionMenuPopupCallback; */
    public Object mPopupCallback;
    /** Landroidx/appcompat/widget/ActionMenuPresenter$PopupPresenterCallback; */
    public Object mPopupPresenterCallback;
    /** Landroidx/appcompat/widget/ActionMenuPresenter$OpenOverflowRunnable; */
    public Object mPostedOpenRunnable;
    public boolean mReserveOverflow;
    public boolean mReserveOverflowSet;
    public boolean mStrictWidthLimit;
    public int mWidthLimit;
    public boolean mWidthLimitSet;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.appcompat.R$layout.abc_action_menu_layout;
        i1 = api.androidx.appcompat.R$layout.abc_action_menu_item_layout;
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$init(arg1, i0, i1);
        arg1 = api.android.util.SparseBooleanArray.$allocate();
        ((api.android.util.SparseBooleanArray) arg1).$init();
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mActionButtonGroups = arg1;
        arg1 = api.androidx.appcompat.widget.ActionMenuPresenter$PopupPresenterCallback.$allocate();
        ((api.androidx.appcompat.widget.ActionMenuPresenter$PopupPresenterCallback) arg1).$init(self);
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPopupPresenterCallback = arg1;
        return;
    }

    /** access$000(Landroidx/appcompat/widget/ActionMenuPresenter;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) arg1).mMenu;
        return arg1;
    }

    /** access$100(Landroidx/appcompat/widget/ActionMenuPresenter;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) arg1).mMenu;
        return arg1;
    }

    /** access$200(Landroidx/appcompat/widget/ActionMenuPresenter;)Landroidx/appcompat/view/menu/MenuView; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) arg1).mMenuView;
        return arg1;
    }

    /** access$300(Landroidx/appcompat/widget/ActionMenuPresenter;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) arg1).mMenu;
        return arg1;
    }

    /** access$400(Landroidx/appcompat/widget/ActionMenuPresenter;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object access$400(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) arg1).mMenu;
        return arg1;
    }

    /** access$500(Landroidx/appcompat/widget/ActionMenuPresenter;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object access$500(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) arg1).mMenu;
        return arg1;
    }

    /** access$600(Landroidx/appcompat/widget/ActionMenuPresenter;)Landroidx/appcompat/view/menu/MenuView; */
    public static Object access$600(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) arg1).mMenuView;
        return arg1;
    }

    /** findViewForItem(Landroid/view/MenuItem;)Landroid/view/View; */
    public static Object findViewForItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i2) { block = 8; continue; }
                case 4:
                    o4 = ((api.android.view.ViewGroup) o0).getChildAt(i3);
                    i5 = (o4 instanceof api.androidx.appcompat.view.menu.MenuView$ItemView ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.view.menu.MenuView$ItemView.class);
                    o5 = ((api.androidx.appcompat.view.menu.MenuView$ItemView) o5).getItemData();
                    if (o5 != arg1) { block = 7; continue; }
                case 6:
                    return o4;
                case 7:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** bindItemView(Landroidx/appcompat/view/menu/MenuItemImpl;Landroidx/appcompat/view/menu/MenuView$ItemView;)V */
    public static void bindItemView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuView$ItemView) arg2).initialize(arg1, i0);
                    arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.ActionMenuView.class);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.view.menu.ActionMenuItemView.class);
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) arg2).setItemInvoker(arg1);
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPopupCallback;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback.$allocate();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback) arg1).$init(self);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPopupCallback = arg1;
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPopupCallback;
                    ((api.androidx.appcompat.view.menu.ActionMenuItemView) arg2).setPopupCallback(arg1);
                    return;
            }
        }
    }

    /** dismissPopupMenus()Z */
    public static int dismissPopupMenus(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).hideOverflowMenu();
        i1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).hideSubMenus();
        i0 = i0 | i1;
        return i0;
    }

    /** filterLeftoverView(Landroid/view/ViewGroup;I)Z */
    public static int filterLeftoverView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.ViewGroup) arg1).getChildAt(arg2);
                    o1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$filterLeftoverView(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** flagActionItems()Z */
    public static int flagActionItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o13 = null, o14 = null, o15 = null, o18 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) o0).mMenu;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o1).getVisibleItems();
                    i4 = ((api.java.util.ArrayList) o1).size();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                    i4 = i3;
                case 3:
                    i5 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mMaxItems;
                    i6 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mActionItemWidthLimit;
                    i7 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i3);
                    o8 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) o0).mMenuView;
                    o8 = bridge.Runtime.cast(o8, api.android.view.ViewGroup.class);
                    i9 = i3;
                    i10 = i9;
                    i11 = i10;
                    i12 = i11;
                case 4:
                    if (i9 >= i4) { block = 14; continue; }
                case 5:
                    o14 = ((api.java.util.ArrayList) o1).get(i9);
                    o14 = bridge.Runtime.cast(o14, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i15 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o14).requiresActionButton();
                    if (i15 == 0) { block = 7; continue; }
                case 6:
                    i11 = i11 + 1;
                    block = 10; continue;
                case 7:
                    i15 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o14).requestsActionButton();
                    if (i15 == 0) { block = 9; continue; }
                case 8:
                    i12 = i12 + 1;
                    block = 10; continue;
                case 9:
                    i10 = 1;
                case 10:
                    i13 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mExpandedActionViewsExclusive;
                    if (i13 == 0) { block = 13; continue; }
                case 11:
                    i13 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o14).isActionViewExpanded();
                    if (i13 == 0) { block = 13; continue; }
                case 12:
                    i5 = i3;
                case 13:
                    i9 = i9 + 1;
                    block = 4; continue;
                case 14:
                    i9 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mReserveOverflow;
                    if (i9 == 0) { block = 18; continue; }
                case 15:
                    if (i10 != 0) { block = 17; continue; }
                case 16:
                    i12 = i12 + i11;
                    if (i12 <= i5) { block = 18; continue; }
                case 17:
                    i5 = i5 + -1;
                case 18:
                    i5 = i5 - i11;
                    o9 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mActionButtonGroups;
                    ((api.android.util.SparseBooleanArray) o9).clear();
                    i10 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mStrictWidthLimit;
                    if (i10 == 0) { block = 20; continue; }
                case 19:
                    i10 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mMinCellSize;
                    i11 = i6 / i10;
                    i12 = i6 % i10;
                    i12 = i12 / i11;
                    i10 = i10 + i12;
                    block = 21; continue;
                case 20:
                    i10 = i3;
                    i11 = i10;
                case 21:
                    i12 = i3;
                    i14 = i12;
                case 22:
                    if (i12 >= i4) { block = 71; continue; }
                case 23:
                    o15 = ((api.java.util.ArrayList) o1).get(i12);
                    o15 = bridge.Runtime.cast(o15, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i16 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o15).requiresActionButton();
                    if (i16 == 0) { block = 32; continue; }
                case 24:
                    o13 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).getItemView(o15, o2, o8);
                    i2 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mStrictWidthLimit;
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    i2 = api.androidx.appcompat.widget.ActionMenuView.measureChildForCells(o13, i10, i11, i7, i3);
                    i11 = i11 - i2;
                    block = 27; continue;
                case 26:
                    ((api.android.view.View) o13).measure(i7, i7);
                case 27:
                    i2 = ((api.android.view.View) o13).getMeasuredWidth();
                    i6 = i6 - i2;
                    if (i14 != 0) { block = 29; continue; }
                case 28:
                    i14 = i2;
                case 29:
                    i2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o15).getGroupId();
                    i13 = 1;
                    if (i2 == 0) { block = 31; continue; }
                case 30:
                    ((api.android.util.SparseBooleanArray) o9).put(i2, i13);
                case 31:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o15).setIsActionButton(i13);
                    i0 = i3;
                    i17 = i4;
                    block = 70; continue;
                case 32:
                    i2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o15).requestsActionButton();
                    if (i2 == 0) { block = 69; continue; }
                case 33:
                    i2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o15).getGroupId();
                    i13 = ((api.android.util.SparseBooleanArray) o9).get(i2);
                    if (i5 > 0) { block = 35; continue; }
                case 34:
                    if (i13 == 0) { block = 39; continue; }
                case 35:
                    if (i6 <= 0) { block = 39; continue; }
                case 36:
                    i3 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mStrictWidthLimit;
                    if (i3 == 0) { block = 38; continue; }
                case 37:
                    if (i11 <= 0) { block = 39; continue; }
                case 38:
                    i3 = 1;
                    block = 40; continue;
                case 39:
                    i3 = 0;
                    o3 = null;
                case 40:
                    i18 = i3;
                    i17 = i4;
                    if (i3 == 0) { block = 55; continue; }
                case 41:
                    i3 = 0;
                    o3 = null;
                    o4 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).getItemView(o15, o3, o8);
                    i3 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mStrictWidthLimit;
                    if (i3 == 0) { block = 45; continue; }
                case 42:
                    i3 = 0;
                    o3 = null;
                    i19 = api.androidx.appcompat.widget.ActionMenuView.measureChildForCells(o4, i10, i11, i7, i3);
                    i11 = i11 - i19;
                    if (i19 != 0) { block = 44; continue; }
                case 43:
                    i18 = 0;
                    o18 = null;
                case 44:
                    i3 = i18;
                    block = 46; continue;
                case 45:
                    ((api.android.view.View) o4).measure(i7, i7);
                    block = 44; continue;
                case 46:
                    i4 = ((api.android.view.View) o4).getMeasuredWidth();
                    i6 = i6 - i4;
                    if (i14 != 0) { block = 48; continue; }
                case 47:
                    i14 = i4;
                case 48:
                    i4 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mStrictWidthLimit;
                    if (i4 == 0) { block = 53; continue; }
                case 49:
                    if (i6 < 0) { block = 51; continue; }
                case 50:
                    i4 = 1;
                    block = 52; continue;
                case 51:
                    i4 = 0;
                    o4 = null;
                case 52:
                    i3 = i3 & i4;
                    block = 55; continue;
                case 53:
                    i4 = i6 + i14;
                    if (i4 <= 0) { block = 51; continue; }
                case 54:
                    block = 50; continue;
                case 55:
                    if (i3 == 0) { block = 58; continue; }
                case 56:
                    if (i2 == 0) { block = 58; continue; }
                case 57:
                    i4 = 1;
                    ((api.android.util.SparseBooleanArray) o9).put(i2, i4);
                    block = 66; continue;
                case 58:
                    if (i13 == 0) { block = 66; continue; }
                case 59:
                    i4 = 0;
                    o4 = null;
                    ((api.android.util.SparseBooleanArray) o9).put(i2, i4);
                    i4 = 0;
                    o4 = null;
                case 60:
                    if (i4 >= i12) { block = 66; continue; }
                case 61:
                    o13 = ((api.java.util.ArrayList) o1).get(i4);
                    o13 = bridge.Runtime.cast(o13, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o13).getGroupId();
                    if (i0 != i2) { block = 65; continue; }
                case 62:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o13).isActionButton();
                    if (i0 == 0) { block = 64; continue; }
                case 63:
                    i5 = i5 + 1;
                case 64:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o13).setIsActionButton(i0);
                case 65:
                    i4 = i4 + 1;
                    o0 = self;
                    block = 60; continue;
                case 66:
                    if (i3 == 0) { block = 68; continue; }
                case 67:
                    i5 = i5 + -1;
                case 68:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o15).setIsActionButton(i3);
                    i0 = 0;
                    o0 = null;
                    block = 70; continue;
                case 69:
                    i0 = i3;
                    i17 = i4;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o15).setIsActionButton(i0);
                case 70:
                    i12 = i12 + 1;
                    i3 = i0;
                    i4 = i17;
                    i2 = 0;
                    o2 = null;
                    o0 = self;
                    block = 22; continue;
                case 71:
                    i2 = 1;
                    return i2;
            }
        }
    }

    /** getItemView(Landroidx/appcompat/view/menu/MenuItemImpl;Landroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getItemView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getActionView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).hasCollapsibleActionView();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$getItemView(arg1, arg2, arg3);
                case 3:
                    iA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isActionViewExpanded();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 8;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    ((api.android.view.View) o0).setVisibility(iA1);
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.appcompat.widget.ActionMenuView.class);
                    arg1 = ((api.android.view.View) o0).getLayoutParams();
                    iA2 = ((api.androidx.appcompat.widget.ActionMenuView) arg3).checkLayoutParams(arg1);
                    if (iA2 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuView) arg3).generateLayoutParams(arg1);
                    ((api.android.view.View) o0).setLayoutParams(arg1);
                case 8:
                    return o0;
            }
        }
    }

    /** getMenuView(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/MenuView; */
    public static Object getMenuView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$getMenuView(arg1);
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionMenuView.class);
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).setPresenter(self);
                case 2:
                    return arg1;
            }
        }
    }

    /** getOverflowIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getOverflowIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    return o0;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIconSet;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIcon;
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** hideOverflowMenu()Z */
    public static int hideOverflowMenu(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPostedOpenRunnable;
                    i1 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    ((api.android.view.View) o2).removeCallbacks(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPostedOpenRunnable = o0;
                    return i1;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowPopup;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).dismiss();
                    return i1;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** hideSubMenus()Z */
    public static int hideSubMenus(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mActionButtonPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).dismiss();
                    i0 = 1;
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** initForMenu(Landroid/content/Context;Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initForMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$initForMenu(arg1, arg2);
                    arg2 = ((api.android.content.Context) arg1).getResources();
                    arg1 = api.androidx.appcompat.view.ActionBarPolicy.get(arg1);
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflowSet;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).showsOverflowMenuButton();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflow = i0;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mWidthLimitSet;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).getEmbeddedMenuWidthLimit();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mWidthLimit = i0;
                case 4:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mMaxItemsSet;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).getMaxActionButtons();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mMaxItems = iA1;
                case 6:
                    iA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mWidthLimit;
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflow;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    if (o0 != null) { block = 11; continue; }
                case 8:
                    o0 = api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.$allocate();
                    o2 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mSystemContext;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) o0).$init(self, o2);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton = o0;
                    i2 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIconSet;
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIcon;
                    ((api.androidx.appcompat.widget.AppCompatImageView) o0).setImageDrawable(o2);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIcon = o1;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIconSet = i3;
                case 10:
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i3);
                    o1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    ((api.android.view.View) o1).measure(i0, i0);
                case 11:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    iA1 = iA1 - i0;
                    block = 13; continue;
                case 12:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton = o1;
                case 13:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mActionItemWidthLimit = iA1;
                    arg1 = ((api.android.content.res.Resources) arg2).getDisplayMetrics();
                    iA1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).density);
                    iA2 = 0x42600000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mMinCellSize = iA1;
                    return;
            }
        }
    }

    /** isOverflowMenuShowPending()Z */
    public static int isOverflowMenuShowPending(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPostedOpenRunnable;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).isOverflowMenuShowing();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isOverflowMenuShowing()Z */
    public static int isOverflowMenuShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowPopup;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).isShowing();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isOverflowReserved()Z */
    public static int isOverflowReserved(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflow;
        return i0;
    }

    /** onCloseMenu(Landroidx/appcompat/view/menu/MenuBuilder;Z)V */
    public static void onCloseMenu(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).dismissPopupMenus();
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$onCloseMenu(arg1, arg2);
        return;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mMaxItemsSet;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mContext;
                    arg1 = api.androidx.appcompat.view.ActionBarPolicy.get(arg1);
                    iA1 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).getMaxActionButtons();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mMaxItems = iA1;
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).onItemsChanged(i0);
                case 4:
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.ActionMenuPresenter$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.ActionMenuPresenter$SavedState.class);
                    iA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter$SavedState) arg1).openSubMenuId;
                    if (iA1 <= 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).findItem(iA1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.view.MenuItem) arg1).getSubMenu();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.SubMenuBuilder.class);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).onSubMenuSelected(arg1);
                case 5:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.appcompat.widget.ActionMenuPresenter$SavedState.$allocate();
        ((api.androidx.appcompat.widget.ActionMenuPresenter$SavedState) o0).$init();
        i1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOpenSubMenuId;
        ((api.androidx.appcompat.widget.ActionMenuPresenter$SavedState) o0).openSubMenuId = i1;
        return o0;
    }

    /** onSubMenuSelected(Landroidx/appcompat/view/menu/SubMenuBuilder;)Z */
    public static int onSubMenuSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).hasVisibleItems();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = arg1;
                case 3:
                    o2 = ((api.androidx.appcompat.view.menu.SubMenuBuilder) o0).getParentMenu();
                    o3 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.SubMenuBuilder) o0).getParentMenu();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.SubMenuBuilder.class);
                    block = 3; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.view.menu.SubMenuBuilder) o0).getItem();
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).findViewForItem(o0);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o2 = ((api.androidx.appcompat.view.menu.SubMenuBuilder) arg1).getItem();
                    i2 = ((api.android.view.MenuItem) o2).getItemId();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOpenSubMenuId = i2;
                    i2 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).size();
                    i3 = i1;
                case 8:
                    i4 = 1;
                    if (i3 >= i2) { block = 13; continue; }
                case 9:
                    o5 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).getItem(i3);
                    i6 = ((api.android.view.MenuItem) o5).isVisible();
                    if (i6 == 0) { block = 12; continue; }
                case 10:
                    o5 = ((api.android.view.MenuItem) o5).getIcon();
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    i1 = i4;
                    block = 13; continue;
                case 12:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 13:
                    o2 = api.androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu.$allocate();
                    o3 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mContext;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu) o2).$init(self, o3, arg1, o0);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mActionButtonPopup = o2;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o2).setForceShowIcon(i1);
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mActionButtonPopup;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).show();
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$onSubMenuSelected(arg1);
                    return i4;
            }
        }
    }

    /** onSubUiVisibilityChanged(Z)V */
    public static void onSubUiVisibilityChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$onSubMenuSelected(oA1);
                    block = 4; continue;
                case 2:
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).close(i0);
                case 4:
                    return;
            }
        }
    }

    /** setExpandedActionViewsExclusive(Z)V */
    public static void setExpandedActionViewsExclusive(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mExpandedActionViewsExclusive = arg1;
        return;
    }

    /** setItemLimit(I)V */
    public static void setItemLimit(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mMaxItems = arg1;
        arg1 = 1;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mMaxItemsSet = arg1;
        return;
    }

    /** setMenuView(Landroidx/appcompat/widget/ActionMenuView;)V */
    public static void setMenuView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView = arg1;
        o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
        ((api.androidx.appcompat.widget.ActionMenuView) arg1).initialize(o0);
        return;
    }

    /** setOverflowIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setOverflowIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatImageView) o0).setImageDrawable(arg1);
                    block = 3; continue;
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIconSet = i0;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPendingOverflowIcon = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setReserveOverflow(Z)V */
    public static void setReserveOverflow(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflow = arg1;
        arg1 = 1;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflowSet = arg1;
        return;
    }

    /** setWidthLimit(IZ)V */
    public static void setWidthLimit(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mWidthLimit = arg1;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mStrictWidthLimit = arg2;
        arg1 = 1;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mWidthLimitSet = arg1;
        return;
    }

    /** shouldIncludeItem(ILandroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int shouldIncludeItem(Object self, int arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg2).isActionButton();
        return arg1;
    }

    /** showOverflowMenu()Z */
    public static int showOverflowMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflow;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).isOverflowMenuShowing();
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPostedOpenRunnable;
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getNonActionItems();
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup.$allocate();
                    o3 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mContext;
                    o4 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    o5 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    i6 = 1;
                    o1 = o0;
                    o2 = self;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup) o1).$init(o2, o3, o4, o5, i6);
                    o1 = api.androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable.$allocate();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable) o1).$init(self, o0);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mPostedOpenRunnable = o1;
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.android.view.View) o0).post(o1);
                    i0 = 1;
                    return i0;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** updateMenuView(Z)V */
    public static void updateMenuView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).$parent$updateMenuView(arg1);
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.View.class);
                    ((api.android.view.View) oA1).requestLayout();
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    i0 = 0;
                    o0 = null;
                    if (oA1 == null) { block = 6; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).getActionItems();
                    i1 = ((api.java.util.ArrayList) oA1).size();
                    i2 = i0;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.util.ArrayList) oA1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    o3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o3).getSupportActionProvider();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.core.view.ActionProvider) o3).setSubUiVisibilityListener(self);
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenu;
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).getNonActionItems();
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                case 9:
                    i1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflow;
                    if (i1 == 0) { block = 21; continue; }
                case 10:
                    if (oA1 == null) { block = 21; continue; }
                case 11:
                    i1 = ((api.java.util.ArrayList) oA1).size();
                    i2 = 1;
                    if (i1 != i2) { block = 14; continue; }
                case 12:
                    oA1 = ((api.java.util.ArrayList) oA1).get(i0);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).isActionViewExpanded();
                    arg1 = arg1 ^ i2;
                    if (arg1 == 0) { block = 21; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    if (i1 <= 0) { block = 21; continue; }
                case 15:
                    oA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    if (oA1 != null) { block = 17; continue; }
                case 16:
                    oA1 = api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.$allocate();
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mSystemContext;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) oA1).$init(self, o0);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton = oA1;
                case 17:
                    oA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    oA1 = ((api.android.view.View) oA1).getParent();
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.ViewGroup.class);
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    if (oA1 == o0) { block = 24; continue; }
                case 18:
                    if (oA1 == null) { block = 20; continue; }
                case 19:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    ((api.android.view.ViewGroup) oA1).removeView(o0);
                case 20:
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ActionMenuView.class);
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    o1 = ((api.androidx.appcompat.widget.ActionMenuView) oA1).generateOverflowButtonLayoutParams();
                    ((api.android.view.ViewGroup) oA1).addView(o0, o1);
                    block = 24; continue;
                case 21:
                    oA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    if (oA1 == null) { block = 24; continue; }
                case 22:
                    oA1 = ((api.android.view.View) oA1).getParent();
                    o0 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    if (oA1 != o0) { block = 24; continue; }
                case 23:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    oA1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mOverflowButton;
                    ((api.android.view.ViewGroup) o0).removeView(oA1);
                case 24:
                    oA1 = ((api.androidx.appcompat.view.menu.BaseMenuPresenter) self).mMenuView;
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ActionMenuView.class);
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) self).mReserveOverflow;
                    ((api.androidx.appcompat.widget.ActionMenuView) oA1).setOverflowReserved(i0);
                    return;
            }
        }
    }
}
