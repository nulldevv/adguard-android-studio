package lowered.Z4;

/** NavigationFragmentActivity.kt (Z4.l) */
public final class NavigationFragmentActivity {
    /** LZ4/l$b; */
    public static Object t;
    /** LC3/a; */
    public static Object u;
    /** Lkotlin/jvm/functions/Function1; */
    public Object navGraphIdLambda;
    public int navHostId;
    /** Landroidx/navigation/NavController; */
    public Object navController;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.Z4.NavigationFragmentActivity$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z4.NavigationFragmentActivity$b) o0).$init(o1);
        api.Z4.NavigationFragmentActivity.t = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.Z4.NavigationFragmentActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.Z4.NavigationFragmentActivity.u = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int navGraphId, int navHostId) throws Throwable {
        Object o0 = null;
        o0 = api.Z4.NavigationFragmentActivity$a.$allocate();
        ((api.Z4.NavigationFragmentActivity$a) o0).$init(navGraphId);
        ((api.Z4.NavigationFragmentActivity) self).$init(o0, navHostId);
        return;
    }

    /** <init>(IIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.i3.f.K;
                case 2:
                    ((api.Z4.NavigationFragmentActivity) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** <init>(Lkotlin/jvm/functions/Function1;I)V */
    public static void initialize$3(Object self, Object navGraphIdLambda, int navHostId) throws Throwable {
        Object o0 = null;
        o0 = "navGraphIdLambda";
        api.kotlin.jvm.internal.Intrinsics.g(navGraphIdLambda, o0);
        ((api.T4.SymbioticActivity) self).$init();
        ((api.Z4.NavigationFragmentActivity) self).navGraphIdLambda = navGraphIdLambda;
        ((api.Z4.NavigationFragmentActivity) self).navHostId = navHostId;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;IILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.i3.f.K;
                case 2:
                    ((api.Z4.NavigationFragmentActivity) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** I(Landroidx/fragment/app/Fragment;)Z */
    public static int I(Object self, Object fragment) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (fragment instanceof api.Z4.NavigationFragment ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    fragment = bridge.Runtime.cast(fragment, api.Z4.NavigationFragment.class);
                    iA1 = ((api.Z4.NavigationFragment) fragment).v();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    fragment = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** J()Landroidx/fragment/app/Fragment; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i1 = ((api.Z4.NavigationFragmentActivity) self).navHostId;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(i1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getChildFragmentManager();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** K()Landroidx/navigation/NavController; */
    public static Object getNavController(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.NavigationFragmentActivity) self).navController;
        return o0;
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.Z4.NavigationFragmentActivity.u;
                    o1 = "Unable to find current fragment!";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                    return;
                case 2:
                    i1 = ((api.Z4.NavigationFragmentActivity) self).I(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getArguments();
                    o0 = api.x3.BundleExtensions.a(o0);
                    if (o0 == null) { block = 12; continue; }
                case 5:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.Z4.NavigationFragmentActivity) self).navController;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.androidx.navigation.NavController) o1).popBackStack(i0, i2);
                    if (i1 != 0) { block = 11; continue; }
                case 7:
                    try {
                        o1 = ((api.Z4.NavigationFragmentActivity) self).navController;
                        if (o1 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.androidx.navigation.NavController) o1).navigate(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = caughtError;
                    o2 = api.Z4.NavigationFragmentActivity.u;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to navigate to back destination ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).warn(o0, o1);
                    ((api.Z4.NavigationFragmentActivity) self).N();
                case 11:
                    return;
                case 12:
                    ((api.Z4.NavigationFragmentActivity) self).N();
                    return;
            }
        }
    }

    /** M(ILandroid/os/Bundle;)V */
    public static void M(Object self, int resId, Object args) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).navController;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).navigate(resId, args);
                case 2:
                    return;
            }
        }
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).navController;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.navigation.NavController) o0).popBackStack();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.android.app.Activity) self).finishAfterTransition();
                    return;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.Z4.NavigationFragmentActivity) self).N();
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getArguments();
                    o0 = api.x3.BundleExtensions.a(o0);
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.Z4.NavigationFragmentActivity) self).navController;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.androidx.navigation.NavController) o1).popBackStack(i0, i2);
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    try {
                        o1 = ((api.Z4.NavigationFragmentActivity) self).navController;
                        if (o1 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.navigation.NavController) o1).navigate(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = caughtError;
                    o2 = api.Z4.NavigationFragmentActivity.u;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to navigate to back destination ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).warn(o0, o1);
                    ((api.Z4.NavigationFragmentActivity) self).N();
                case 9:
                    return;
                case 10:
                    ((api.Z4.NavigationFragmentActivity) self).N();
                    return;
            }
        }
    }

    /** P(Landroid/content/Intent;)V */
    public static void P(Object self, Object intent) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z4.NavigationCommand.d;
                    intent = ((api.Z4.NavigationCommand$a) o0).a(intent);
                    if (intent != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.Z4.NavigationCommand) intent).b();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).navController;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = ((api.Z4.NavigationCommand) intent).b();
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = ((api.Z4.NavigationCommand) intent).c();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 9:
                    if (i2 >= i1) { block = 11; continue; }
                case 10:
                    i3 = ((int[]) o0)[i2];
                    o4 = ((api.Z4.NavigationCommand) intent).a();
                    ((api.Z4.NavigationFragmentActivity) self).M(i3, o4);
                    i2 = i2 + 1;
                    block = 9; continue;
                case 11:
                    i0 = ((api.Z4.NavigationCommand) intent).b();
                    intent = ((api.Z4.NavigationCommand) intent).a();
                    ((api.Z4.NavigationFragmentActivity) self).M(i0, intent);
                    return;
            }
        }
    }

    /** Q(I)V */
    public static void Q(Object self, int navGraphId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.NavigationFragmentActivity) self).navController;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).setGraph(navGraphId);
                case 2:
                    return;
            }
        }
    }

    /** s(Landroid/content/Intent;)V */
    public static void s(Object self, Object intent) throws Throwable {
        ((api.T4.SymbioticActivity) self).$parent$s(intent);
        ((api.Z4.NavigationFragmentActivity) self).P(intent);
        return;
    }

    /** u(Landroid/os/Bundle;)V */
    public static void u(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "savedInstanceState";
                    api.kotlin.jvm.internal.Intrinsics.g(savedInstanceState, o0);
                    ((api.T4.SymbioticActivity) self).$parent$u(savedInstanceState);
                    o0 = ((api.Z4.NavigationFragmentActivity) self).navController;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).restoreState(savedInstanceState);
                case 2:
                    savedInstanceState = api.Z4.NavigationCommand.d;
                    o0 = ((api.android.app.Activity) self).getIntent();
                    ((api.Z4.NavigationCommand$a) savedInstanceState).a(o0);
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        ((api.T4.SymbioticActivity) self).$parent$v();
        o0 = ((api.android.app.Activity) self).getIntent();
        ((api.Z4.NavigationFragmentActivity) self).P(o0);
        return;
    }

    /** w(I)V */
    public static void w(Object self, int layoutResID) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$w(layoutResID);
                    layoutResID = ((api.Z4.NavigationFragmentActivity) self).navHostId;
                    oA1 = api.androidx.navigation.ActivityKt.findNavController(self, layoutResID);
                    ((api.Z4.NavigationFragmentActivity) self).navController = oA1;
                    oA1 = ((api.Z4.NavigationFragmentActivity) self).navGraphIdLambda;
                    oA1 = ((api.kotlin.jvm.functions.Function1) oA1).invoke(self);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Number.class);
                    layoutResID = ((api.java.lang.Number) oA1).intValue();
                    ((api.Z4.NavigationFragmentActivity) self).Q(layoutResID);
                    oA1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i0 = ((api.Z4.NavigationFragmentActivity) self).navHostId;
                    oA1 = ((api.androidx.fragment.app.FragmentManager) oA1).findFragmentById(i0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.Z4.NavigationFragmentActivity$c.$allocate();
                    ((api.Z4.NavigationFragmentActivity$c) o0).$init(self);
                    api.Z4.HostBackCallback.a(self, oA1, o0);
                case 2:
                    return;
            }
        }
    }
}
