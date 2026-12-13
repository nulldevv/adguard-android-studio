package com.adguard.android.timevariance.timeline_type.N86;

import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: FilterGroup_N86_4509e61d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "", "toJsonString", "()Ljava/lang/String;", "I", "getCode", "()I", "Companion", "a", "Ads", "Privacy", "Social", "Annoyances", "Security", "Language", "Other", "Custom", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum FilterGroup_N86_4509e61d implements Countable {
    Ads(1),
    Privacy(2),
    Social(3),
    Annoyances(4),
    Security(5),
    Language(7),
    Other(6),
    Custom(-1);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    FilterGroup_N86_4509e61d(int i9) {
        this.code = i9;
    }

    public static EnumEntries<FilterGroup_N86_4509e61d> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }

    public final String toJsonString() {
        return name();
    }
}
