package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActivityChooserView$4 */
public final class ActivityChooserView$4 {
    /** Landroidx/appcompat/widget/ActivityChooserView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActivityChooserView;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView$4) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.ForwardingListener) self).$init(arg2);
        return;
    }

    /** getPopup()Landroidx/appcompat/view/menu/ShowableListMenu; */
    public static Object getPopup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$4) self).this$0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView) o0).getListPopupWindow();
        return o0;
    }

    /** onForwardingStarted()Z */
    public static int onForwardingStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$4) self).this$0;
        ((api.androidx.appcompat.widget.ActivityChooserView) o0).showPopup();
        i0 = 1;
        return i0;
    }

    /** onForwardingStopped()Z */
    public static int onForwardingStopped(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$4) self).this$0;
        ((api.androidx.appcompat.widget.ActivityChooserView) o0).dismissPopup();
        i0 = 1;
        return i0;
    }
}
