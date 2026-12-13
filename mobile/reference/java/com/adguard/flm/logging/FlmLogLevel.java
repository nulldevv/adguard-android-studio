package com.adguard.flm.logging;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: FlmLogLevel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/flm/logging/FlmLogLevel;", "", "(Ljava/lang/String;I)V", "Info", "Warn", "Error", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public enum FlmLogLevel {
    Info,
    Warn,
    Error;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    public static EnumEntries<FlmLogLevel> getEntries() {
        return $ENTRIES;
    }
}
