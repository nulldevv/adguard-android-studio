package lowered.androidx.activity;

/** ActivityViewModelLazy.kt (androidx.activity.ActivityViewModelLazyKt) */
public final class ActivityViewModelLazyKt {

    /** viewModels(Landroidx/activity/ComponentActivity;Lt7/a;)Le7/g; */
    public static Object viewModels(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$1.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$1) arg2).$init(arg1);
                case 2:
                    o0 = api.androidx.lifecycle.ViewModelLazy.$allocate();
                    i1 = 4;
                    o2 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i1, o2);
                    o1 = api.androidx.lifecycle.ViewModel.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o2 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$1.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$1) o2).$init(arg1);
                    o3 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$2.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$2) o3).$init(arg1);
                    ((api.androidx.lifecycle.ViewModelLazy) o0).$init(o1, o2, arg2, o3);
                    return o0;
            }
        }
    }

    /** viewModels(Landroidx/activity/ComponentActivity;Lt7/a;Lt7/a;)Le7/g; */
    public static Object viewModels2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$2.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$2) arg3).$init(arg1);
                case 2:
                    o0 = api.androidx.lifecycle.ViewModelLazy.$allocate();
                    i1 = 4;
                    o2 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(i1, o2);
                    o1 = api.androidx.lifecycle.ViewModel.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o2 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$3.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$3) o2).$init(arg1);
                    o3 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$4.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$4) o3).$init(arg2, arg1);
                    ((api.androidx.lifecycle.ViewModelLazy) o0).$init(o1, o2, arg3, o3);
                    return o0;
            }
        }
    }

    /** viewModels$default(Landroidx/activity/ComponentActivity;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object viewModels$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0, iA3 = 0;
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
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$1.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$1) arg2).$init(arg1);
                case 4:
                    oA2 = api.androidx.lifecycle.ViewModelLazy.$allocate();
                    iA3 = 4;
                    o0 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(iA3, o0);
                    arg4 = api.androidx.lifecycle.ViewModel.class;
                    arg4 = api.kotlin.jvm.internal.Reflection.b(arg4);
                    o0 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$1.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$1) o0).$init(arg1);
                    o1 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$2.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$2) o1).$init(arg1);
                    ((api.androidx.lifecycle.ViewModelLazy) oA2).$init(arg4, o0, arg2, o1);
                    return oA2;
            }
        }
    }

    /** viewModels$default(Landroidx/activity/ComponentActivity;Lt7/a;Lt7/a;ILjava/lang/Object;)Le7/g; */
    public static Object viewModels$default$2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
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
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$2.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$factoryPromise$2) arg3).$init(arg1);
                case 6:
                    oA3 = api.androidx.lifecycle.ViewModelLazy.$allocate();
                    iA4 = 4;
                    o0 = "VM";
                    api.kotlin.jvm.internal.Intrinsics.m(iA4, o0);
                    arg5 = api.androidx.lifecycle.ViewModel.class;
                    arg5 = api.kotlin.jvm.internal.Reflection.b(arg5);
                    o0 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$3.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$3) o0).$init(arg1);
                    o1 = api.androidx.activity.ActivityViewModelLazyKt$viewModels$4.$allocate();
                    ((api.androidx.activity.ActivityViewModelLazyKt$viewModels$4) o1).$init(arg2, arg1);
                    ((api.androidx.lifecycle.ViewModelLazy) oA3).$init(arg5, o0, arg3, o1);
                    return oA3;
            }
        }
    }
}
