package lowered.androidx.appcompat.widget;

/** ActionMenuPresenter.java (androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback) */
public final class ActionMenuPresenter$ActionMenuPopupCallback {
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActionMenuPresenter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback) self).this$0 = arg1;
        ((api.androidx.appcompat.view.menu.ActionMenuItemView$PopupCallback) self).$init();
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
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mActionButtonPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).getPopup();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }
}
