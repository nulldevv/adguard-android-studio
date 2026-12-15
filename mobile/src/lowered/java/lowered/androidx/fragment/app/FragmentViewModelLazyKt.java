package lowered.androidx.fragment.app;

/** FragmentViewModelLazy.kt (androidx.fragment.app.FragmentViewModelLazyKt) */
public final class FragmentViewModelLazyKt {

    /** access$viewModels$lambda-0(Le7/g;)Landroidx/lifecycle/ViewModelStoreOwner; */
    public static Object access$viewModels$lambda$u002d0(Object arg1) throws Throwable {
        arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.viewModels$lambda$u002d0(arg1);
        return arg1;
    }

    /** access$viewModels$lambda-1(Le7/g;)Landroidx/lifecycle/ViewModelStoreOwner; */
    public static Object access$viewModels$lambda$u002d1(Object arg1) throws Throwable {
        arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.viewModels$lambda$u002d1(arg1);
        return arg1;
    }

    /** activityViewModels(Landroidx/fragment/app/Fragment;Lt7/a;)Le7/g; */
    public static Object activityViewModels(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 4;
                    o1 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i0, o1);
                    o0 = api.androidx.lifecycle.ViewModel.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o1 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1) o1).$init(arg1);
                    o2 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2) o2).$init(arg1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3) arg2).$init(arg1);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o0, o1, o2, arg2);
                    return arg1;
            }
        }
    }

    /** activityViewModels(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;)Le7/g; */
    public static Object activityViewModels2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 4;
                    o1 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i0, o1);
                    o0 = api.androidx.lifecycle.ViewModel.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o1 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4) o1).$init(arg1);
                    o2 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5) o2).$init(arg2, arg1);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6) arg3).$init(arg1);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o0, o1, o2, arg3);
                    return arg1;
            }
        }
    }

    /** activityViewModels$default(Landroidx/fragment/app/Fragment;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object activityViewModels$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    oA2 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA2);
                    arg3 = 4;
                    arg4 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(arg3, arg4);
                    oA2 = api.androidx.lifecycle.ViewModel.class;
                    oA2 = api.kotlin.jvm.internal.Reflection.b(oA2);
                    arg4 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1) arg4).$init(arg1);
                    o0 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2) o0).$init(arg1);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3) arg2).$init(arg1);
                case 4:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, oA2, arg4, o0, arg2);
                    return arg1;
            }
        }
    }

    /** activityViewModels$default(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object activityViewModels$default$2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    oA3 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA3);
                    arg4 = 4;
                    arg5 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(arg4, arg5);
                    oA3 = api.androidx.lifecycle.ViewModel.class;
                    oA3 = api.kotlin.jvm.internal.Reflection.b(oA3);
                    arg5 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4) arg5).$init(arg1);
                    o0 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5) o0).$init(arg2, arg1);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6) arg3).$init(arg1);
                case 6:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, oA3, arg5, o0, arg3);
                    return arg1;
            }
        }
    }

    /** createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;)Le7/g; */
    public static Object createViewModelLazy(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "viewModelClass";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "storeProducer";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$1.$allocate();
        ((api.androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$1) o0).$init(arg1);
        arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, arg2, arg3, o0, arg4);
        return arg1;
    }

    /** createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g; */
    public static Object createViewModelLazy2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "viewModelClass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "storeProducer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "extrasProducer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    if (arg5 != null) { block = 2; continue; }
                case 1:
                    arg5 = api.androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1) arg5).$init(arg1);
                case 2:
                    arg1 = api.androidx.lifecycle.ViewModelLazy.$allocate();
                    ((api.androidx.lifecycle.ViewModelLazy) arg1).$init(arg2, arg3, arg5, arg4);
                    return arg1;
            }
        }
    }

    /** createViewModelLazy$default(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object createViewModelLazy$default(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** createViewModelLazy$default(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object createViewModelLazy$default$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA4 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$2.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$2) arg4).$init(arg1);
                case 2:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    iA4 = 0;
                    arg5 = null;
                case 4:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** viewModels(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;)Le7/g; */
    public static Object viewModels(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "ownerProducer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.e7.Lazy$k.NONE;
                    o1 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$2.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$2) o1).$init(arg2);
                    arg2 = api.e7.h.a(o0, o1);
                    i0 = 4;
                    o1 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i0, o1);
                    o0 = api.androidx.lifecycle.ViewModel.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o1 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2) o1).$init(arg2);
                    o2 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3) o2).$init(arg2);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) arg3).$init(arg1, arg2);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o0, o1, o2, arg3);
                    return arg1;
            }
        }
    }

    /** viewModels(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;Lt7/a;)Le7/g; */
    public static Object viewModels2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "ownerProducer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.e7.Lazy$k.NONE;
                    o1 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$4.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$4) o1).$init(arg2);
                    arg2 = api.e7.h.a(o0, o1);
                    i0 = 4;
                    o1 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i0, o1);
                    o0 = api.androidx.lifecycle.ViewModel.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o1 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6) o1).$init(arg2);
                    o2 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7) o2).$init(arg3, arg2);
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    arg4 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8) arg4).$init(arg1, arg2);
                case 2:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, o0, o1, o2, arg4);
                    return arg1;
            }
        }
    }

    /** viewModels$default(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object viewModels$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$1.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$1) arg2).$init(arg1);
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg3 = null;
                case 4:
                    oA3 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA3);
                    oA3 = "ownerProducer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, oA3);
                    oA3 = api.e7.Lazy$k.NONE;
                    arg5 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$2.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$2) arg5).$init(arg2);
                    arg2 = api.e7.h.a(oA3, arg5);
                    arg4 = 4;
                    arg5 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(arg4, arg5);
                    oA3 = api.androidx.lifecycle.ViewModel.class;
                    oA3 = api.kotlin.jvm.internal.Reflection.b(oA3);
                    arg5 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2) arg5).$init(arg2);
                    o0 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3) o0).$init(arg2);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) arg3).$init(arg1, arg2);
                case 6:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, oA3, arg5, o0, arg3);
                    return arg1;
            }
        }
    }

    /** viewModels$default(Landroidx/fragment/app/Fragment;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object viewModels$default$2(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, oA4 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$5.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$5) arg2).$init(arg1);
                case 2:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    iA5 = 4;
                    arg5 = arg5 & iA5;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = o0;
                case 6:
                    oA4 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA4);
                    oA4 = "ownerProducer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, oA4);
                    oA4 = api.e7.Lazy$k.NONE;
                    o0 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$4.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$owner$4) o0).$init(arg2);
                    arg2 = api.e7.h.a(oA4, o0);
                    oA4 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(iA5, oA4);
                    oA4 = api.androidx.lifecycle.ViewModel.class;
                    oA4 = api.kotlin.jvm.internal.Reflection.b(oA4);
                    arg6 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6) arg6).$init(arg2);
                    o0 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7) o0).$init(arg3, arg2);
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    arg4 = api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8.$allocate();
                    ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8) arg4).$init(arg1, arg2);
                case 8:
                    arg1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(arg1, oA4, arg6, o0, arg4);
                    return arg1;
            }
        }
    }

    /** viewModels$lambda-0(Le7/g;)Landroidx/lifecycle/ViewModelStoreOwner; */
    public static Object viewModels$lambda$u002d0(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ViewModelStoreOwner.class);
        return arg1;
    }

    /** viewModels$lambda-1(Le7/g;)Landroidx/lifecycle/ViewModelStoreOwner; */
    public static Object viewModels$lambda$u002d1(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ViewModelStoreOwner.class);
        return arg1;
    }
}
