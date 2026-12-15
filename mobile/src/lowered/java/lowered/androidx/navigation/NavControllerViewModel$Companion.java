package lowered.androidx.navigation;

/** NavControllerViewModel.kt (androidx.navigation.NavControllerViewModel$Companion) */
public final class NavControllerViewModel$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavControllerViewModel$Companion) self).$init();
        return;
    }

    /** getInstance(Landroidx/lifecycle/ViewModelStore;)Landroidx/navigation/NavControllerViewModel; */
    public static Object getInstance(Object self, Object viewModelStore) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "viewModelStore";
        api.kotlin.jvm.internal.Intrinsics.g(viewModelStore, o0);
        o0 = api.androidx.lifecycle.ViewModelProvider.$allocate();
        o3 = api.androidx.navigation.NavControllerViewModel.access$getFACTORY$cp();
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        o2 = viewModelStore;
        ((api.androidx.lifecycle.ViewModelProvider) o1).$init(o2, o3, o4, i5, o6);
        viewModelStore = api.androidx.navigation.NavControllerViewModel.class;
        viewModelStore = ((api.androidx.lifecycle.ViewModelProvider) o0).get(viewModelStore);
        viewModelStore = bridge.Runtime.cast(viewModelStore, api.androidx.navigation.NavControllerViewModel.class);
        return viewModelStore;
    }
}
