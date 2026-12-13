package com.adguard.android.timevariance.timeline_type.N86;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p530x5.Countable;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: Card_N86_4509e61d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N86/Card_N86_4509e61d;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "BackgroundWork", "ShowHidden", "DeveloperTools", "PrivateBrowser", "StatisticTotalBlocked", "StatisticSavedDataUsage", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum Card_N86_4509e61d implements Countable {
    BackgroundWork(1),
    ShowHidden(2),
    DeveloperTools(3),
    PrivateBrowser(4),
    StatisticTotalBlocked(5),
    StatisticSavedDataUsage(6);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final int code;

    Card_N86_4509e61d(int i10) {
        this.code = i10;
    }

    public static EnumEntries<Card_N86_4509e61d> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }
}
