package androidx.navigation.ui;

/** R8$$SyntheticClass */
public final class f implements com.google.android.material.navigation.NavigationView$OnNavigationItemSelectedListener {
    public final androidx.navigation.NavController a;
    public final com.google.android.material.navigation.NavigationView b;

    public f(androidx.navigation.NavController navController, com.google.android.material.navigation.NavigationView navigationView) {
        this.a = navController;
        this.b = navigationView;
    }

    public final boolean onNavigationItemSelected(android.view.MenuItem menuItem) {
        androidx.navigation.NavController navController = this.a;
        com.google.android.material.navigation.NavigationView navigationView = this.b;
        return androidx.navigation.ui.NavigationUI.a(navController, navigationView, menuItem);
    }
}
