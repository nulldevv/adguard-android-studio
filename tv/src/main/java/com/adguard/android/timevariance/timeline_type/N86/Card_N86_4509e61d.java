package com.adguard.android.timevariance.timeline_type.N86;

public enum Card_N86_4509e61d implements t4.e {
    BackgroundWork(1),
    ShowHidden(2),
    DeveloperTools(3),
    PrivateBrowser(4),
    StatisticTotalBlocked(5),
    StatisticSavedDataUsage(6);

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final int code;

    Card_N86_4509e61d(int code) {
        this.code = code;
    }

    public static u6.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return code;
    }
}
