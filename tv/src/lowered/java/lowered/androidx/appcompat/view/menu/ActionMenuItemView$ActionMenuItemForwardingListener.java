package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener */
public final class ActionMenuItemView$ActionMenuItemForwardingListener {
    /** Landroidx/appcompat/view/menu/ActionMenuItemView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/view/menu/ActionMenuItemView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.ForwardingListener) self).$init(arg1);
        return;
    }

    /** getPopup()Landroidx/appcompat/view/menu/ShowableListMenu; */
    public static Object getPopup(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) o0).mPopupCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView$PopupCallback) o0).getPopup();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** onForwardingStarted()Z */
    public static int onForwardingStarted(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener) self).this$0;
                    o1 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) o0).mItemInvoker;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) o0).mItemData;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder$ItemInvoker) o1).invokeItem(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener) self).getPopup();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.view.menu.ShowableListMenu) o0).isShowing();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                case 5:
                    return i2;
            }
        }
    }
}
