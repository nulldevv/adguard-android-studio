package lowered.androidx.navigation.ui;

/** androidx.navigation.ui.NavigationUI$setupWithNavController$12 */
public final class NavigationUI$setupWithNavController$12 {
    /** Landroidx/navigation/NavController; */
    public Object $navController;
    /** Ljava/lang/ref/WeakReference; */
    public Object $weakReference;

    /** <init>(Ljava/lang/ref/WeakReference;Landroidx/navigation/NavController;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$12) self).$weakReference = arg1;
        ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$12) self).$navController = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void onDestinationChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "controller";
                    api.kotlin.jvm.internal.p.f(arg1, arg3);
                    arg1 = "destination";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                    arg1 = ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$12) self).$weakReference;
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.navigation.NavigationBarView.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.navigation.ui.NavigationUI$setupWithNavController$12) self).$navController;
                    ((api.androidx.navigation.NavController) arg1).removeOnDestinationChangedListener(self);
                    return;
                case 2:
                    iA3 = (arg2 instanceof api.androidx.navigation.FloatingWindow ? 1 : 0);
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarView) arg1).getMenu();
                    arg3 = "view.menu";
                    api.kotlin.jvm.internal.p.e(arg1, arg3);
                    iA3 = ((api.android.view.Menu) arg1).size();
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (i0 >= iA3) { block = 9; continue; }
                case 6:
                    o1 = ((api.android.view.Menu) arg1).getItem(i0);
                    o2 = "getItem(index)";
                    api.kotlin.jvm.internal.p.b(o1, o2);
                    i2 = ((api.android.view.MenuItem) o1).getItemId();
                    i2 = api.androidx.navigation.ui.NavigationUI.matchDestination$navigation_ui_release(arg2, i2);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i2 = 1;
                    ((api.android.view.MenuItem) o1).setChecked(i2);
                case 8:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 9:
                    return;
            }
        }
    }
}
