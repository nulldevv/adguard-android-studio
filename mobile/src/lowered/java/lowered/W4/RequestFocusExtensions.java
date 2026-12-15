package lowered.W4;

/** RequestFocusExtensions.kt (W4.k) */
public final class RequestFocusExtensions {

    /** a(Landroid/view/View;)V */
    public static void a(Object arg1) throws Throwable {
        api.W4.RequestFocusExtensions.h(arg1);
        return;
    }

    /** b(Landroid/widget/EditText;Z)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        api.W4.RequestFocusExtensions.i(arg1, arg2);
        return;
    }

    /** c(I)Landroid/view/MotionEvent; */
    public static Object c(int action) throws Throwable {
        Object o5 = null, o6 = null, o7 = null, oA0 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = api.android.os.SystemClock.uptimeMillis();
        l2 = api.android.os.SystemClock.uptimeMillis();
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        i4 = action;
        oA0 = api.android.view.MotionEvent.obtain(l0, l2, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7);
        return oA0;
    }

    /** d(Landroid/view/View;J)V */
    public static void d(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.W4.j.$allocate();
        ((api.W4.j) o0).$init(arg1);
        ((api.android.view.View) arg1).postDelayed(o0, arg2);
        return;
    }

    /** e(Landroid/widget/EditText;JZ)V */
    public static void e(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.W4.i.$allocate();
        ((api.W4.i) o0).$init(arg1, arg3);
        ((api.android.view.View) arg1).postDelayed(o0, arg2);
        return;
    }

    /** f(Landroid/view/View;JILjava/lang/Object;)V */
    public static void f(Object arg1, long arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 100L;
                case 2:
                    api.W4.RequestFocusExtensions.d(arg1, arg2);
                    return;
            }
        }
    }

    /** g(Landroid/widget/EditText;JZILjava/lang/Object;)V */
    public static void g(Object arg1, long arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 100L;
                case 2:
                    api.W4.RequestFocusExtensions.e(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** h(Landroid/view/View;)V */
    public static void h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this_requestFocusByTouch";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o0 = api.W4.RequestFocusExtensions.c(i0);
                        ((api.android.view.View) arg1).dispatchTouchEvent(o0);
                        i0 = 1;
                        o0 = api.W4.RequestFocusExtensions.c(i0);
                        ((api.android.view.View) arg1).dispatchTouchEvent(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    o1 = "The error occurred while requesting focus over touch";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, arg1);
                case 4:
                    return;
            }
        }
    }

    /** i(Landroid/widget/EditText;Z)V */
    public static void i(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this_requestFocusByTouch";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o0 = api.W4.RequestFocusExtensions.c(i0);
                        ((api.android.view.View) arg1).dispatchTouchEvent(o0);
                        i0 = 1;
                        o0 = api.W4.RequestFocusExtensions.c(i0);
                        ((api.android.view.View) arg1).dispatchTouchEvent(o0);
                        if (arg2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        oA1 = ((api.android.widget.EditText) arg1).getText();
                        arg2 = ((api.java.lang.CharSequence) oA1).length();
                        ((api.android.widget.EditText) arg1).setSelection(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    o0 = "The error occurred while requesting focus over touch";
                    ((api.C3.AsyncLoggerDecorator) oA1).error(o0, arg1);
                case 5:
                    return;
            }
        }
    }
}
