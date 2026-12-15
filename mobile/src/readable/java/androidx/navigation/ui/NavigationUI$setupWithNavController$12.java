package androidx.navigation.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.navigation.FloatingWindow;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavController$OnDestinationChangedListener;
import com.google.android.material.navigation.NavigationBarView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.p;

/** NavigationUI.kt */
@kotlin.Metadata(
    d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"androidx/navigation/ui/NavigationUI$setupWithNavController$12", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Le7/E;", "onDestinationChanged", "(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V", "navigation-ui_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class NavigationUI$setupWithNavController$12 implements NavController$OnDestinationChangedListener {
    final NavController $navController;
    final WeakReference $weakReference;

    public NavigationUI$setupWithNavController$12(WeakReference weakReference, NavController navController) {
        this.$weakReference = weakReference;
        this.$navController = navController;
    }

    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle arguments) {
        p.g(controller, "controller");
        p.g(destination, "destination");
        NavigationBarView navigationBarView = (NavigationBarView)this.$weakReference.get();
        if (navigationBarView == null) {
            this.$navController.removeOnDestinationChangedListener(this);
        } else if (!(destination instanceof FloatingWindow)) {
            Menu menu = navigationBarView.getMenu();
            p.f(menu, "view.menu");
            int number = menu.size();

            for (int index = 0; index < number; index++) {
                MenuItem item = menu.getItem(index);
                p.c(item, "getItem(index)");
                if (NavigationUI.matchDestination$navigation_ui_release(destination, item.getItemId())) {
                    item.setChecked(true);
                }
            }
        }
    }
}
