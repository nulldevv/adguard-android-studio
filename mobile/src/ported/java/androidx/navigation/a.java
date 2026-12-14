package androidx.navigation;

/** R8$$SyntheticClass */
public final class a implements androidx.lifecycle.LifecycleEventObserver {
    public final androidx.navigation.NavController e;

    public a(androidx.navigation.NavController navController) {
        this.e = navController;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.navigation.NavController navController = this.e;
        androidx.navigation.NavController.a(navController, lifecycleOwner, event);
    }
}
