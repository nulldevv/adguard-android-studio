package com.adguard.android.timevariance.timeline_type.N93;

public enum ClientHelloSplitStrategy_N93_9cf44d868c implements t4.e {
    TcpFixed(0),
    Fixed(1),
    SniStart(2),
    SniEnd(3),
    SniMiddle(4),
    SniRandom(5);

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final int code;

    ClientHelloSplitStrategy_N93_9cf44d868c(int code) {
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
