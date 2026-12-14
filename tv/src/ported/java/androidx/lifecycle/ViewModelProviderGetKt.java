package androidx.lifecycle;

/** ViewModelProvider.kt */
public final class ViewModelProviderGetKt {
    private ViewModelProviderGetKt() {}

    public static final androidx.lifecycle.viewmodel.CreationExtras defaultCreationExtras(androidx.lifecycle.ViewModelStoreOwner owner) {
        kotlin.jvm.internal.p.f((Object) owner, "owner");
        boolean flag = owner instanceof androidx.lifecycle.HasDefaultViewModelProviderFactory;
        if (!flag) {
            androidx.lifecycle.viewmodel.CreationExtras$Empty empty = androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
            return empty;
        }
        androidx.lifecycle.HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = (androidx.lifecycle.HasDefaultViewModelProviderFactory) owner;
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
        return creationExtras;
    }

    public static final androidx.lifecycle.ViewModel get(androidx.lifecycle.ViewModelProvider viewModelProvider) {
        kotlin.jvm.internal.p.f((Object) viewModelProvider, "<this>");
        kotlin.jvm.internal.p.l(4, "VM");
        Class type = androidx.lifecycle.ViewModel.class;
        return viewModelProvider.get(type);
    }
}
