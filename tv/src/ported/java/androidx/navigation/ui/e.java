package androidx.navigation.ui;

/** R8$$SyntheticClass */
public final class e implements com.google.android.material.navigation.NavigationBarView$OnItemSelectedListener {
    public final androidx.navigation.NavController a;

    public e(androidx.navigation.NavController navController) {
        this.a = navController;
    }

    public final boolean onNavigationItemSelected(android.view.MenuItem menuItem) {
        androidx.navigation.NavController navController = this.a;
        return androidx.navigation.ui.NavigationUI.e(navController, menuItem);
    }
}
