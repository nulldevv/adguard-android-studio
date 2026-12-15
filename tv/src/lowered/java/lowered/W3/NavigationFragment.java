package lowered.W3;

/** NavigationFragment.kt (W3.e) */
public final class NavigationFragment {
    /** LW3/e$b; */
    public static Object e;
    /** Lm6/g; */
    public static Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.W3.NavigationFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W3.NavigationFragment$b) o0).$init(o1);
        api.W3.NavigationFragment.e = o0;
        o0 = api.W3.NavigationFragment$a.e;
        o0 = api.m6.h.a(o0);
        api.W3.NavigationFragment.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$init();
        return;
    }

    /** b(LW3/e;ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void b(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.W3.NavigationFragment.j(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(LB6/a;LW3/e;IILkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        api.W3.NavigationFragment.g(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** d()Lm6/g; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.W3.NavigationFragment.i;
        return o0;
    }

    /** f(LW3/e;Landroid/view/View;IILB6/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View; */
    public static Object f(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg8 != null) { block = 8; continue; }
                case 1:
                    iA7 = arg7 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 3; continue; }
                case 2:
                    o5 = o0;
                    block = 4; continue;
                case 3:
                    o5 = arg5;
                case 4:
                    iA4 = arg7 & 8;
                    if (iA4 == 0) { block = 6; continue; }
                case 5:
                    o6 = o0;
                    block = 7; continue;
                case 6:
                    o6 = arg6;
                case 7:
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg1 = ((api.W3.NavigationFragment) o1).e(o2, i3, i4, o5, o6);
                    return arg1;
                case 8:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: initNavDestination";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(LB6/a;LW3/e;IILkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg6);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    try {
                        ((api.B6.Functions$a) arg1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        arg1 = api.android.os.Bundle.$allocate();
                        ((api.android.os.Bundle) arg1).$init();
                        if (arg5 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg5).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg5 = api.m6.Unit.a;
                        ((api.W3.NavigationFragment) arg2).h(arg3, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.W3.NavigationFragment.e;
                    arg1 = api.W3.NavigationFragment$b.a(arg1);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg5 = "The error occurred while trying to navigate with viewId ";
                    ((api.java.lang.StringBuilder) arg2).append(arg5);
                    ((api.java.lang.StringBuilder) arg2).append(arg4);
                    oA3 = ", actionId ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    oA2 = " and custom Bundle";
                    ((api.java.lang.StringBuilder) arg2).append(oA2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.F2.AsyncLoggerDecorator) arg1).error(arg2);
                case 7:
                    return;
            }
        }
    }

    /** i(LW3/e;ILandroid/os/Bundle;ILjava/lang/Object;)V */
    public static void i(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    ((api.W3.NavigationFragment) arg1).h(arg2, arg3);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: navigate";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(LW3/e;ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void j(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$errorMessage";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.W3.NavigationFragment) arg1).k(arg2, arg3, arg4);
        return;
    }

    /** e(Landroid/view/View;IILB6/a;Lkotlin/jvm/functions/Function1;)Landroid/view/View; */
    public static Object e(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA2 = null;
        int i3 = 0, i4 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.android.view.View) arg1).findViewById(arg2);
        o6 = api.W3.d.$allocate();
        o0 = o6;
        o1 = arg4;
        o2 = self;
        i3 = arg3;
        i4 = arg2;
        o5 = arg5;
        ((api.W3.d) o0).$init(o1, o2, i3, i4, o5);
        ((api.android.view.View) arg1).setOnClickListener(o6);
        oA2 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, oA2);
        return arg1;
    }

    /** h(ILandroid/os/Bundle;)V */
    public static void h(Object self, int resId, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The error occurred while trying to navigate to destination ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(resId);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.W3.c.$allocate();
                    ((api.W3.c) o2).$init(self, resId, o0, args);
                    ((api.android.view.View) o1).post(o2);
                    block = 3; continue;
                case 2:
                    ((api.W3.NavigationFragment) self).k(resId, o0, args);
                case 3:
                    return;
            }
        }
    }

    /** k(ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void k(Object self, int destination, Object errorMessage, Object args) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W3.NavigationFragment.e;
                    o0 = api.W3.NavigationFragment$b.a(o0);
                case 1:
                    try {
                        o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.d(self);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.navigation.NavController) o1).navigate(destination, args);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    ((api.F2.Logger) o0).error(errorMessage, oA1);
                case 5:
                    return;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
