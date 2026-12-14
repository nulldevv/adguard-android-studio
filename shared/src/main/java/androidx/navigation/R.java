package androidx.navigation;

/** Resource symbols retained for callers of this library. */
public final class R {
    private R() {}

    public static final class attr {
        private attr() {}

        public static int action = com.adguard.android.R.attr.action;
        public static int data = com.adguard.android.R.attr.data;
        public static int dataPattern = com.adguard.android.R.attr.dataPattern;
        public static int graph = com.adguard.android.R.attr.graph;
        public static int navGraph = com.adguard.android.R.attr.navGraph;
        public static int targetPackage = com.adguard.android.R.attr.targetPackage;
    }

    public static final class id {
        private id() {}

        public static int nav_controller_view_tag = com.adguard.android.R.id.nav_controller_view_tag;
    }

    public static final class styleable {
        private styleable() {}

        public static int[] ActivityNavigator = {
            android.R.attr.name,
            com.adguard.android.R.attr.action,
            com.adguard.android.R.attr.data,
            com.adguard.android.R.attr.dataPattern,
            com.adguard.android.R.attr.targetPackage,
        };
        public static int ActivityNavigator_action = 1;
        public static int ActivityNavigator_android_name = 0;
        public static int ActivityNavigator_data = 2;
        public static int ActivityNavigator_dataPattern = 3;
        public static int ActivityNavigator_targetPackage = 4;
        public static int[] NavHost = {
            com.adguard.android.R.attr.navGraph,
        };
        public static int NavHost_navGraph = 0;
        public static int[] NavInclude = {
            com.adguard.android.R.attr.graph,
        };
        public static int NavInclude_graph = 0;
    }
}
