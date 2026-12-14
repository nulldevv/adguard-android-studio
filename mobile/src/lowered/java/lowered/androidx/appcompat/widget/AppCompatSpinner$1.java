package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatSpinner$1 */
public final class AppCompatSpinner$1 {
    /** Landroidx/appcompat/widget/AppCompatSpinner; */
    public Object this$0;
    /** Landroidx/appcompat/widget/AppCompatSpinner$DropdownPopup; */
    public Object val$popup;

    /** <init>(Landroidx/appcompat/widget/AppCompatSpinner;Landroid/view/View;Landroidx/appcompat/widget/AppCompatSpinner$DropdownPopup;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatSpinner$1) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.AppCompatSpinner$1) self).val$popup = arg3;
        ((api.androidx.appcompat.widget.ForwardingListener) self).$init(arg2);
        return;
    }

    /** getPopup()Landroidx/appcompat/view/menu/ShowableListMenu; */
    public static Object getPopup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$1) self).val$popup;
        return o0;
    }

    /** onForwardingStarted()Z */
    public static int onForwardingStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$1) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) o0).getInternalPopup();
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).isShowing();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$1) self).this$0;
                    ((api.androidx.appcompat.widget.AppCompatSpinner) o0).showPopup();
                case 2:
                    i0 = 1;
                    return i0;
            }
        }
    }
}
