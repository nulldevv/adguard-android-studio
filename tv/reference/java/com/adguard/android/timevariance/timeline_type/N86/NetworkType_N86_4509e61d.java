package com.adguard.android.timevariance.timeline_type.N86;

import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: NetworkType_N86_4509e61d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/android/timevariance/timeline_type/N86/NetworkType_N86_4509e61d;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "None", "WiFi", "Cellular", "Any", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum NetworkType_N86_4509e61d implements Countable {
    None(0),
    WiFi(1),
    Cellular(2),
    Any(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final int code;

    NetworkType_N86_4509e61d(int i9) {
        this.code = i9;
    }

    public static EnumEntries<NetworkType_N86_4509e61d> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }
}
