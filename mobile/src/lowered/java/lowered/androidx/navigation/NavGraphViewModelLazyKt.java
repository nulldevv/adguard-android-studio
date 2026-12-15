package lowered.androidx.navigation;

/** NavGraphViewModelLazy.kt (androidx.navigation.NavGraphViewModelLazyKt) */
public final class NavGraphViewModelLazyKt {

    /** access$navGraphViewModels$lambda-0(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object access$navGraphViewModels$lambda$u002d0(Object arg1) throws Throwable {
        arg1 = api.androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels$lambda$u002d0(arg1);
        return arg1;
    }

    /** access$navGraphViewModels$lambda-1(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object access$navGraphViewModels$lambda$u002d1(Object arg1) throws Throwable {
        arg1 = api.androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels$lambda$u002d1(arg1);
        return arg1;
    }

    /** access$navGraphViewModels$lambda-2(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object access$navGraphViewModels$lambda$u002d2(Object arg1) throws Throwable {
        arg1 = api.androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels$lambda$u002d2(arg1);
        return arg1;
    }

    /** access$navGraphViewModels$lambda-3(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object access$navGraphViewModels$lambda$u002d3(Object arg1) throws Throwable {
        arg1 = api.androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels$lambda$u002d3(arg1);
        return arg1;
    }

    /** navGraphViewModels(Landroidx/fragment/app/Fragment;ILt7/a;)Le7/g; */
    public static Object navGraphViewModels(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2) o0).$init(arg1, arg2);
                    oA1 = api.e7.h.b(o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1) o0).$init(oA1);
                    i1 = 4;
                    o2 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i1, o2);
                    o1 = api.androidx.lifecycle.ViewModel.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o2 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1) o2).$init(oA1);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2) arg3).$init(oA1);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o1, o0, o2, arg3);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels(Landroidx/fragment/app/Fragment;ILt7/a;Lt7/a;)Le7/g; */
    public static Object navGraphViewModels2(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4) o0).$init(arg1, arg2);
                    oA1 = api.e7.h.b(o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2) o0).$init(oA1);
                    i1 = 4;
                    o2 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i1, o2);
                    o1 = api.androidx.lifecycle.ViewModel.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o2 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3) o2).$init(arg3, oA1);
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    arg4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4) arg4).$init(oA1);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o1, o0, o2, arg4);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lt7/a;)Le7/g; */
    public static Object navGraphViewModels3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "navGraphRoute";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6) o0).$init(arg1, arg2);
                    arg2 = api.e7.h.b(o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3) o0).$init(arg2);
                    i1 = 4;
                    o2 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i1, o2);
                    o1 = api.androidx.lifecycle.ViewModel.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o2 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5) o2).$init(arg2);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6) arg3).$init(arg2);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o1, o0, o2, arg3);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lt7/a;Lt7/a;)Le7/g; */
    public static Object navGraphViewModels4(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "navGraphRoute";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8) o0).$init(arg1, arg2);
                    arg2 = api.e7.h.b(o0);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4) o0).$init(arg2);
                    i1 = 4;
                    o2 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i1, o2);
                    o1 = api.androidx.lifecycle.ViewModel.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o2 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) o2).$init(arg3, arg2);
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    arg4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8) arg4).$init(arg2);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o1, o0, o2, arg4);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels$default(Landroidx/fragment/app/Fragment;ILt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object navGraphViewModels$default(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null, oA3 = null;
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    oA3 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA3);
                    oA3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2) oA3).$init(arg1, arg2);
                    oA1 = api.e7.h.b(oA3);
                    oA3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1) oA3).$init(oA1);
                    iA4 = 4;
                    o0 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(iA4, o0);
                    arg5 = api.androidx.lifecycle.ViewModel.class;
                    arg5 = api.kotlin.jvm.internal.Reflection.b(arg5);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1) o0).$init(oA1);
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2) arg3).$init(oA1);
                case 4:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, arg5, oA3, o0, arg3);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels$default(Landroidx/fragment/app/Fragment;ILt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object navGraphViewModels$default$2(Object arg1, int arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, oA1 = null, oA4 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = o0;
                case 2:
                    iA5 = 4;
                    arg5 = arg5 & iA5;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = o0;
                case 4:
                    oA4 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA4);
                    oA4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4) oA4).$init(arg1, arg2);
                    oA1 = api.e7.h.b(oA4);
                    oA4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2) oA4).$init(oA1);
                    o0 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(iA5, o0);
                    arg6 = api.androidx.lifecycle.ViewModel.class;
                    arg6 = api.kotlin.jvm.internal.Reflection.b(arg6);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3) o0).$init(arg3, oA1);
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    arg4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4) arg4).$init(oA1);
                case 6:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, arg6, oA4, o0, arg4);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels$default(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object navGraphViewModels$default$3(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    oA3 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA3);
                    oA3 = "navGraphRoute";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, oA3);
                    oA3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6) oA3).$init(arg1, arg2);
                    arg2 = api.e7.h.b(oA3);
                    oA3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3) oA3).$init(arg2);
                    iA4 = 4;
                    o0 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(iA4, o0);
                    arg5 = api.androidx.lifecycle.ViewModel.class;
                    arg5 = api.kotlin.jvm.internal.Reflection.b(arg5);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5) o0).$init(arg2);
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6) arg3).$init(arg2);
                case 4:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, arg5, oA3, o0, arg3);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels$default(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object navGraphViewModels$default$4(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, oA4 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = o0;
                case 2:
                    iA5 = 4;
                    arg5 = arg5 & iA5;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = o0;
                case 4:
                    oA4 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA4);
                    oA4 = "navGraphRoute";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, oA4);
                    oA4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8) oA4).$init(arg1, arg2);
                    arg2 = api.e7.h.b(oA4);
                    oA4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4) oA4).$init(arg2);
                    o0 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(iA5, o0);
                    arg6 = api.androidx.lifecycle.ViewModel.class;
                    arg6 = api.kotlin.jvm.internal.Reflection.b(arg6);
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) o0).$init(arg3, arg2);
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    arg4 = api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8.$allocate();
                    ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8) arg4).$init(arg2);
                case 6:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, arg6, oA4, o0, arg4);
                    return arg1;
            }
        }
    }

    /** navGraphViewModels$lambda-0(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object navGraphViewModels$lambda$u002d0(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavBackStackEntry.class);
        return arg1;
    }

    /** navGraphViewModels$lambda-1(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object navGraphViewModels$lambda$u002d1(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavBackStackEntry.class);
        return arg1;
    }

    /** navGraphViewModels$lambda-2(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object navGraphViewModels$lambda$u002d2(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavBackStackEntry.class);
        return arg1;
    }

    /** navGraphViewModels$lambda-3(Le7/g;)Landroidx/navigation/NavBackStackEntry; */
    public static Object navGraphViewModels$lambda$u002d3(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavBackStackEntry.class);
        return arg1;
    }
}
