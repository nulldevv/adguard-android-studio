package lowered.androidx.fragment.app;

/** FragmentViewModelLazy.kt (androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) */
public final class FragmentViewModelLazyKt$viewModels$4 {
    /** Le7/g; */
    public Object $owner$delegate;
    /** Landroidx/fragment/app/Fragment; */
    public Object $this_viewModels;

    /** <init>(Landroidx/fragment/app/Fragment;Le7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) self).$this_viewModels = arg1;
        ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) self).$owner$delegate = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) self).$owner$delegate;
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
                    o0 = ((api.androidx.lifecycle.HasDefaultViewModelProviderFactory) o0).getDefaultViewModelProviderFactory();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) self).$this_viewModels;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getDefaultViewModelProviderFactory();
                    o1 = "defaultViewModelProviderFactory";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 6:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4) self).invoke();
        return o0;
    }
}
