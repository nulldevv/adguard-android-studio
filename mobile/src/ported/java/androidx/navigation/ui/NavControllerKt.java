package androidx.navigation.ui;

/** NavController.kt */
public final class NavControllerKt {
    private NavControllerKt() {}

    public static final boolean navigateUp(androidx.navigation.NavController navController, androidx.customview.widget.Openable openable) {
        kotlin.jvm.internal.p.g((Object) navController, "<this>");
        androidx.navigation.NavGraph navGraph = navController.getGraph();
        androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1 item = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1.INSTANCE;
        androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
        androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout(openable);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item2 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item);
        androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item2);
        androidx.navigation.ui.AppBarConfiguration appBarConfiguration = builder3.build();
        return androidx.navigation.ui.NavigationUI.navigateUp(navController, appBarConfiguration);
    }

    public static final boolean navigateUp(androidx.navigation.NavController navController, androidx.navigation.ui.AppBarConfiguration appBarConfiguration) {
        kotlin.jvm.internal.p.g((Object) navController, "<this>");
        kotlin.jvm.internal.p.g((Object) appBarConfiguration, "appBarConfiguration");
        return androidx.navigation.ui.NavigationUI.navigateUp(navController, appBarConfiguration);
    }
}
