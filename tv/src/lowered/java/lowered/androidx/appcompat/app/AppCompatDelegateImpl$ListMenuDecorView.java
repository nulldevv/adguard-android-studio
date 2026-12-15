package lowered.androidx.appcompat.app;

/** AppCompatDelegateImpl.java (androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView) */
public final class AppCompatDelegateImpl$ListMenuDecorView {
    /** Landroidx/appcompat/app/AppCompatDelegateImpl; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.ContentFrameLayout) self).$init(arg2);
        return;
    }

    /** isOutOfBounds(II)Z */
    public static int isOutOfBounds(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -5;
                    if (arg1 < i0) { block = 6; continue; }
                case 1:
                    if (arg2 < i0) { block = 6; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = i0 + 5;
                    if (arg1 > i0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.android.view.View) self).getHeight();
                    arg1 = arg1 + 5;
                    if (arg2 <= arg1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    block = 7; continue;
                case 6:
                    arg1 = 1;
                case 7:
                    return arg1;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView) self).this$0;
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).dispatchKeyEvent(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.android.view.View) self).$parent$dispatchKeyEvent(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView) self).isOutOfBounds(i0, i1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView) self).this$0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).closePanel(i0);
                    iA1 = 1;
                    return iA1;
                case 3:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$onInterceptTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** setBackgroundResource(I)V */
    public static void setBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.android.view.View) self).setBackgroundDrawable(oA1);
        return;
    }
}
