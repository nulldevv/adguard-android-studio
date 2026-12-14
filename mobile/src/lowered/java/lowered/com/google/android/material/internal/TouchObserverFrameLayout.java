package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.TouchObserverFrameLayout */
public final class TouchObserverFrameLayout {
    /** Landroid/view/View$OnTouchListener; */
    public Object onTouchListener;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.widget.FrameLayout) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        return;
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.TouchObserverFrameLayout) self).onTouchListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnTouchListener) o0).onTouch(self, arg1);
                case 2:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$onInterceptTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** setOnTouchListener(Landroid/view/View$OnTouchListener;)V */
    public static void setOnTouchListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.TouchObserverFrameLayout) self).onTouchListener = arg1;
        return;
    }
}
