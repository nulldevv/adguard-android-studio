package androidx.navigation.ui;

import androidx.customview.widget.Openable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

@kotlin.Metadata(
    d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B)\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8G\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001a"},
    d2 = {"Landroidx/navigation/ui/AppBarConfiguration;", "", "topLevelDestinations", "", "", "openableLayout", "Landroidx/customview/widget/Openable;", "fallbackOnNavigateUpListener", "Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;", "(Ljava/util/Set;Landroidx/customview/widget/Openable;Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;)V", "drawerLayout", "Landroidx/drawerlayout/widget/DrawerLayout;", "getDrawerLayout", "()Landroidx/drawerlayout/widget/DrawerLayout;", "getFallbackOnNavigateUpListener", "()Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;", "getOpenableLayout", "()Landroidx/customview/widget/Openable;", "getTopLevelDestinations", "()Ljava/util/Set;", "isTopLevelDestination", "", "destination", "Landroidx/navigation/NavDestination;", "Builder", "OnNavigateUpListener", "navigation-ui_release"},
    k = 1,
    mv = {1, 8, 0},
    xi = 48
)
public final class AppBarConfiguration {
    private final AppBarConfiguration$OnNavigateUpListener fallbackOnNavigateUpListener;
    private final Openable openableLayout;
    private final Set topLevelDestinations;

    private AppBarConfiguration(Set topLevelDestinations, Openable openableLayout, AppBarConfiguration$OnNavigateUpListener fallbackOnNavigateUpListener) {
        this.topLevelDestinations = topLevelDestinations;
        this.openableLayout = openableLayout;
        this.fallbackOnNavigateUpListener = fallbackOnNavigateUpListener;
    }

    public AppBarConfiguration(Set set, Openable openable, AppBarConfiguration$OnNavigateUpListener onNavigateUpListener, h value) {
        this(set, openable, onNavigateUpListener);
    }

    public final DrawerLayout getDrawerLayout() {
        Openable openableLayout = this.openableLayout;
        DrawerLayout drawerLayout;
        if (openableLayout instanceof DrawerLayout) {
            drawerLayout = (DrawerLayout)openableLayout;
        } else {
            drawerLayout = null;
        }

        return drawerLayout;
    }

    public final AppBarConfiguration$OnNavigateUpListener getFallbackOnNavigateUpListener() {
        return this.fallbackOnNavigateUpListener;
    }

    public final Openable getOpenableLayout() {
        return this.openableLayout;
    }

    public final Set getTopLevelDestinations() {
        return this.topLevelDestinations;
    }

    public final boolean isTopLevelDestination(NavDestination destination) {
        p.g(destination, "destination");
        Iterator hierarchy = NavDestination.Companion.getHierarchy(destination).iterator();

        boolean flag;
        while (true) {
            if (hierarchy.hasNext()) {
                NavDestination navDestination = (NavDestination)hierarchy.next();
                flag = this.topLevelDestinations.contains(navDestination.getId());
                boolean flag2 = true;
                if (!flag) {
                    continue;
                }

                flag = flag2;
                if (!(navDestination instanceof NavGraph)) {
                    break;
                }

                if (destination.getId() != NavGraph.Companion.findStartDestination((NavGraph)navDestination).getId()) {
                    continue;
                }

                flag = flag2;
                break;
            }

            flag = false;
            break;
        }

        return flag;
    }
}
