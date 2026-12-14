package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu */
public final class ActionMenuPresenter$ActionButtonSubmenu {
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActionMenuPresenter;Landroid/content/Context;Landroidx/appcompat/view/menu/SubMenuBuilder;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu) self).this$0 = arg1;
                    i4 = 0;
                    o4 = null;
                    i5 = api.androidx.appcompat.R$attr.actionOverflowMenuStyle;
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).$init(o1, o2, o3, i4, i5);
                    arg2 = ((api.androidx.appcompat.view.menu.SubMenuBuilder) arg3).getItem();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    iA2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg2).isActionButton();
                    if (iA2 != 0) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).mOverflowButton;
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.androidx.appcompat.widget.ActionMenuPresenter.access$200(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) self).setAnchorView(arg2);
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).mPopupPresenterCallback;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) self).setPresenterCallback(arg1);
                    return;
            }
        }
    }

    /** onDismiss()V */
    public static void onDismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu) self).this$0;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mActionButtonPopup = o1;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mOpenSubMenuId = i1;
        ((api.androidx.appcompat.view.menu.MenuPopupHelper) self).$parent$onDismiss();
        return;
    }
}
