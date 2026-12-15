package lowered.androidx.appcompat.view.menu;

/** StandardMenuPopup.java (androidx.appcompat.view.menu.StandardMenuPopup) */
public final class StandardMenuPopup {
    public static int ITEM_LAYOUT;
    /** Landroidx/appcompat/view/menu/MenuAdapter; */
    public Object mAdapter;
    /** Landroid/view/View; */
    public Object mAnchorView;
    /** Landroid/view/View$OnAttachStateChangeListener; */
    public Object mAttachStateChangeListener;
    public int mContentWidth;
    /** Landroid/content/Context; */
    public Object mContext;
    public int mDropDownGravity;
    /** Landroid/view/ViewTreeObserver$OnGlobalLayoutListener; */
    public Object mGlobalLayoutListener;
    public boolean mHasContentWidth;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;
    /** Landroid/widget/PopupWindow$OnDismissListener; */
    public Object mOnDismissListener;
    public boolean mOverflowOnly;
    /** Landroidx/appcompat/widget/MenuPopupWindow; */
    public Object mPopup;
    public int mPopupMaxWidth;
    public int mPopupStyleAttr;
    public int mPopupStyleRes;
    /** Landroidx/appcompat/view/menu/MenuPresenter$Callback; */
    public Object mPresenterCallback;
    public boolean mShowTitle;
    /** Landroid/view/View; */
    public Object mShownAnchorView;
    /** Landroid/view/ViewTreeObserver; */
    public Object mTreeObserver;
    public boolean mWasDismissed;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$layout.abc_popup_menu_item_layout;
        api.androidx.appcompat.view.menu.StandardMenuPopup.ITEM_LAYOUT = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/View;IIZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, oA6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.appcompat.view.menu.MenuPopup) self).$init();
        o0 = api.androidx.appcompat.view.menu.StandardMenuPopup$1.$allocate();
        ((api.androidx.appcompat.view.menu.StandardMenuPopup$1) o0).$init(self);
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mGlobalLayoutListener = o0;
        o0 = api.androidx.appcompat.view.menu.StandardMenuPopup$2.$allocate();
        ((api.androidx.appcompat.view.menu.StandardMenuPopup$2) o0).$init(self);
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAttachStateChangeListener = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mDropDownGravity = i0;
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mContext = arg1;
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mMenu = arg2;
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mOverflowOnly = arg6;
        o0 = api.android.view.LayoutInflater.from(arg1);
        o1 = api.androidx.appcompat.view.menu.MenuAdapter.$allocate();
        i2 = api.androidx.appcompat.view.menu.StandardMenuPopup.ITEM_LAYOUT;
        ((api.androidx.appcompat.view.menu.MenuAdapter) o1).$init(arg2, o0, arg6, i2);
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAdapter = o1;
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopupStyleAttr = arg4;
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopupStyleRes = arg5;
        oA6 = ((api.android.content.Context) arg1).getResources();
        o0 = ((api.android.content.res.Resources) oA6).getDisplayMetrics();
        i0 = ((api.android.util.DisplayMetrics) o0).widthPixels;
        i0 = i0 / 2;
        i1 = api.androidx.appcompat.R$dimen.abc_config_prefDialogWidth;
        arg6 = ((api.android.content.res.Resources) oA6).getDimensionPixelSize(i1);
        arg6 = api.java.lang.Math.max(i0, arg6);
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopupMaxWidth = arg6;
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAnchorView = arg3;
        arg3 = api.androidx.appcompat.widget.MenuPopupWindow.$allocate();
        arg6 = 0;
        oA6 = null;
        ((api.androidx.appcompat.widget.MenuPopupWindow) arg3).$init(arg1, oA6, arg4, arg5);
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup = arg3;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg2).addMenuPresenter(self, arg1);
        return;
    }

    /** tryShow()Z */
    public static int tryShow(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).isShowing();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mWasDismissed;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 18; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAnchorView;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 18; continue;
                case 5:
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mShownAnchorView = o0;
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setOnDismissListener(self);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setOnItemClickListener(self);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setModal(i1);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mShownAnchorView;
                    o3 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mTreeObserver;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    i3 = i1;
                    block = 8; continue;
                case 7:
                    i3 = i2;
                case 8:
                    o4 = ((api.android.view.View) o0).getViewTreeObserver();
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mTreeObserver = o4;
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mGlobalLayoutListener;
                    ((api.android.view.ViewTreeObserver) o4).addOnGlobalLayoutListener(o3);
                case 10:
                    o3 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAttachStateChangeListener;
                    ((api.android.view.View) o0).addOnAttachStateChangeListener(o3);
                    o3 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o3).setAnchorView(o0);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    i3 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mDropDownGravity;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setDropDownGravity(i3);
                    i0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mHasContentWidth;
                    i3 = 0;
                    o3 = null;
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAdapter;
                    o4 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mContext;
                    i5 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopupMaxWidth;
                    i0 = api.androidx.appcompat.view.menu.MenuPopup.measureIndividualMenuWidth(o0, o3, o4, i5);
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mContentWidth = i0;
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mHasContentWidth = i1;
                case 12:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    i4 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mContentWidth;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setContentWidth(i4);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    i4 = 2;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setInputMethodMode(i4);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    o4 = ((api.androidx.appcompat.view.menu.MenuPopup) self).getEpicenterBounds();
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setEpicenterBounds(o4);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).show();
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).getListView();
                    ((api.android.view.View) o0).setOnKeyListener(self);
                    i4 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mShowTitle;
                    if (i4 == 0) { block = 17; continue; }
                case 13:
                    o4 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mMenu;
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) o4).getHeaderTitle();
                    if (o4 == null) { block = 17; continue; }
                case 14:
                    o4 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mContext;
                    o4 = api.android.view.LayoutInflater.from(o4);
                    i5 = api.androidx.appcompat.R$layout.abc_popup_menu_header_item_layout;
                    o4 = ((api.android.view.LayoutInflater) o4).inflate(i5, o0, i2);
                    o4 = bridge.Runtime.cast(o4, api.android.widget.FrameLayout.class);
                    i5 = 0x1020016;
                    o5 = ((api.android.view.View) o4).findViewById(i5);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    o6 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mMenu;
                    o6 = ((api.androidx.appcompat.view.menu.MenuBuilder) o6).getHeaderTitle();
                    ((api.android.widget.TextView) o5).setText(o6);
                case 16:
                    ((api.android.view.View) o4).setEnabled(i2);
                    ((api.android.widget.ListView) o0).addHeaderView(o4, o3, i2);
                case 17:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    o2 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAdapter;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setAdapter(o2);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).show();
                    return i1;
                case 18:
                    return i2;
            }
        }
    }

    /** addMenu(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void addMenu(Object self, Object arg1) throws Throwable {
        return;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).isShowing();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).dismiss();
                case 2:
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
        o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).getListView();
        return o0;
    }

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mWasDismissed;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).isShowing();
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

    /** onCloseMenu(Landroidx/appcompat/view/menu/MenuBuilder;Z)V */
    public static void onCloseMenu(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mMenu;
                    if (arg1 == o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).dismiss();
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPresenterCallback;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) o0).onCloseMenu(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** onDismiss()V */
    public static void onDismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mWasDismissed = i0;
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).close();
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mTreeObserver;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.ViewTreeObserver) o0).isAlive();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mShownAnchorView;
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mTreeObserver = o0;
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mTreeObserver;
                    o1 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mGlobalLayoutListener;
                    ((api.android.view.ViewTreeObserver) o0).removeGlobalOnLayoutListener(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mTreeObserver = o0;
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mShownAnchorView;
                    o1 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAttachStateChangeListener;
                    ((api.android.view.View) o0).removeOnAttachStateChangeListener(o1);
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mOnDismissListener;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.widget.PopupWindow$OnDismissListener) o0).onDismiss();
                case 6:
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
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).dismiss();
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
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).hasVisibleItems();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = api.androidx.appcompat.view.menu.MenuPopupHelper.$allocate();
                    o3 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mContext;
                    o5 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mShownAnchorView;
                    i6 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mOverflowOnly;
                    i7 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopupStyleAttr;
                    i8 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopupStyleRes;
                    o2 = o0;
                    o4 = arg1;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o2).$init(o3, o4, o5, i6, i7, i8);
                    o2 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPresenterCallback;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).setPresenterCallback(o2);
                    i2 = api.androidx.appcompat.view.menu.MenuPopup.shouldPreserveIconSpacing(arg1);
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).setForceShowIcon(i2);
                    o2 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mOnDismissListener;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).setOnDismissListener(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mOnDismissListener = o2;
                    o2 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o2).close(i1);
                    o2 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    i2 = ((api.androidx.appcompat.widget.ListPopupWindow) o2).getHorizontalOffset();
                    o3 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
                    i3 = ((api.androidx.appcompat.widget.ListPopupWindow) o3).getVerticalOffset();
                    i4 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mDropDownGravity;
                    o5 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAnchorView;
                    i5 = ((api.android.view.View) o5).getLayoutDirection();
                    i4 = api.android.view.Gravity.getAbsoluteGravity(i4, i5);
                    i4 = i4 & 7;
                    i5 = 5;
                    if (i4 != i5) { block = 3; continue; }
                case 2:
                    o4 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAnchorView;
                    i4 = ((api.android.view.View) o4).getWidth();
                    i2 = i2 + i4;
                case 3:
                    i0 = ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).tryShow(i2, i3);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPresenterCallback;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.view.menu.MenuPresenter$Callback) o0).onOpenSubMenu(arg1);
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }

    /** setAnchorView(Landroid/view/View;)V */
    public static void setAnchorView(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAnchorView = arg1;
        return;
    }

    /** setCallback(Landroidx/appcompat/view/menu/MenuPresenter$Callback;)V */
    public static void setCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPresenterCallback = arg1;
        return;
    }

    /** setForceShowIcon(Z)V */
    public static void setForceShowIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAdapter;
        ((api.androidx.appcompat.view.menu.MenuAdapter) o0).setForceShowIcon(arg1);
        return;
    }

    /** setGravity(I)V */
    public static void setGravity(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mDropDownGravity = arg1;
        return;
    }

    /** setHorizontalOffset(I)V */
    public static void setHorizontalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setHorizontalOffset(arg1);
        return;
    }

    /** setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V */
    public static void setOnDismissListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mOnDismissListener = arg1;
        return;
    }

    /** setShowTitle(Z)V */
    public static void setShowTitle(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mShowTitle = arg1;
        return;
    }

    /** setVerticalOffset(I)V */
    public static void setVerticalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mPopup;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).setVerticalOffset(arg1);
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).tryShow();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "StandardMenuPopup cannot be used without an anchor";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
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
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mHasContentWidth = arg1;
                    oA1 = ((api.androidx.appcompat.view.menu.StandardMenuPopup) self).mAdapter;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuAdapter) oA1).notifyDataSetChanged();
                case 2:
                    return;
            }
        }
    }
}
