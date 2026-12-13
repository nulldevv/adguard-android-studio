package com.adguard.mobile.multikit.common.management.filtering_log;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p530x5.Countable;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: FilteringLogEventStatus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/management/filtering_log/FilteringLogEventStatus;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "Regular", "Blocked", "Allowed", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum FilteringLogEventStatus implements Countable {
    Regular(0),
    Blocked(1),
    Allowed(2);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    FilteringLogEventStatus(int i10) {
        this.code = i10;
    }

    public static EnumEntries<FilteringLogEventStatus> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }
}
