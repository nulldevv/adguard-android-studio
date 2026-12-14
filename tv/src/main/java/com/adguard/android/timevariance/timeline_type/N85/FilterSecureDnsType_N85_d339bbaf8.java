package com.adguard.android.timevariance.timeline_type.N85;

public enum FilterSecureDnsType_N85_d339bbaf8 implements t4.e {
    FilterOnTheFly(0),
    RedirectToDnsProxy(1);

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final int code;

    FilterSecureDnsType_N85_d339bbaf8(int code) {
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
