package androidx.lifecycle;

/** SavedStateViewModelFactory.kt */
public final class SavedStateViewModelFactory extends androidx.lifecycle.ViewModelProvider$OnRequeryFactory implements androidx.lifecycle.ViewModelProvider$Factory {
    private android.app.Application application;
    private android.os.Bundle defaultArgs;
    private final androidx.lifecycle.ViewModelProvider$Factory factory;
    private androidx.lifecycle.Lifecycle lifecycle;
    private androidx.savedstate.SavedStateRegistry savedStateRegistry;

    public SavedStateViewModelFactory() {
        super();
        androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory androidViewModelFactory = new androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory();
        this.factory = androidViewModelFactory;
    }

    public SavedStateViewModelFactory(android.app.Application application, androidx.savedstate.SavedStateRegistryOwner owner) {
        this(application, owner, (android.os.Bundle) null);
        kotlin.jvm.internal.p.g((Object) owner, "owner");
    }

    public SavedStateViewModelFactory(android.app.Application application, androidx.savedstate.SavedStateRegistryOwner owner, android.os.Bundle bundle) {
        super();
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        androidx.savedstate.SavedStateRegistry savedStateRegistry = owner.getSavedStateRegistry();
        this.savedStateRegistry = savedStateRegistry;
        androidx.lifecycle.Lifecycle lifecycle = ((androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
        this.lifecycle = lifecycle;
        this.defaultArgs = bundle;
        this.application = application;
        if (application == null) {
            androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory androidViewModelFactory = new androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory();
            this.factory = androidViewModelFactory;
            return;
        }
        androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion companion = androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.Companion;
        androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory androidViewModelFactory2 = companion.getInstance(application);
        this.factory = androidViewModelFactory2;
    }

    public androidx.lifecycle.ViewModel create(Class modelClass) {
        kotlin.jvm.internal.p.g((Object) modelClass, "modelClass");
        String text = modelClass.getCanonicalName();
        if (text == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            throw illegalArgumentException;
        }
        return this.create(text, modelClass);
    }

    public androidx.lifecycle.ViewModel create(Class modelClass, androidx.lifecycle.viewmodel.CreationExtras extras) {
        kotlin.jvm.internal.p.g((Object) modelClass, "modelClass");
        kotlin.jvm.internal.p.g((Object) extras, "extras");
        androidx.lifecycle.viewmodel.CreationExtras$Key key = androidx.lifecycle.ViewModelProvider$NewInstanceFactory.VIEW_MODEL_KEY;
        Object object = extras.get(key);
        String text = (String) object;
        if (text == null) {
            IllegalStateException illegalStateException = new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            throw illegalStateException;
        }
        androidx.lifecycle.viewmodel.CreationExtras$Key key2 = androidx.lifecycle.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
        Object object2 = extras.get(key2);
        if (object2 == null) {
            androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
            if (lifecycle2 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                throw illegalStateException2;
            }
            return this.create(text, modelClass);
        }
        androidx.lifecycle.viewmodel.CreationExtras$Key key3 = androidx.lifecycle.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY;
        Object object3 = extras.get(key3);
        if (object3 == null) {
            androidx.lifecycle.Lifecycle lifecycle3 = this.lifecycle;
            if (lifecycle3 == null) {
                IllegalStateException illegalStateException3 = new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                throw illegalStateException3;
            }
            return this.create(text, modelClass);
        }
        androidx.lifecycle.viewmodel.CreationExtras$Key key4 = androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY;
        Object object4 = extras.get(key4);
        android.app.Application application = (android.app.Application) object4;
        Class type = androidx.lifecycle.AndroidViewModel.class;
        boolean flag = type.isAssignableFrom(modelClass);
        if (!flag) {
            java.util.List list = androidx.lifecycle.SavedStateViewModelFactoryKt.access$getVIEWMODEL_SIGNATURE$p();
            java.lang.reflect.Constructor constructor = androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor(modelClass, list);
            if (constructor != null) {
                if (!flag) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                    Object[] array = new Object[] {savedStateHandle};
                    androidx.lifecycle.ViewModel viewModel = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor, array);
                    return viewModel;
                }
                if (application == null) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle2 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                    Object[] array2 = new Object[] {savedStateHandle2};
                    androidx.lifecycle.ViewModel viewModel2 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor, array2);
                    return viewModel2;
                }
                androidx.lifecycle.SavedStateHandle savedStateHandle3 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                Object[] array3 = new Object[] {application, savedStateHandle3};
                androidx.lifecycle.ViewModel viewModel3 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor, array3);
                return viewModel3;
            }
            androidx.lifecycle.ViewModelProvider$Factory factory2 = this.factory;
            return factory2.create(modelClass, extras);
        }
        if (application == null) {
            java.util.List list2 = androidx.lifecycle.SavedStateViewModelFactoryKt.access$getVIEWMODEL_SIGNATURE$p();
            java.lang.reflect.Constructor constructor2 = androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor(modelClass, list2);
            if (constructor2 != null) {
                if (!flag) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle4 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                    Object[] array4 = new Object[] {savedStateHandle4};
                    androidx.lifecycle.ViewModel viewModel4 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor2, array4);
                    return viewModel4;
                }
                if (application == null) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle5 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                    Object[] array5 = new Object[] {savedStateHandle5};
                    androidx.lifecycle.ViewModel viewModel5 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor2, array5);
                    return viewModel5;
                }
                androidx.lifecycle.SavedStateHandle savedStateHandle6 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                Object[] array6 = new Object[] {application, savedStateHandle6};
                androidx.lifecycle.ViewModel viewModel6 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor2, array6);
                return viewModel6;
            }
            androidx.lifecycle.ViewModelProvider$Factory factory3 = this.factory;
            return factory3.create(modelClass, extras);
        }
        java.util.List list3 = androidx.lifecycle.SavedStateViewModelFactoryKt.access$getANDROID_VIEWMODEL_SIGNATURE$p();
        java.lang.reflect.Constructor constructor3 = androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor(modelClass, list3);
        if (constructor3 != null) {
            if (!flag) {
                androidx.lifecycle.SavedStateHandle savedStateHandle7 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                Object[] array7 = new Object[] {savedStateHandle7};
                androidx.lifecycle.ViewModel viewModel7 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor3, array7);
                return viewModel7;
            }
            if (application == null) {
                androidx.lifecycle.SavedStateHandle savedStateHandle8 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
                Object[] array8 = new Object[] {savedStateHandle8};
                androidx.lifecycle.ViewModel viewModel8 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor3, array8);
                return viewModel8;
            }
            androidx.lifecycle.SavedStateHandle savedStateHandle9 = androidx.lifecycle.SavedStateHandleSupport.createSavedStateHandle(extras);
            Object[] array9 = new Object[] {application, savedStateHandle9};
            androidx.lifecycle.ViewModel viewModel9 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor3, array9);
            return viewModel9;
        }
        androidx.lifecycle.ViewModelProvider$Factory factory4 = this.factory;
        return factory4.create(modelClass, extras);
    }

    public final androidx.lifecycle.ViewModel create(String key, Class modelClass) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) modelClass, "modelClass");
        androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
        if (lifecycle2 == null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            throw unsupportedOperationException;
        }
        Class type = androidx.lifecycle.AndroidViewModel.class;
        boolean flag = type.isAssignableFrom(modelClass);
        if (!flag) {
            java.util.List list = androidx.lifecycle.SavedStateViewModelFactoryKt.access$getVIEWMODEL_SIGNATURE$p();
            java.lang.reflect.Constructor constructor = androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor(modelClass, list);
            if (constructor != null) {
                androidx.savedstate.SavedStateRegistry savedStateRegistry2 = this.savedStateRegistry;
                kotlin.jvm.internal.p.d((Object) savedStateRegistry2);
                android.os.Bundle bundle = this.defaultArgs;
                androidx.lifecycle.SavedStateHandleController savedStateHandleController = androidx.lifecycle.LegacySavedStateHandleController.create(savedStateRegistry2, lifecycle2, key, bundle);
                if (!flag) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle = savedStateHandleController.getHandle();
                    Object[] array = new Object[] {savedStateHandle};
                    androidx.lifecycle.ViewModel viewModel = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor, array);
                    viewModel.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController);
                    return viewModel;
                }
                android.app.Application application2 = this.application;
                if (application2 == null) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle2 = savedStateHandleController.getHandle();
                    Object[] array2 = new Object[] {savedStateHandle2};
                    androidx.lifecycle.ViewModel viewModel2 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor, array2);
                    viewModel2.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController);
                    return viewModel2;
                }
                kotlin.jvm.internal.p.d((Object) application2);
                androidx.lifecycle.SavedStateHandle savedStateHandle3 = savedStateHandleController.getHandle();
                Object[] array3 = new Object[] {application2, savedStateHandle3};
                androidx.lifecycle.ViewModel viewModel3 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor, array3);
                viewModel3.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController);
                return viewModel3;
            }
            android.app.Application application3 = this.application;
            if (application3 == null) {
                androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion companion = androidx.lifecycle.ViewModelProvider$NewInstanceFactory.Companion;
                androidx.lifecycle.ViewModelProvider$NewInstanceFactory newInstanceFactory = companion.getInstance();
                return newInstanceFactory.create(modelClass);
            }
            androidx.lifecycle.ViewModelProvider$Factory factory2 = this.factory;
            androidx.lifecycle.ViewModel viewModel4 = factory2.create(modelClass);
            return viewModel4;
        }
        android.app.Application application4 = this.application;
        if (application4 == null) {
            java.util.List list2 = androidx.lifecycle.SavedStateViewModelFactoryKt.access$getVIEWMODEL_SIGNATURE$p();
            java.lang.reflect.Constructor constructor2 = androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor(modelClass, list2);
            if (constructor2 != null) {
                androidx.savedstate.SavedStateRegistry savedStateRegistry3 = this.savedStateRegistry;
                kotlin.jvm.internal.p.d((Object) savedStateRegistry3);
                android.os.Bundle bundle2 = this.defaultArgs;
                androidx.lifecycle.SavedStateHandleController savedStateHandleController2 = androidx.lifecycle.LegacySavedStateHandleController.create(savedStateRegistry3, lifecycle2, key, bundle2);
                if (!flag) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle4 = savedStateHandleController2.getHandle();
                    Object[] array4 = new Object[] {savedStateHandle4};
                    androidx.lifecycle.ViewModel viewModel5 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor2, array4);
                    viewModel5.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController2);
                    return viewModel5;
                }
                android.app.Application application5 = this.application;
                if (application5 == null) {
                    androidx.lifecycle.SavedStateHandle savedStateHandle5 = savedStateHandleController2.getHandle();
                    Object[] array5 = new Object[] {savedStateHandle5};
                    androidx.lifecycle.ViewModel viewModel6 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor2, array5);
                    viewModel6.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController2);
                    return viewModel6;
                }
                kotlin.jvm.internal.p.d((Object) application5);
                androidx.lifecycle.SavedStateHandle savedStateHandle6 = savedStateHandleController2.getHandle();
                Object[] array6 = new Object[] {application5, savedStateHandle6};
                androidx.lifecycle.ViewModel viewModel7 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor2, array6);
                viewModel7.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController2);
                return viewModel7;
            }
            android.app.Application application6 = this.application;
            if (application6 == null) {
                androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion companion2 = androidx.lifecycle.ViewModelProvider$NewInstanceFactory.Companion;
                androidx.lifecycle.ViewModelProvider$NewInstanceFactory newInstanceFactory2 = companion2.getInstance();
                return newInstanceFactory2.create(modelClass);
            }
            androidx.lifecycle.ViewModelProvider$Factory factory3 = this.factory;
            androidx.lifecycle.ViewModel viewModel8 = factory3.create(modelClass);
            return viewModel8;
        }
        java.util.List list3 = androidx.lifecycle.SavedStateViewModelFactoryKt.access$getANDROID_VIEWMODEL_SIGNATURE$p();
        java.lang.reflect.Constructor constructor3 = androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor(modelClass, list3);
        if (constructor3 != null) {
            androidx.savedstate.SavedStateRegistry savedStateRegistry4 = this.savedStateRegistry;
            kotlin.jvm.internal.p.d((Object) savedStateRegistry4);
            android.os.Bundle bundle3 = this.defaultArgs;
            androidx.lifecycle.SavedStateHandleController savedStateHandleController3 = androidx.lifecycle.LegacySavedStateHandleController.create(savedStateRegistry4, lifecycle2, key, bundle3);
            if (!flag) {
                androidx.lifecycle.SavedStateHandle savedStateHandle7 = savedStateHandleController3.getHandle();
                Object[] array7 = new Object[] {savedStateHandle7};
                androidx.lifecycle.ViewModel viewModel9 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor3, array7);
                viewModel9.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController3);
                return viewModel9;
            }
            android.app.Application application7 = this.application;
            if (application7 == null) {
                androidx.lifecycle.SavedStateHandle savedStateHandle8 = savedStateHandleController3.getHandle();
                Object[] array8 = new Object[] {savedStateHandle8};
                androidx.lifecycle.ViewModel viewModel10 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor3, array8);
                viewModel10.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController3);
                return viewModel10;
            }
            kotlin.jvm.internal.p.d((Object) application7);
            androidx.lifecycle.SavedStateHandle savedStateHandle9 = savedStateHandleController3.getHandle();
            Object[] array9 = new Object[] {application7, savedStateHandle9};
            androidx.lifecycle.ViewModel viewModel11 = androidx.lifecycle.SavedStateViewModelFactoryKt.newInstance(modelClass, constructor3, array9);
            viewModel11.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", (Object) savedStateHandleController3);
            return viewModel11;
        }
        android.app.Application application8 = this.application;
        if (application8 == null) {
            androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion companion3 = androidx.lifecycle.ViewModelProvider$NewInstanceFactory.Companion;
            androidx.lifecycle.ViewModelProvider$NewInstanceFactory newInstanceFactory3 = companion3.getInstance();
            return newInstanceFactory3.create(modelClass);
        }
        androidx.lifecycle.ViewModelProvider$Factory factory4 = this.factory;
        androidx.lifecycle.ViewModel viewModel12 = factory4.create(modelClass);
        return viewModel12;
    }

    public void onRequery(androidx.lifecycle.ViewModel viewModel) {
        kotlin.jvm.internal.p.g((Object) viewModel, "viewModel");
        androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
        if (lifecycle2 == null) {
            return;
        }
        androidx.savedstate.SavedStateRegistry savedStateRegistry2 = this.savedStateRegistry;
        kotlin.jvm.internal.p.d((Object) savedStateRegistry2);
        androidx.lifecycle.Lifecycle lifecycle3 = this.lifecycle;
        kotlin.jvm.internal.p.d((Object) lifecycle3);
        androidx.lifecycle.LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, savedStateRegistry2, lifecycle3);
    }
}
