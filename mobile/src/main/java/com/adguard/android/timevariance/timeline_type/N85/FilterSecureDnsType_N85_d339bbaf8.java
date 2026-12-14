package com.adguard.android.timevariance.timeline_type.N85;

public enum FilterSecureDnsType_N85_d339bbaf8 implements x5.e {
    FilterOnTheFly(0),
    RedirectToDnsProxy(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    FilterSecureDnsType_N85_d339bbaf8(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return code;
    }
}
