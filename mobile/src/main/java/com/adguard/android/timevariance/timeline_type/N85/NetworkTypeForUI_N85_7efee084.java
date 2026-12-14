package com.adguard.android.timevariance.timeline_type.N85;

public enum NetworkTypeForUI_N85_7efee084 implements x5.e {
    Any(1),
    Cellular(2),
    WiFi(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    NetworkTypeForUI_N85_7efee084(int code) {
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
