package lowered.androidx.appcompat.widget;

/** Toolbar.java (androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) */
public final class Toolbar$ExpandedActionViewMenuPresenter {
    /** Landroidx/appcompat/view/menu/MenuItemImpl; */
    public Object mCurrentExpandedItem;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;
    /** Landroidx/appcompat/widget/Toolbar; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/Toolbar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** collapseItemActionView(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int collapseItemActionView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).mExpandedActionView;
                    i0 = (arg1 instanceof api.androidx.appcompat.view.CollapsibleActionView ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.CollapsibleActionView.class);
                    ((api.androidx.appcompat.view.CollapsibleActionView) arg1).onActionViewCollapsed();
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).mExpandedActionView;
                    ((api.android.view.ViewGroup) arg1).removeView(o0);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).mCollapseButtonView;
                    ((api.android.view.ViewGroup) arg1).removeView(o0);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.Toolbar) arg1).mExpandedActionView = o0;
                    ((api.androidx.appcompat.widget.Toolbar) arg1).addChildrenForExpandedActionView();
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mCurrentExpandedItem = o0;
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    ((api.android.view.View) arg1).requestLayout();
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) arg2).setActionViewExpanded(iA1);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    ((api.androidx.appcompat.widget.Toolbar) arg1).updateBackInvokedCallbackState();
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** expandItemActionView(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int expandItemActionView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    ((api.androidx.appcompat.widget.Toolbar) arg1).ensureCollapseButtonView();
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).mCollapseButtonView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    o0 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o0).mCollapseButtonView;
                    ((api.android.view.ViewGroup) arg1).removeView(o0);
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).mCollapseButtonView;
                    ((api.android.view.ViewGroup) arg1).addView(o0);
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg2).getActionView();
                    ((api.androidx.appcompat.widget.Toolbar) arg1).mExpandedActionView = o0;
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mCurrentExpandedItem = arg2;
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).mExpandedActionView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    o0 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    if (arg1 == o0) { block = 8; continue; }
                case 5:
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o0).mExpandedActionView;
                    ((api.android.view.ViewGroup) arg1).removeView(o0);
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).generateDefaultLayoutParams();
                    o0 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o0).mButtonGravity;
                    i1 = i1 & 112;
                    i2 = 0x800003;
                    i1 = i1 | i2;
                    ((api.androidx.appcompat.app.ActionBar$LayoutParams) arg1).gravity = i1;
                    i1 = 2;
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) arg1).mViewType = i1;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o0).mExpandedActionView;
                    ((api.android.view.View) o0).setLayoutParams(arg1);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).mExpandedActionView;
                    ((api.android.view.ViewGroup) arg1).addView(o0);
                case 8:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    ((api.androidx.appcompat.widget.Toolbar) arg1).removeChildrenForExpandedActionView();
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    ((api.android.view.View) arg1).requestLayout();
                    iA1 = 1;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) arg2).setActionViewExpanded(iA1);
                    arg2 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    arg2 = ((api.androidx.appcompat.widget.Toolbar) arg2).mExpandedActionView;
                    i0 = (arg2 instanceof api.androidx.appcompat.view.CollapsibleActionView ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.view.CollapsibleActionView.class);
                    ((api.androidx.appcompat.view.CollapsibleActionView) arg2).onActionViewExpanded();
                case 10:
                    arg2 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).this$0;
                    ((api.androidx.appcompat.widget.Toolbar) arg2).updateBackInvokedCallbackState();
                    return iA1;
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
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** initForMenu(Landroid/content/Context;Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initForMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mMenu;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mCurrentExpandedItem;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).collapseItemActionView(o0);
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mMenu = arg2;
                    return;
            }
        }
    }

    /** onCloseMenu(Landroidx/appcompat/view/menu/MenuBuilder;Z)V */
    public static void onCloseMenu(Object self, Object arg1, int arg2) throws Throwable {
        return;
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
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** setCallback(Landroidx/appcompat/view/menu/MenuPresenter$Callback;)V */
    public static void setCallback(Object self, Object arg1) throws Throwable {
        return;
    }

    /** updateMenuView(Z)V */
    public static void updateMenuView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mCurrentExpandedItem;
                    if (oA1 == null) { block = 8; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mMenu;
                    if (oA1 == null) { block = 7; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) oA1).size();
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= arg1) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mMenu;
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o1).getItem(i0);
                    o2 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mCurrentExpandedItem;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    oA1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mMenu;
                    o0 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).mCurrentExpandedItem;
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) self).collapseItemActionView(oA1, o0);
                case 8:
                    return;
            }
        }
    }
}
