package lowered.androidx.lifecycle;

/** ViewModelProvider.kt (androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion) */
public final class ViewModelProvider$AndroidViewModelFactory$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion) self).$init();
        return;
    }

    /** defaultFactory$lifecycle_viewmodel_release(Landroidx/lifecycle/ViewModelStoreOwner;)Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object defaultFactory(Object self, Object owner) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
                    i0 = (owner instanceof api.androidx.lifecycle.HasDefaultViewModelProviderFactory ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    owner = bridge.Runtime.cast(owner, api.androidx.lifecycle.HasDefaultViewModelProviderFactory.class);
                    owner = ((api.androidx.lifecycle.HasDefaultViewModelProviderFactory) owner).getDefaultViewModelProviderFactory();
                    block = 3; continue;
                case 2:
                    owner = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.Companion;
                    owner = ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion) owner).getInstance();
                case 3:
                    return owner;
            }
        }
    }

    /** getInstance(Landroid/app/Application;)Landroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory; */
    public static Object getInstance(Object self, Object application) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "application";
                    api.kotlin.jvm.internal.Intrinsics.g(application, o0);
                    o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.access$getSInstance$cp();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.$allocate();
                    ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) o0).$init(application);
                    api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.access$setSInstance$cp(o0);
                case 2:
                    application = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.access$getSInstance$cp();
                    api.kotlin.jvm.internal.Intrinsics.d(application);
                    return application;
            }
        }
    }
}
