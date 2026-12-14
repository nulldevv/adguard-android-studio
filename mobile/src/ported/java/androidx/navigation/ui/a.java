package androidx.navigation.ui;

/** R8$$SyntheticClass */
public final class a implements com.google.android.material.navigation.NavigationBarView$OnItemSelectedListener {
    public final androidx.navigation.NavController a;
    public final boolean b;

    public a(androidx.navigation.NavController navController, boolean flag) {
        this.a = navController;
        this.b = flag;
    }

    public final boolean onNavigationItemSelected(android.view.MenuItem menuItem) {
        androidx.navigation.NavController navController = this.a;
        boolean flag = this.b;
        return androidx.navigation.ui.NavigationUI.b(navController, flag, menuItem);
    }
}
