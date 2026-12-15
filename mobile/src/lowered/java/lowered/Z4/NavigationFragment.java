package lowered.Z4;

/** NavigationFragment.kt (Z4.k) */
public final class NavigationFragment {
    /** LZ4/k$b; */
    public static Object e;
    /** Le7/g; */
    public static Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z4.NavigationFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z4.NavigationFragment$b) o0).$init(o1);
        api.Z4.NavigationFragment.e = o0;
        o0 = api.Z4.NavigationFragment$a.e;
        o0 = api.e7.h.b(o0);
        api.Z4.NavigationFragment.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$init();
        return;
    }

    /** g(LZ4/k;ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void g(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.Z4.NavigationFragment.q(arg1, arg2, arg3, arg4);
        return;
    }

    /** h(LZ4/k;[IILjava/lang/String;Landroid/os/Bundle;)V */
    public static void h(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        api.Z4.NavigationFragment.u(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** j(Lt7/a;LZ4/k;IILkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void j(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        api.Z4.NavigationFragment.n(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** k()Le7/g; */
    public static Object k() throws Throwable {
        Object o0 = null;
        o0 = api.Z4.NavigationFragment.i;
        return o0;
    }

    /** m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View; */
    public static Object m(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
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
                    arg1 = ((api.Z4.NavigationFragment) o1).l(o2, i3, i4, o5, o6);
                    return arg1;
                case 8:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: initNavDestination";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(Lt7/a;LZ4/k;IILkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg6);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    try {
                        ((api.t7.Functions$a) arg1).invoke();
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
                        arg5 = api.e7.Unit.a;
                        ((api.Z4.NavigationFragment) arg2).o(arg3, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.Z4.NavigationFragment.e;
                    arg1 = api.Z4.NavigationFragment$b.a(arg1);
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
                    ((api.C3.AsyncLoggerDecorator) arg1).error(arg2);
                case 7:
                    return;
            }
        }
    }

    /** p(LZ4/k;ILandroid/os/Bundle;ILjava/lang/Object;)V */
    public static void p(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: navigate";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(LZ4/k;ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void q(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$errorMessage";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.Z4.NavigationFragment) arg1).r(arg2, arg3, arg4);
        return;
    }

    /** t(LZ4/k;[IILandroid/os/Bundle;ILjava/lang/Object;)V */
    public static void t(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 != null) { block = 4; continue; }
                case 1:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 3; continue; }
                case 2:
                    iA3 = 0;
                    arg4 = null;
                case 3:
                    ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: navigateThrough";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** u(LZ4/k;[IILjava/lang/String;Landroid/os/Bundle;)V */
    public static void u(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$intermediateWaypoints";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$errorMessage";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    i2 = ((int[]) arg2)[i1];
                    ((api.Z4.NavigationFragment) arg1).r(i2, arg4, arg5);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    ((api.Z4.NavigationFragment) arg1).r(arg3, arg4, arg5);
                case 5:
                    return;
            }
        }
    }

    /** l(Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;)Landroid/view/View; */
    public static Object l(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA2 = null;
        int i3 = 0, i4 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.android.view.View) arg1).findViewById(arg2);
        o6 = api.Z4.j.$allocate();
        o0 = o6;
        o1 = arg4;
        o2 = self;
        i3 = arg3;
        i4 = arg2;
        o5 = arg5;
        ((api.Z4.j) o0).$init(o1, o2, i3, i4, o5);
        ((api.android.view.View) arg1).setOnClickListener(o6);
        oA2 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
        return arg1;
    }

    /** o(ILandroid/os/Bundle;)V */
    public static void o(Object self, int resId, Object args) throws Throwable {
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
                    o2 = api.Z4.i.$allocate();
                    ((api.Z4.i) o2).$init(self, resId, o0, args);
                    ((api.android.view.View) o1).post(o2);
                    block = 3; continue;
                case 2:
                    ((api.Z4.NavigationFragment) self).r(resId, o0, args);
                case 3:
                    return;
            }
        }
    }

    /** r(ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void r(Object self, int destination, Object errorMessage, Object args) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z4.NavigationFragment.e;
                    o0 = api.Z4.NavigationFragment$b.a(o0);
                case 1:
                    try {
                        o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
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
                    ((api.C3.Logger) o0).error(errorMessage, oA1);
                case 5:
                    return;
            }
        }
    }

    /** s([IILandroid/os/Bundle;)V */
    public static void s(Object self, Object intermediateWaypoints, int arg2, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "intermediateWaypoints";
                    api.kotlin.jvm.internal.Intrinsics.g(intermediateWaypoints, o0);
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ", ";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = intermediateWaypoints;
                    o0 = api.f7.i.d0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while trying to navigate to destination ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o2 = " via ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o7 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.Z4.h.$allocate();
                    o3 = o1;
                    o4 = self;
                    o5 = intermediateWaypoints;
                    i6 = arg2;
                    o8 = args;
                    ((api.Z4.h) o3).$init(o4, o5, i6, o7, o8);
                    ((api.android.view.View) o0).post(o1);
                    block = 7; continue;
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(intermediateWaypoints);
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    i2 = ((int[]) intermediateWaypoints)[i1];
                    ((api.Z4.NavigationFragment) self).r(i2, o7, args);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    ((api.Z4.NavigationFragment) self).r(arg2, o7, args);
                case 7:
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
