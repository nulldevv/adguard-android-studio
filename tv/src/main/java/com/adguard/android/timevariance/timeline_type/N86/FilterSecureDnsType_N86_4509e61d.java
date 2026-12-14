package com.adguard.android.timevariance.timeline_type.N86;

public enum FilterSecureDnsType_N86_4509e61d implements t4.e {
    FilterOnTheFly(0),
    RedirectToDnsProxy(1);

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final int code;

    FilterSecureDnsType_N86_4509e61d(int code) {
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
