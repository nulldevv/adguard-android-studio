package com.adguard.android.timevariance.timeline_type.N85;

public enum NetworkType_N85_7efee084 implements t4.e {
    None(0),
    WiFi(1),
    Cellular(2),
    Any(3);

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final int code;

    NetworkType_N85_7efee084(int code) {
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
