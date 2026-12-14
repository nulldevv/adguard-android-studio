package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ToolbarWidgetWrapper$2 */
public final class ToolbarWidgetWrapper$2 {
    public boolean mCanceled;
    /** Landroidx/appcompat/widget/ToolbarWidgetWrapper; */
    public Object this$0;
    public int val$visibility;

    /** <init>(Landroidx/appcompat/widget/ToolbarWidgetWrapper;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).val$visibility = arg2;
        ((api.androidx.core.view.ViewPropertyAnimatorListenerAdapter) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).mCanceled = iA1;
        return;
    }

    /** onAnimationCancel(Landroid/view/View;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).mCanceled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/view/View;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).mCanceled;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).this$0;
                    arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) arg1).mToolbar;
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).val$visibility;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/view/View;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) self).this$0;
        arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) arg1).mToolbar;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setVisibility(i0);
        return;
    }
}
