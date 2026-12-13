package androidx.navigation.p273ui;

import androidx.navigation.NavController;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.navigation.ui.MenuItemKt, reason: use source file name */
/* JADX INFO: compiled from: MenuItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m34209d2 = {"onNavDestinationSelected", "", "Landroid/view/MenuItem;", "navController", "Landroidx/navigation/NavController;", "navigation-ui_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class MenuItem {
    public static final boolean onNavDestinationSelected(android.view.MenuItem menuItem, NavController navController) {
        Intrinsics3.m34267g(menuItem, "<this>");
        Intrinsics3.m34267g(navController, "navController");
        return NavigationUI.onNavDestinationSelected(menuItem, navController);
    }
}
