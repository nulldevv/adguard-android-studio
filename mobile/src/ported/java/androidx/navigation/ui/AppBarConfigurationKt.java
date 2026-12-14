package androidx.navigation.ui;

/** AppBarConfiguration.kt */
public final class AppBarConfigurationKt {
    private AppBarConfigurationKt() {}

    public static final androidx.navigation.ui.AppBarConfiguration AppBarConfiguration(android.view.Menu topLevelMenu, androidx.customview.widget.Openable openable, t7.a fallbackOnNavigateUpListener) {
        kotlin.jvm.internal.p.g((Object) topLevelMenu, "topLevelMenu");
        kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelMenu);
        androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout(openable);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
        androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item);
        return builder3.build();
    }

    public static final androidx.navigation.ui.AppBarConfiguration AppBarConfiguration(androidx.navigation.NavGraph navGraph, androidx.customview.widget.Openable openable, t7.a fallbackOnNavigateUpListener) {
        kotlin.jvm.internal.p.g((Object) navGraph, "navGraph");
        kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
        androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout(openable);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
        androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item);
        return builder3.build();
    }

    public static final androidx.navigation.ui.AppBarConfiguration AppBarConfiguration(java.util.Set topLevelDestinationIds, androidx.customview.widget.Openable openable, t7.a fallbackOnNavigateUpListener) {
        kotlin.jvm.internal.p.g((Object) topLevelDestinationIds, "topLevelDestinationIds");
        kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelDestinationIds);
        androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout(openable);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
        androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item);
        return builder3.build();
    }

    public static androidx.navigation.ui.AppBarConfiguration AppBarConfiguration$default(android.view.Menu topLevelMenu, androidx.customview.widget.Openable openable, t7.a fallbackOnNavigateUpListener, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                kotlin.jvm.internal.p.g((Object) topLevelMenu, "topLevelMenu");
                kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
                androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelMenu);
                androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout(openable);
                androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
                androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item);
                return builder3.build();
            }
            androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$2 item2 = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$2.INSTANCE;
            kotlin.jvm.internal.p.g((Object) topLevelMenu, "topLevelMenu");
            kotlin.jvm.internal.p.g((Object) item2, "fallbackOnNavigateUpListener");
            androidx.navigation.ui.AppBarConfiguration$Builder builder4 = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelMenu);
            androidx.navigation.ui.AppBarConfiguration$Builder builder5 = builder4.setOpenableLayout(openable);
            androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item3 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item2);
            androidx.navigation.ui.AppBarConfiguration$Builder builder6 = builder5.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item3);
            return builder6.build();
        }
        int value4 = (value & 4);
        if (value4 == 0) {
            kotlin.jvm.internal.p.g((Object) topLevelMenu, "topLevelMenu");
            kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
            androidx.navigation.ui.AppBarConfiguration$Builder builder7 = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelMenu);
            androidx.navigation.ui.AppBarConfiguration$Builder builder8 = builder7.setOpenableLayout((androidx.customview.widget.Openable) null);
            androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item4 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
            androidx.navigation.ui.AppBarConfiguration$Builder builder9 = builder8.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item4);
            return builder9.build();
        }
        androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$2 item5 = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$2.INSTANCE;
        kotlin.jvm.internal.p.g((Object) topLevelMenu, "topLevelMenu");
        kotlin.jvm.internal.p.g((Object) item5, "fallbackOnNavigateUpListener");
        androidx.navigation.ui.AppBarConfiguration$Builder builder10 = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelMenu);
        androidx.navigation.ui.AppBarConfiguration$Builder builder11 = builder10.setOpenableLayout((androidx.customview.widget.Openable) null);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item6 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item5);
        androidx.navigation.ui.AppBarConfiguration$Builder builder12 = builder11.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item6);
        return builder12.build();
    }

    public static androidx.navigation.ui.AppBarConfiguration AppBarConfiguration$default(androidx.navigation.NavGraph navGraph, androidx.customview.widget.Openable openable, t7.a fallbackOnNavigateUpListener, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                kotlin.jvm.internal.p.g((Object) navGraph, "navGraph");
                kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
                androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
                androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout(openable);
                androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
                androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item);
                return builder3.build();
            }
            androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1 item2 = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1.INSTANCE;
            kotlin.jvm.internal.p.g((Object) navGraph, "navGraph");
            kotlin.jvm.internal.p.g((Object) item2, "fallbackOnNavigateUpListener");
            androidx.navigation.ui.AppBarConfiguration$Builder builder4 = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
            androidx.navigation.ui.AppBarConfiguration$Builder builder5 = builder4.setOpenableLayout(openable);
            androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item3 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item2);
            androidx.navigation.ui.AppBarConfiguration$Builder builder6 = builder5.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item3);
            return builder6.build();
        }
        int value4 = (value & 4);
        if (value4 == 0) {
            kotlin.jvm.internal.p.g((Object) navGraph, "navGraph");
            kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
            androidx.navigation.ui.AppBarConfiguration$Builder builder7 = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
            androidx.navigation.ui.AppBarConfiguration$Builder builder8 = builder7.setOpenableLayout((androidx.customview.widget.Openable) null);
            androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item4 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
            androidx.navigation.ui.AppBarConfiguration$Builder builder9 = builder8.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item4);
            return builder9.build();
        }
        androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1 item5 = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1.INSTANCE;
        kotlin.jvm.internal.p.g((Object) navGraph, "navGraph");
        kotlin.jvm.internal.p.g((Object) item5, "fallbackOnNavigateUpListener");
        androidx.navigation.ui.AppBarConfiguration$Builder builder10 = new androidx.navigation.ui.AppBarConfiguration$Builder(navGraph);
        androidx.navigation.ui.AppBarConfiguration$Builder builder11 = builder10.setOpenableLayout((androidx.customview.widget.Openable) null);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item6 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item5);
        androidx.navigation.ui.AppBarConfiguration$Builder builder12 = builder11.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item6);
        return builder12.build();
    }

    public static androidx.navigation.ui.AppBarConfiguration AppBarConfiguration$default(java.util.Set topLevelDestinationIds, androidx.customview.widget.Openable openable, t7.a fallbackOnNavigateUpListener, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                kotlin.jvm.internal.p.g((Object) topLevelDestinationIds, "topLevelDestinationIds");
                kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
                androidx.navigation.ui.AppBarConfiguration$Builder builder = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelDestinationIds);
                androidx.navigation.ui.AppBarConfiguration$Builder builder2 = builder.setOpenableLayout(openable);
                androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
                androidx.navigation.ui.AppBarConfiguration$Builder builder3 = builder2.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item);
                return builder3.build();
            }
            androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$3 item2 = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$3.INSTANCE;
            kotlin.jvm.internal.p.g((Object) topLevelDestinationIds, "topLevelDestinationIds");
            kotlin.jvm.internal.p.g((Object) item2, "fallbackOnNavigateUpListener");
            androidx.navigation.ui.AppBarConfiguration$Builder builder4 = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelDestinationIds);
            androidx.navigation.ui.AppBarConfiguration$Builder builder5 = builder4.setOpenableLayout(openable);
            androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item3 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item2);
            androidx.navigation.ui.AppBarConfiguration$Builder builder6 = builder5.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item3);
            return builder6.build();
        }
        int value4 = (value & 4);
        if (value4 == 0) {
            kotlin.jvm.internal.p.g((Object) topLevelDestinationIds, "topLevelDestinationIds");
            kotlin.jvm.internal.p.g((Object) fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
            androidx.navigation.ui.AppBarConfiguration$Builder builder7 = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelDestinationIds);
            androidx.navigation.ui.AppBarConfiguration$Builder builder8 = builder7.setOpenableLayout((androidx.customview.widget.Openable) null);
            androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item4 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener);
            androidx.navigation.ui.AppBarConfiguration$Builder builder9 = builder8.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item4);
            return builder9.build();
        }
        androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$3 item5 = androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$3.INSTANCE;
        kotlin.jvm.internal.p.g((Object) topLevelDestinationIds, "topLevelDestinationIds");
        kotlin.jvm.internal.p.g((Object) item5, "fallbackOnNavigateUpListener");
        androidx.navigation.ui.AppBarConfiguration$Builder builder10 = new androidx.navigation.ui.AppBarConfiguration$Builder(topLevelDestinationIds);
        androidx.navigation.ui.AppBarConfiguration$Builder builder11 = builder10.setOpenableLayout((androidx.customview.widget.Openable) null);
        androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 item6 = new androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0((t7.a) item5);
        androidx.navigation.ui.AppBarConfiguration$Builder builder12 = builder11.setFallbackOnNavigateUpListener((androidx.navigation.ui.AppBarConfiguration$OnNavigateUpListener) item6);
        return builder12.build();
    }
}
