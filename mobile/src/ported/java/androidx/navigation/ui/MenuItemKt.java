package androidx.navigation.ui;

/** MenuItem.kt */
public final class MenuItemKt {
    private MenuItemKt() {}

    public static final boolean onNavDestinationSelected(android.view.MenuItem menuItem, androidx.navigation.NavController navController) {
        kotlin.jvm.internal.p.g((Object) menuItem, "<this>");
        kotlin.jvm.internal.p.g((Object) navController, "navController");
        return androidx.navigation.ui.NavigationUI.onNavDestinationSelected(menuItem, navController);
    }
}
