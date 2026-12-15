package lowered.T3;

/** RequestFocusExtensions.kt (T3.j) */
public final class RequestFocusExtensions {

    /** a(Landroid/widget/EditText;Z)V */
    public static void a(Object arg1, int arg2) throws Throwable {
        api.T3.RequestFocusExtensions.f(arg1, arg2);
        return;
    }

    /** b(Landroid/widget/EditText;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.T3.RequestFocusExtensions.g(arg1, arg2);
        return;
    }

    /** c(II)Landroid/view/KeyEvent; */
    public static Object c(int action, int code) throws Throwable {
        Object o0 = null, o7 = null, o8 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, l3 = 0L;
        o9 = api.android.view.KeyEvent.$allocate();
        l1 = api.android.os.SystemClock.uptimeMillis();
        l3 = api.android.os.SystemClock.uptimeMillis();
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o0 = o9;
        i5 = action;
        i6 = code;
        ((api.android.view.KeyEvent) o0).$init(l1, l3, i5, i6, i7, i8);
        return o9;
    }

    /** d(Landroid/widget/EditText;JZ)V */
    public static void d(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.T3.h.$allocate();
        ((api.T3.h) o0).$init(arg1, arg3);
        ((api.android.view.View) arg1).postDelayed(o0, arg2);
        return;
    }

    /** e(Landroid/widget/EditText;JZILjava/lang/Object;)V */
    public static void e(Object arg1, long arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 100L;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 1;
                case 4:
                    api.T3.RequestFocusExtensions.d(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** f(Landroid/widget/EditText;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this_requestFocusByDpad";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                case 1:
                    try {
                        ((api.android.view.View) arg1).requestFocus();
                        o0 = api.T3.i.$allocate();
                        ((api.T3.i) o0).$init(arg1);
                        ((api.android.view.View) arg1).setOnClickListener(o0);
                        i0 = 23;
                        i1 = 1;
                        o2 = api.T3.RequestFocusExtensions.c(i1, i0);
                        ((api.android.view.View) arg1).dispatchKeyEvent(o2);
                        i2 = 0;
                        o2 = null;
                        o0 = api.T3.RequestFocusExtensions.c(i2, i0);
                        ((api.android.view.View) arg1).dispatchKeyEvent(o0);
                        i0 = 66;
                        o0 = api.T3.RequestFocusExtensions.c(i1, i0);
                        ((api.android.view.View) arg1).dispatchKeyEvent(o0);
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
                    ((api.F2.AsyncLoggerDecorator) oA1).error(o0, arg1);
                case 5:
                    return;
            }
        }
    }

    /** g(Landroid/widget/EditText;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$this_requestFocusByDpad";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.android.view.View) arg1).getContext();
        o0 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.c(arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.d(arg1, arg2);
        return;
    }
}
