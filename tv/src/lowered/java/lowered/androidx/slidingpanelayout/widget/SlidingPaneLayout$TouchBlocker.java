package lowered.androidx.slidingpanelayout.widget;

/** androidx.slidingpanelayout.widget.SlidingPaneLayout$TouchBlocker */
public final class SlidingPaneLayout$TouchBlocker {

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.android.widget.FrameLayout) self).$init(o0);
        ((api.android.view.ViewGroup) self).addView(arg1);
        return;
    }

    /** onGenericMotionEvent(Landroid/view/MotionEvent;)Z */
    public static int onGenericMotionEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }
}
