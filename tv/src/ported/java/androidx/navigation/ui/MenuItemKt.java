package androidx.navigation.ui;

/** MenuItem.kt */
public final class MenuItemKt {
    private MenuItemKt() {}

    public static final boolean onNavDestinationSelected(android.view.MenuItem menuItem, androidx.navigation.NavController navController) {
        kotlin.jvm.internal.p.f((Object) menuItem, "<this>");
        kotlin.jvm.internal.p.f((Object) navController, "navController");
        return androidx.navigation.ui.NavigationUI.onNavDestinationSelected(menuItem, navController);
    }
}
