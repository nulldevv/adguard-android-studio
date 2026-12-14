package com.adguard.mobile.multikit.common.ui.view.construct.support;

/** Ellipsize.kt */
public enum Ellipsize implements t4.e {
    None(0),
    Start(1),
    Middle(2),
    End(3),
    Marquee(4);

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion Companion = new com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion(null);
    private final int code;

    Ellipsize(int code) {
        this.code = code;
    }

    public static u6.a getEntries() {
        return com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.$ENTRIES;
    }

    public int getCode() {
        return this.code;
    }
}
