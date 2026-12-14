package androidx.navigation;

/** NavHostController.kt */
public class NavHostController extends androidx.navigation.NavController {
    public NavHostController(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.p.f((Object) context, "context");
    }

    public final void enableOnBackPressed(boolean flag) {
        super.enableOnBackPressed(flag);
    }

    public final void setLifecycleOwner(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.f((Object) owner, "owner");
        super.setLifecycleOwner(owner);
    }

    public final void setOnBackPressedDispatcher(androidx.activity.OnBackPressedDispatcher dispatcher) {
        kotlin.jvm.internal.p.f((Object) dispatcher, "dispatcher");
        super.setOnBackPressedDispatcher(dispatcher);
    }

    public final void setViewModelStore(androidx.lifecycle.ViewModelStore viewModelStore) {
        kotlin.jvm.internal.p.f((Object) viewModelStore, "viewModelStore");
        super.setViewModelStore(viewModelStore);
    }
}
