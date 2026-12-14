package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1 */
public final class ActionMenuPresenter$OverflowMenuButton$1 {
    /** Landroidx/appcompat/widget/ActionMenuPresenter$OverflowMenuButton; */
    public Object this$1;
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object val$this$0;

    /** <init>(Landroidx/appcompat/widget/ActionMenuPresenter$OverflowMenuButton;Landroid/view/View;Landroidx/appcompat/widget/ActionMenuPresenter;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1) self).this$1 = arg1;
        ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1) self).val$this$0 = arg3;
        ((api.androidx.appcompat.widget.ForwardingListener) self).$init(arg2);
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
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1) self).this$1;
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) o0).this$0;
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mOverflowPopup;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).getPopup();
                    return o0;
            }
        }
    }

    /** onForwardingStarted()Z */
    public static int onForwardingStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1) self).this$1;
        o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) o0).this$0;
        ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).showOverflowMenu();
        i0 = 1;
        return i0;
    }

    /** onForwardingStopped()Z */
    public static int onForwardingStopped(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$1) self).this$1;
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton) o0).this$0;
                    o1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mPostedOpenRunnable;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).hideOverflowMenu();
                    i0 = 1;
                    return i0;
            }
        }
    }
}
