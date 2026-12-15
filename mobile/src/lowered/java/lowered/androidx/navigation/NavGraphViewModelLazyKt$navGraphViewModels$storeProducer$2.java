package lowered.androidx.navigation;

/** NavGraphViewModelLazy.kt (androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2) */
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 {
    /** Le7/g; */
    public Object $backStackEntry$delegate;

    /** <init>(Le7/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2) self).$backStackEntry$delegate = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Landroidx/lifecycle/ViewModelStore; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2) self).$backStackEntry$delegate;
        o0 = api.androidx.navigation.NavGraphViewModelLazyKt.access$navGraphViewModels$lambda$u002d1(o0);
        o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getViewModelStore();
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2) self).invoke();
        return o0;
    }
}
