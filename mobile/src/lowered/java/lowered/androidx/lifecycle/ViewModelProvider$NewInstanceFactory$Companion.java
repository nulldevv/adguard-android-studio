package lowered.androidx.lifecycle;

/** ViewModelProvider.kt (androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion) */
public final class ViewModelProvider$NewInstanceFactory$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion) self).$init();
        return;
    }

    /** getInstance$annotations()V */
    public static void getInstance$annotations() throws Throwable {
        return;
    }

    /** getInstance()Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory; */
    public static Object getInstance(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.access$getSInstance$cp();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.$allocate();
                    ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory) o0).$init();
                    api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.access$setSInstance$cp(o0);
                case 2:
                    o0 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.access$getSInstance$cp();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    return o0;
            }
        }
    }
}
