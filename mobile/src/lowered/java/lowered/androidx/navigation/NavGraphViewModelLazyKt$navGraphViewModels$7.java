package lowered.androidx.navigation;

/** NavGraphViewModelLazy.kt (androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) */
public final class NavGraphViewModelLazyKt$navGraphViewModels$7 {
    /** Le7/g; */
    public Object $backStackEntry$delegate;
    /** Lt7/a; */
    public Object $extrasProducer;

    /** <init>(Lt7/a;Le7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) self).$extrasProducer = arg1;
        ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) self).$backStackEntry$delegate = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) self).$extrasProducer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.viewmodel.CreationExtras.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) self).$backStackEntry$delegate;
                    o0 = api.androidx.navigation.NavGraphViewModelLazyKt.access$navGraphViewModels$lambda$u002d3(o0);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDefaultViewModelCreationExtras();
                case 3:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7) self).invoke();
        return o0;
    }
}
