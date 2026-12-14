package androidx.window;

/** Resource symbols retained for callers of this library. */
public final class R {
    private R() {}

    public static final class attr {
        private attr() {}

        public static int activityAction = com.adguard.android.R.attr.activityAction;
        public static int activityName = com.adguard.android.R.attr.activityName;
        public static int alwaysExpand = com.adguard.android.R.attr.alwaysExpand;
        public static int clearTop = com.adguard.android.R.attr.clearTop;
        public static int finishPrimaryWithSecondary = com.adguard.android.R.attr.finishPrimaryWithSecondary;
        public static int finishSecondaryWithPrimary = com.adguard.android.R.attr.finishSecondaryWithPrimary;
        public static int placeholderActivityName = com.adguard.android.R.attr.placeholderActivityName;
        public static int primaryActivityName = com.adguard.android.R.attr.primaryActivityName;
        public static int secondaryActivityAction = com.adguard.android.R.attr.secondaryActivityAction;
        public static int secondaryActivityName = com.adguard.android.R.attr.secondaryActivityName;
        public static int splitLayoutDirection = com.adguard.android.R.attr.splitLayoutDirection;
        public static int splitMinSmallestWidth = com.adguard.android.R.attr.splitMinSmallestWidth;
        public static int splitMinWidth = com.adguard.android.R.attr.splitMinWidth;
        public static int splitRatio = com.adguard.android.R.attr.splitRatio;
    }

    public static final class id {
        private id() {}

        public static int androidx_window_activity_scope = com.adguard.android.R.id.androidx_window_activity_scope;
        public static int locale = com.adguard.android.R.id.locale;
        public static int ltr = com.adguard.android.R.id.ltr;
        public static int rtl = com.adguard.android.R.id.rtl;
    }

    public static final class styleable {
        private styleable() {}

        public static int[] ActivityFilter = {
            com.adguard.android.R.attr.activityAction,
            com.adguard.android.R.attr.activityName,
        };
        public static int ActivityFilter_activityAction = 0;
        public static int ActivityFilter_activityName = 1;
        public static int[] ActivityRule = {
            com.adguard.android.R.attr.alwaysExpand,
        };
        public static int ActivityRule_alwaysExpand = 0;
        public static int[] SplitPairFilter = {
            com.adguard.android.R.attr.primaryActivityName,
            com.adguard.android.R.attr.secondaryActivityAction,
            com.adguard.android.R.attr.secondaryActivityName,
        };
        public static int SplitPairFilter_primaryActivityName = 0;
        public static int SplitPairFilter_secondaryActivityAction = 1;
        public static int SplitPairFilter_secondaryActivityName = 2;
        public static int[] SplitPairRule = {
            com.adguard.android.R.attr.clearTop,
            com.adguard.android.R.attr.finishPrimaryWithSecondary,
            com.adguard.android.R.attr.finishSecondaryWithPrimary,
            com.adguard.android.R.attr.splitLayoutDirection,
            com.adguard.android.R.attr.splitMinSmallestWidth,
            com.adguard.android.R.attr.splitMinWidth,
            com.adguard.android.R.attr.splitRatio,
        };
        public static int SplitPairRule_clearTop = 0;
        public static int SplitPairRule_finishPrimaryWithSecondary = 1;
        public static int SplitPairRule_finishSecondaryWithPrimary = 2;
        public static int SplitPairRule_splitLayoutDirection = 3;
        public static int SplitPairRule_splitMinSmallestWidth = 4;
        public static int SplitPairRule_splitMinWidth = 5;
        public static int SplitPairRule_splitRatio = 6;
        public static int[] SplitPlaceholderRule = {
            com.adguard.android.R.attr.placeholderActivityName,
            com.adguard.android.R.attr.splitLayoutDirection,
            com.adguard.android.R.attr.splitMinSmallestWidth,
            com.adguard.android.R.attr.splitMinWidth,
            com.adguard.android.R.attr.splitRatio,
        };
        public static int SplitPlaceholderRule_placeholderActivityName = 0;
        public static int SplitPlaceholderRule_splitLayoutDirection = 1;
        public static int SplitPlaceholderRule_splitMinSmallestWidth = 2;
        public static int SplitPlaceholderRule_splitMinWidth = 3;
        public static int SplitPlaceholderRule_splitRatio = 4;
    }
}
