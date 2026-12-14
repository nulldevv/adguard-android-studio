package Z4;

/** R8$$SyntheticClass */
public final class c implements androidx.navigation.NavController$OnDestinationChangedListener {
    public final Z4.d a;

    public c(Z4.d item) {
        this.a = item;
    }

    public final void onDestinationChanged(androidx.navigation.NavController navController, androidx.navigation.NavDestination navDestination, android.os.Bundle bundle) {
        Z4.d item = this.a;
        Z4.d.T(item, navController, navDestination, bundle);
    }
}
