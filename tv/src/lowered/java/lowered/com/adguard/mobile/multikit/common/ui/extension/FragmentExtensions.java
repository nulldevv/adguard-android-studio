package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** FragmentExtensions.kt (com.adguard.mobile.multikit.common.ui.extension.f) */
public final class FragmentExtensions {
    /** LF2/a; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = "extension.FragmentExtensions";
        o1 = ((api.F2.LoggerFactory) o1).a(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.LOG = o0;
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.j(arg1);
        return;
    }

    /** b(Landroidx/fragment/app/Fragment;ZLB6/a;)V */
    public static void b(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getView();
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    oA1 = api.X3.Snack.$allocate();
                    ((api.X3.Snack) oA1).$init(o0);
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    arg3 = ((api.B6.Functions$a) arg3).invoke();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    if (arg3 != null) { block = 8; continue; }
                case 7:
                    i1 = api.l2.g.a;
                    iA2 = 0;
                    arg3 = null;
                    o2 = new api.java.lang.Object[iA2];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    arg3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o0, i1, o2, o3, i4, o5);
                case 8:
                    oA1 = ((api.X3.AbstractSnackBuilder) oA1).r(arg3);
                    oA1 = bridge.Runtime.cast(oA1, api.X3.Snack.class);
                    ((api.X3.AbstractSnackBuilder) oA1).t();
                case 9:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    arg2 = (arg1 instanceof api.W3.NavigationFragmentActivity ? 1 : 0);
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.W3.NavigationFragmentActivity.class);
                    ((api.W3.NavigationFragmentActivity) arg1).G();
                    block = 14; continue;
                case 11:
                    if (arg1 == null) { block = 14; continue; }
                case 12:
                    arg1 = ((api.androidx.activity.ComponentActivity) arg1).getOnBackPressedDispatcher();
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.androidx.activity.OnBackPressedDispatcher) arg1).onBackPressed();
                case 14:
                    return;
            }
        }
    }

    /** c(Landroidx/fragment/app/Fragment;ZLB6/a;ILjava/lang/Object;)V */
    public static void c(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg3 = null;
                case 4:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** d(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                case 1:
                    try {
                        arg1 = api.androidx.navigation.fragment.FragmentKt.findNavController(arg1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    o1 = "The error occurred while finding the navigation controller";
                    ((api.F2.AsyncLoggerDecorator) o0).error(o1, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "formatArgs";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "defaultString";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg3);
                        if (i0 != 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.androidx.fragment.app.Fragment) arg1).getString(arg2);
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg3);
                        arg3 = api.java.util.Arrays.copyOf$2(arg3, i0);
                        arg1 = ((api.androidx.fragment.app.Fragment) arg1).getString(arg2, arg3);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    arg4 = arg1;
                    block = 8; continue;
                case 7:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.LOG;
                    arg3 = "The default string was returned, an exception was caught";
                    ((api.F2.AsyncLoggerDecorator) oA1).debug(arg3, arg1);
                case 8:
                    return arg4;
            }
        }
    }

    /** f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object f(Object arg1, int arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = "";
                case 2:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** g(Landroidx/fragment/app/Fragment;)V */
    public static void g(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getView();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.b(arg1, o0);
                case 3:
                    return;
            }
        }
    }

    /** h(Landroidx/fragment/app/Fragment;)V */
    public static void h(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.activity.ComponentActivity) arg1).getOnBackPressedDispatcher();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.activity.OnBackPressedDispatcher) arg1).onBackPressed();
                case 3:
                    return;
            }
        }
    }

    /** i(Landroidx/fragment/app/Fragment;LB6/a;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.extension.e) o0).$init(arg2);
                    ((api.android.app.Activity) arg1).runOnUiThread(o0);
                case 2:
                    return;
            }
        }
    }

    /** j(LB6/a;)V */
    public static void j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.B6.Functions$a) arg1).invoke();
        return;
    }
}
