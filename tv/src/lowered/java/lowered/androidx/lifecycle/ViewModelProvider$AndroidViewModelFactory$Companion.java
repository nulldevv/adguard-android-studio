package lowered.androidx.lifecycle;

/** androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion */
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
    public static Object defaultFactory$lifecycle_viewmodel_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.androidx.lifecycle.HasDefaultViewModelProviderFactory ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.HasDefaultViewModelProviderFactory.class);
                    arg1 = ((api.androidx.lifecycle.HasDefaultViewModelProviderFactory) arg1).getDefaultViewModelProviderFactory();
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.Companion;
                    arg1 = ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion) arg1).getInstance();
                case 3:
                    return arg1;
            }
        }
    }

    /** getInstance(Landroid/app/Application;)Landroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory; */
    public static Object getInstance(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "application";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.access$getSInstance$cp();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.$allocate();
                    ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) o0).$init(arg1);
                    api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.access$setSInstance$cp(o0);
                case 2:
                    arg1 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.access$getSInstance$cp();
                    api.kotlin.jvm.internal.p.c(arg1);
                    return arg1;
            }
        }
    }
}
