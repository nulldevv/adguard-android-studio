package com.adguard.android.timevariance.timeline_type.N85;

import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: FilterSecureDnsType_N85_d339bbaf8.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m19802d2 = {"Lcom/adguard/android/timevariance/timeline_type/N85/FilterSecureDnsType_N85_d339bbaf8;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "FilterOnTheFly", "RedirectToDnsProxy", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum FilterSecureDnsType_N85_d339bbaf8 implements Countable {
    FilterOnTheFly(0),
    RedirectToDnsProxy(1);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final int code;

    FilterSecureDnsType_N85_d339bbaf8(int i9) {
        this.code = i9;
    }

    public static EnumEntries<FilterSecureDnsType_N85_d339bbaf8> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }
}
