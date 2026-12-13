package androidx.navigation.p246ui;

import androidx.navigation.NavController;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.navigation.ui.MenuItemKt, reason: use source file name */
/* JADX INFO: compiled from: MenuItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m19802d2 = {"onNavDestinationSelected", "", "Landroid/view/MenuItem;", "navController", "Landroidx/navigation/NavController;", "navigation-ui_release"}, m19803k = 2, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class MenuItem {
    public static final boolean onNavDestinationSelected(android.view.MenuItem menuItem, NavController navController) {
        Intrinsics.m19859f(menuItem, "<this>");
        Intrinsics.m19859f(navController, "navController");
        return NavigationUI.onNavDestinationSelected(menuItem, navController);
    }
}
