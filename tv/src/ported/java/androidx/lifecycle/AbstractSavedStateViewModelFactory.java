package androidx.lifecycle;

/** AbstractSavedStateViewModelFactory.kt */
public abstract class AbstractSavedStateViewModelFactory extends androidx.lifecycle.ViewModelProvider$OnRequeryFactory implements androidx.lifecycle.ViewModelProvider$Factory {
    public static final androidx.lifecycle.AbstractSavedStateViewModelFactory$Companion Companion;
    public static final String TAG_SAVED_STATE_HANDLE_CONTROLLER = "androidx.lifecycle.savedstate.vm.tag";
    private android.os.Bundle defaultArgs;
    private androidx.lifecycle.Lifecycle lifecycle;
    private androidx.savedstate.SavedStateRegistry savedStateRegistry;

    static {
        androidx.lifecycle.AbstractSavedStateViewModelFactory$Companion companion = new androidx.lifecycle.AbstractSavedStateViewModelFactory$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public AbstractSavedStateViewModelFactory() {
        super();
    }

    public AbstractSavedStateViewModelFactory(androidx.savedstate.SavedStateRegistryOwner owner, android.os.Bundle bundle) {
        super();
        kotlin.jvm.internal.p.f((Object) owner, "owner");
        androidx.savedstate.SavedStateRegistry savedStateRegistry = owner.getSavedStateRegistry();
        this.savedStateRegistry = savedStateRegistry;
        androidx.lifecycle.Lifecycle lifecycle = ((androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
        this.lifecycle = lifecycle;
        this.defaultArgs = bundle;
    }

    private final androidx.lifecycle.ViewModel create(String text, Class type) {
        androidx.savedstate.SavedStateRegistry savedStateRegistry2 = this.savedStateRegistry;
        kotlin.jvm.internal.p.c((Object) savedStateRegistry2);
        androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
        kotlin.jvm.internal.p.c((Object) lifecycle2);
        android.os.Bundle bundle = this.defaultArgs;
        androidx.lifecycle.SavedStateHandleController savedStateHandleController = androidx.lifecycle.LegacySavedStateHandleController.create(savedStateRegistry2, lifecycle2, text, bundle);
        androidx.lifecycle.SavedStateHandle savedStateHandle = savedStateHandleController.getHandle();
        androidx.lifecycle.ViewModel viewModel = this.create(text, type, savedStateHandle);
        viewModel.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController);
        return viewModel;
    }

    public androidx.lifecycle.ViewModel create(Class modelClass) {
        kotlin.jvm.internal.p.f((Object) modelClass, "modelClass");
        String text = modelClass.getCanonicalName();
        if (text == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            throw illegalArgumentException;
        }
        androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
        if (lifecycle2 == null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            throw unsupportedOperationException;
        }
        return this.create(text, modelClass);
    }

    public androidx.lifecycle.ViewModel create(Class modelClass, androidx.lifecycle.viewmodel.CreationExtras extras) {
        kotlin.jvm.internal.p.f((Object) modelClass, "modelClass");
        kotlin.jvm.internal.p.f((Object) extras, "extras");
        androidx.lifecycle.viewmodel.CreationExtras$Key key = androidx.lifecycle.ViewModelProvider$NewInstanceFactory.VIEW_MODEL_KEY;
        Object object = extras.get(key);
        String text = (String) object;
        if (text == null) {
            IllegalStateException illegalStateException = new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            throw illegalStateException;
        }
        androidx.savedstate.SavedStateRegistry savedStateRegistry2 = this.savedStateRegistry;
        if (savedStateRegistry2 == null) {
            androidx.lifecycle.SavedStateHandle savedStateHandle = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
            return this.create(text, modelClass, savedStateHandle);
        }
        androidx.lifecycle.ViewModel viewModel = this.create(text, modelClass);
        return viewModel;
    }

    public abstract androidx.lifecycle.ViewModel create(String text, Class type, androidx.lifecycle.SavedStateHandle savedStateHandle);

    public void onRequery(androidx.lifecycle.ViewModel viewModel) {
        kotlin.jvm.internal.p.f((Object) viewModel, "viewModel");
        androidx.savedstate.SavedStateRegistry savedStateRegistry2 = this.savedStateRegistry;
        if (savedStateRegistry2 == null) {
            return;
        }
        kotlin.jvm.internal.p.c((Object) savedStateRegistry2);
        androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
        kotlin.jvm.internal.p.c((Object) lifecycle2);
        androidx.lifecycle.LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, savedStateRegistry2, lifecycle2);
    }
}
