package androidx.navigation.ui;

/** R8$$SyntheticClass */
public final class b implements android.view.View.OnClickListener {
    public final androidx.navigation.NavController e;
    public final androidx.navigation.ui.AppBarConfiguration i;

    public b(androidx.navigation.NavController navController, androidx.navigation.ui.AppBarConfiguration appBarConfiguration) {
        this.e = navController;
        this.i = appBarConfiguration;
    }

    public final void onClick(android.view.View view) {
        androidx.navigation.NavController navController = this.e;
        androidx.navigation.ui.AppBarConfiguration appBarConfiguration = this.i;
        androidx.navigation.ui.NavigationUI.d(navController, appBarConfiguration, view);
    }
}
