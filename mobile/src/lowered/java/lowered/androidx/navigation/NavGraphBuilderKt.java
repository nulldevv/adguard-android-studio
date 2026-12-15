package lowered.androidx.navigation;

/** NavGraphBuilder.kt (androidx.navigation.NavGraphBuilderKt) */
public final class NavGraphBuilderKt {

    /** navigation(Landroidx/navigation/NavigatorProvider;IILkotlin/jvm/functions/Function1;)Landroidx/navigation/NavGraph; */
    public static Object navigation(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = api.androidx.navigation.NavGraphBuilder.$allocate();
        ((api.androidx.navigation.NavGraphBuilder) o0).$init(arg1, arg2, arg3);
        ((api.kotlin.jvm.functions.Function1) arg4).invoke(o0);
        arg1 = ((api.androidx.navigation.NavGraphBuilder) o0).build();
        return arg1;
    }

    /** navigation(Landroidx/navigation/NavigatorProvider;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/NavGraph; */
    public static Object navigation2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "startDestination";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = api.androidx.navigation.NavGraphBuilder.$allocate();
        ((api.androidx.navigation.NavGraphBuilder) o0).$init(arg1, arg2, arg3);
        ((api.kotlin.jvm.functions.Function1) arg4).invoke(o0);
        arg1 = ((api.androidx.navigation.NavGraphBuilder) o0).build();
        return arg1;
    }

    /** navigation(Landroidx/navigation/NavGraphBuilder;IILkotlin/jvm/functions/Function1;)V */
    public static void navigation3(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = api.androidx.navigation.NavGraphBuilder.$allocate();
        o1 = ((api.androidx.navigation.NavGraphBuilder) arg1).getProvider();
        ((api.androidx.navigation.NavGraphBuilder) o0).$init(o1, arg2, arg3);
        ((api.kotlin.jvm.functions.Function1) arg4).invoke(o0);
        ((api.androidx.navigation.NavGraphBuilder) arg1).destination(o0);
        return;
    }

    /** navigation(Landroidx/navigation/NavGraphBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void navigation4(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "startDestination";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = api.androidx.navigation.NavGraphBuilder.$allocate();
        o1 = ((api.androidx.navigation.NavGraphBuilder) arg1).getProvider();
        ((api.androidx.navigation.NavGraphBuilder) o0).$init(o1, arg2, arg3);
        ((api.kotlin.jvm.functions.Function1) arg4).invoke(o0);
        ((api.androidx.navigation.NavGraphBuilder) arg1).destination(o0);
        return;
    }

    /** navigation$default(Landroidx/navigation/NavigatorProvider;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/navigation/NavGraph; */
    public static Object navigation$default(Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA1 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 1;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    oA4 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA4);
                    oA4 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, oA4);
                    oA4 = api.androidx.navigation.NavGraphBuilder.$allocate();
                    ((api.androidx.navigation.NavGraphBuilder) oA4).$init(arg1, arg2, arg3);
                    ((api.kotlin.jvm.functions.Function1) arg4).invoke(oA4);
                    arg1 = ((api.androidx.navigation.NavGraphBuilder) oA4).build();
                    return arg1;
            }
        }
    }

    /** navigation$default(Landroidx/navigation/NavigatorProvider;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/navigation/NavGraph; */
    public static Object navigation$default$2(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    oA4 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, oA4);
                    oA4 = "startDestination";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, oA4);
                    oA4 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, oA4);
                    oA4 = api.androidx.navigation.NavGraphBuilder.$allocate();
                    ((api.androidx.navigation.NavGraphBuilder) oA4).$init(arg1, arg2, arg3);
                    ((api.kotlin.jvm.functions.Function1) arg4).invoke(oA4);
                    arg1 = ((api.androidx.navigation.NavGraphBuilder) oA4).build();
                    return arg1;
            }
        }
    }
}
