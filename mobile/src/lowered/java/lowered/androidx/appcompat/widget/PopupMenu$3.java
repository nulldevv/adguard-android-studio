package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.PopupMenu$3 */
public final class PopupMenu$3 {
    /** Landroidx/appcompat/widget/PopupMenu; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/PopupMenu;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.PopupMenu$3) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.ForwardingListener) self).$init(arg2);
        return;
    }

    /** getPopup()Landroidx/appcompat/view/menu/ShowableListMenu; */
    public static Object getPopup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.PopupMenu$3) self).this$0;
        o0 = ((api.androidx.appcompat.widget.PopupMenu) o0).mPopup;
        o0 = ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).getPopup();
        return o0;
    }

    /** onForwardingStarted()Z */
    public static int onForwardingStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.PopupMenu$3) self).this$0;
        ((api.androidx.appcompat.widget.PopupMenu) o0).show();
        i0 = 1;
        return i0;
    }

    /** onForwardingStopped()Z */
    public static int onForwardingStopped(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.PopupMenu$3) self).this$0;
        ((api.androidx.appcompat.widget.PopupMenu) o0).dismiss();
        i0 = 1;
        return i0;
    }
}
