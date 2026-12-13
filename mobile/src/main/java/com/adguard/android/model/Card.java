package com.adguard.android.model;

public enum Card implements x5.e {
    BackgroundWork(1),
    ShowHidden(2),
    DeveloperTools(3),
    PrivateBrowser(4),
    StatisticAdsBlocked(5),
    StatisticSavedDataUsage(6),
    HttpsFiltering(7),
    StatisticTrackersBlocked(8),
    UnlockAdvancedFeatures(9),
    MorePrivacyTools(10),
    WatchVideosAdFree(11);

    private final int code;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends x5.e$a {
        public static final class a extends kotlin.jvm.internal.n implements t7.a {
            public static final a e = new a();

            public a() {
                super(0, Card.class, "values", "values()[Lcom/adguard/android/model/Card;", 0);
            }

            public final Card[] b() { return Card.values(); }

            @Override
            public Object invoke() { return b(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    Card(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return this.code;
    }
}
