package androidx.navigation.ui;

/** R8$$SyntheticClass */
public final class c implements com.google.android.material.navigation.NavigationView$OnNavigationItemSelectedListener {
    public final androidx.navigation.NavController a;
    public final boolean b;
    public final com.google.android.material.navigation.NavigationView c;

    public c(androidx.navigation.NavController navController, boolean flag, com.google.android.material.navigation.NavigationView navigationView) {
        this.a = navController;
        this.b = flag;
        this.c = navigationView;
    }

    public final boolean onNavigationItemSelected(android.view.MenuItem menuItem) {
        androidx.navigation.NavController navController = this.a;
        boolean flag = this.b;
        com.google.android.material.navigation.NavigationView navigationView = this.c;
        return androidx.navigation.ui.NavigationUI.c(navController, flag, navigationView, menuItem);
    }
}
