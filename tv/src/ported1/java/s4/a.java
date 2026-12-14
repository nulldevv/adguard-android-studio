package s4;

/** R8$$SyntheticClass */
public final class a implements androidx.navigation.NavController$OnDestinationChangedListener {
    public final com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView a;

    public a(com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView tvNavigationDrawerView) {
        this.a = tvNavigationDrawerView;
    }

    public final void onDestinationChanged(androidx.navigation.NavController navController, androidx.navigation.NavDestination navDestination, android.os.Bundle bundle) {
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView tvNavigationDrawerView = this.a;
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView.c(tvNavigationDrawerView, navController, navDestination, bundle);
    }
}
