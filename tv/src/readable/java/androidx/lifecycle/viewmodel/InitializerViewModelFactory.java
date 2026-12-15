package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider$Factory;
import kotlin.jvm.internal.p;

@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u001a\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\u0006\u0012\u0002\b\u00030\u0004\u00a2\u0006\u0002\u0010\u0005J-\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\b0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016\u00a2\u0006\u0002\u0010\u000eR\u001c\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0006\u00a8\u0006\u000f"},
    d2 = {"Landroidx/lifecycle/viewmodel/InitializerViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "initializers", "", "Landroidx/lifecycle/viewmodel/ViewModelInitializer;", "([Landroidx/lifecycle/viewmodel/ViewModelInitializer;)V", "[Landroidx/lifecycle/viewmodel/ViewModelInitializer;", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "extras", "Landroidx/lifecycle/viewmodel/CreationExtras;", "(Ljava/lang/Class;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/ViewModel;", "lifecycle-viewmodel_release"},
    k = 1,
    mv = {1, 8, 0},
    xi = 48
)
public final class InitializerViewModelFactory implements ViewModelProvider$Factory {
    private final ViewModelInitializer[] initializers;

    public InitializerViewModelFactory(ViewModelInitializer... initializers2) {
        p.f(initializers2, "initializers");
        this.initializers = initializers2;
    }

    public ViewModel create(Class modelClass, CreationExtras extras) {
        p.f(modelClass, "modelClass");
        p.f(extras, "extras");
        ViewModelInitializer[] initializers = this.initializers;
        int number = initializers.length;
        int number2 = 0;

        ViewModel viewModel;
        for (viewModel = null; number2 < number; number2++) {
            ViewModelInitializer viewModelInitializer = initializers[number2];
            if (p.a(viewModelInitializer.getClazz$lifecycle_viewmodel_release(), modelClass)) {
                Object value = viewModelInitializer.getInitializer$lifecycle_viewmodel_release().invoke(extras);
                if (value instanceof ViewModel) {
                    viewModel = (ViewModel)value;
                } else {
                    viewModel = null;
                }
            }
        }

        if (viewModel != null) {
            return viewModel;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("No initializer set for given class ");
            builder.append(modelClass.getName());
            throw new IllegalArgumentException(builder.toString());
        }
    }
}
