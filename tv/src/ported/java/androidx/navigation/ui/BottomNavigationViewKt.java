package androidx.navigation.ui;

/** BottomNavigationView.kt */
public final class BottomNavigationViewKt {
    private BottomNavigationViewKt() {}

    public static final void setupWithNavController(com.google.android.material.navigation.NavigationBarView navigationBarView, androidx.navigation.NavController navController) {
        kotlin.jvm.internal.p.f((Object) navigationBarView, "<this>");
        kotlin.jvm.internal.p.f((Object) navController, "navController");
        androidx.navigation.ui.NavigationUI.setupWithNavController(navigationBarView, navController);
    }
}
