package lowered.androidx.savedstate;

/** SavedStateRegistryController.kt (androidx.savedstate.SavedStateRegistryController$Companion) */
public final class SavedStateRegistryController$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.savedstate.SavedStateRegistryController$Companion) self).$init();
        return;
    }

    /** create(Landroidx/savedstate/SavedStateRegistryOwner;)Landroidx/savedstate/SavedStateRegistryController; */
    public static Object create(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
        o0 = api.androidx.savedstate.SavedStateRegistryController.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.savedstate.SavedStateRegistryController) o0).$init(owner, o1);
        return o0;
    }
}
