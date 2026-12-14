package androidx.navigation.ui;

/** NavigationView.kt */
public final class NavigationViewKt {
    private NavigationViewKt() {}

    public static final void setupWithNavController(com.google.android.material.navigation.NavigationView navigationView, androidx.navigation.NavController navController) {
        kotlin.jvm.internal.p.g((Object) navigationView, "<this>");
        kotlin.jvm.internal.p.g((Object) navController, "navController");
        androidx.navigation.ui.NavigationUI.setupWithNavController(navigationView, navController);
    }
}
