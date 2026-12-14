package com.adguard.flm.support;

public enum RustResponseType {
    RustBuffer,
    FLMHandlePointer;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return $ENTRIES;
    }
}
