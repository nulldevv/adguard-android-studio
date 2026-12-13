package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public enum AppliedStealthmodeOptions {
    NONE(0),
    HIDING_REFERRER(1),
    BLOCKING_FIRST_PARTY_COOKIES(2),
    BLOCKING_THIRD_PARTY_COOKIES(4),
    HIDING_IP(8),
    HIDING_USER_AGENT(16),
    SENDING_DO_NOT_TRACK_SIGNALS(32),
    REMOVING_XCLIENT_DATA_HEADER(64),
    DISABLING_THIRD_PARTY_CACHE(128),
    BLOCKING_THIRD_PARTY_AUTHORIZATION(256),
    PREVENTING_WEBRTC_IP_LEAK(512),
    BLOCKING_BROWSER_PUSH_API(1024),
    BLOCKING_BROWSER_LOCATION_API(2048),
    BLOCKING_BROWSER_FLASH(4096),
    BLOCKING_BROWSER_JAVA(8192),
    ANTI_DPI(16384);

    private final int rawValue;

    AppliedStealthmodeOptions(int i10) {
        this.rawValue = i10;
    }

    public static EnumSet<AppliedStealthmodeOptions> toEnumSet(int i10) {
        EnumSet<AppliedStealthmodeOptions> enumSetNoneOf = EnumSet.noneOf(AppliedStealthmodeOptions.class);
        for (AppliedStealthmodeOptions appliedStealthmodeOptions : values()) {
            int i11 = appliedStealthmodeOptions.rawValue;
            if (i11 != 0 && (i11 & i10) != 0) {
                enumSetNoneOf.add(appliedStealthmodeOptions);
            }
        }
        return enumSetNoneOf;
    }
}
