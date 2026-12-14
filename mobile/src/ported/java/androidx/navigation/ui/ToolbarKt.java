package androidx.navigation.ui;

/** Toolbar.kt */
public final class ToolbarKt {
    private ToolbarKt() {}

    public static final void setupWithNavController(androidx.appcompat.widget.Toolbar toolbar, androidx.navigation.NavController navController, androidx.drawerlayout.widget.DrawerLayout drawerLayout) {
        kotlin.jvm.internal.p.g((Object) toolbar, "<this>");
        kotlin.jvm.internal.p.g((Object) navController, "navController");
        androidx.navigation.NavGraph navGraph = navController.getGraph();
        androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1 item = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1.INSTANCE;
        androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
        androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout((androidx.customview.widget.Openable) drawerLayout);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item2 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item);
        androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item2);
        androidx.navigation.ui.AppBarConfiguration appBarConfiguration = builder3.build();
        androidx.navigation.ui.NavigationUI.setupWithNavController(toolbar, navController, appBarConfiguration);
    }

    public static final void setupWithNavController(androidx.appcompat.widget.Toolbar toolbar, androidx.navigation.NavController navController, androidx.navigation.ui.AppBarConfiguration configuration) {
        kotlin.jvm.internal.p.g((Object) toolbar, "<this>");
        kotlin.jvm.internal.p.g((Object) navController, "navController");
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        androidx.navigation.ui.NavigationUI.setupWithNavController(toolbar, navController, configuration);
    }

    public static void setupWithNavController$default(androidx.appcompat.widget.Toolbar toolbar, androidx.navigation.NavController navController, androidx.navigation.ui.AppBarConfiguration appBarConfiguration, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            androidx.navigation.ui.ToolbarKt.setupWithNavController(toolbar, navController, appBarConfiguration);
            return;
        }
        androidx.navigation.NavGraph navGraph = navController.getGraph();
        androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1 item = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1.INSTANCE;
        androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
        androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout((androidx.customview.widget.Openable) null);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item2 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item);
        androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item2);
        androidx.navigation.ui.AppBarConfiguration appBarConfiguration2 = builder3.build();
        androidx.navigation.ui.ToolbarKt.setupWithNavController(toolbar, navController, appBarConfiguration2);
    }
}
