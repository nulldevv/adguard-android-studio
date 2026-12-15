package lowered.androidx.fragment.app;

/** FragmentViewModelLazy.kt (androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3) */
public final class FragmentViewModelLazyKt$viewModels$3 {
    /** Le7/g; */
    public Object $owner$delegate;

    /** <init>(Le7/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3) self).$owner$delegate = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3) self).$owner$delegate;
                    o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.access$viewModels$lambda$u002d0(o0);
                    i1 = (o0 instanceof api.androidx.lifecycle.HasDefaultViewModelProviderFactory ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.HasDefaultViewModelProviderFactory.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.lifecycle.HasDefaultViewModelProviderFactory) o0).getDefaultViewModelCreationExtras();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
                case 6:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3) self).invoke();
        return o0;
    }
}
