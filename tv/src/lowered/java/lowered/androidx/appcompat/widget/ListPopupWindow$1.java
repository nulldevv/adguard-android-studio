package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ListPopupWindow$1 */
public final class ListPopupWindow$1 {
    /** Landroidx/appcompat/widget/ListPopupWindow; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ListPopupWindow;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow$1) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.ForwardingListener) self).$init(arg2);
        return;
    }

    /** getPopup()Landroidx/appcompat/view/menu/ShowableListMenu; */
    public static Object getPopup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow$1) self).getPopup();
        return o0;
    }

    /** getPopup()Landroidx/appcompat/widget/ListPopupWindow; */
    public static Object getPopup$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow$1) self).this$0;
        return o0;
    }
}
