package com.adguard.android.management.filtering;

/** ClientHelloSplitStrategy.kt */
public enum ClientHelloSplitStrategy implements t4.e {
    TcpFixed(0),
    Fixed(1),
    SniStart(2),
    SniEnd(3),
    SniMiddle(4),
    SniRandom(5);

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion Companion = new com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion(null);
    private final int code;

    ClientHelloSplitStrategy(int code) {
        this.code = code;
    }

    public static u6.a getEntries() {
        return com.adguard.android.management.filtering.ClientHelloSplitStrategy.$ENTRIES;
    }

    public int getCode() {
        return this.code;
    }
}
