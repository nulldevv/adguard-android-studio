package com.adguard.android.timevariance.timeline_type.N86;

public enum NetworkType_N86_4509e61d implements x5.e {
    None(0),
    WiFi(1),
    Cellular(2),
    Any(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    NetworkType_N86_4509e61d(int code) {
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
