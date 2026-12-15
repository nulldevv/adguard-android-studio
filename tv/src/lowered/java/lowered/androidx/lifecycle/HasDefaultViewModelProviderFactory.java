package lowered.androidx.lifecycle;

/** HasDefaultViewModelProviderFactory.kt (androidx.lifecycle.HasDefaultViewModelProviderFactory) */
public abstract class HasDefaultViewModelProviderFactory {

    /** getDefaultViewModelProviderFactory()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public abstract Object getDefaultViewModelProviderFactory();

    /** getDefaultViewModelCreationExtras()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object getDefaultViewModelCreationExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
        return o0;
    }
}
