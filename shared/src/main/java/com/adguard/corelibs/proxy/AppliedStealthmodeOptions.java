package com.adguard.corelibs.proxy;

import java.util.EnumSet;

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

    AppliedStealthmodeOptions(int i) {
        this.rawValue = i;
    }

    public static EnumSet<AppliedStealthmodeOptions> toEnumSet(int i) {
        EnumSet<AppliedStealthmodeOptions> enumSetNoneOf = EnumSet.noneOf(AppliedStealthmodeOptions.class);
        for (AppliedStealthmodeOptions appliedStealthmodeOptions : values()) {
            int i2 = appliedStealthmodeOptions.rawValue;
            if (i2 != 0 && (i2 & i) != 0) {
                enumSetNoneOf.add(appliedStealthmodeOptions);
            }
        }
        return enumSetNoneOf;
    }
}
