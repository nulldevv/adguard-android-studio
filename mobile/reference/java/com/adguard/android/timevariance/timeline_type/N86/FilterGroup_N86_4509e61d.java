package com.adguard.android.timevariance.timeline_type.N86;

import java.util.Iterator;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: FilterGroup_N86_4509e61d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "", "toJsonString", "()Ljava/lang/String;", "I", "getCode", "()I", "Companion", "a", "Ads", "Privacy", "Social", "Annoyances", "Security", "Language", "Other", "Custom", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N86.FilterGroup_N86_4509e61d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterGroup_N86_4509e61d.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;", "", "<init>", "()V", "", "json", "Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;", "a", "(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FilterGroup_N86_4509e61d m17135a(String json) {
            FilterGroup_N86_4509e61d next;
            Iterator<FilterGroup_N86_4509e61d> it = FilterGroup_N86_4509e61d.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(next.name(), json));
            FilterGroup_N86_4509e61d filterGroup_N86_4509e61d = next;
            return filterGroup_N86_4509e61d == null ? FilterGroup_N86_4509e61d.Other : filterGroup_N86_4509e61d;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    FilterGroup_N86_4509e61d(int i10) {
        this.code = i10;
    }

    public static EnumEntries<FilterGroup_N86_4509e61d> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }

    public final String toJsonString() {
        return name();
    }
}
