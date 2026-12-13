package com.adguard.android.timevariance.timeline_type.N86;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N86.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsFilterJsonDto_N86_4509e61d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0019B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N86/a;", "LX3/b;", "Lcom/adguard/android/timevariance/timeline_type/N86/b;", "meta", "", "relativePathToFilteringRules", "<init>", "(Lcom/adguard/android/timevariance/timeline_type/N86/b;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/timevariance/timeline_type/N86/b;", "a", "()Lcom/adguard/android/timevariance/timeline_type/N86/b;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "b", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DnsFilterJsonDto_N86_4509e61d implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final DnsFilterMetaJsonDto_N86_4509e61d meta;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String relativePathToFilteringRules;

    /* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N86.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsFilterJsonDto_N86_4509e61d.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N86/a$a;", "LX3/a;", "Lcom/adguard/android/timevariance/timeline_type/N86/a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DnsFilterJsonDto_N86_4509e61d> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DnsFilterJsonDto_N86_4509e61d mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new DnsFilterJsonDto_N86_4509e61d((DnsFilterMetaJsonDto_N86_4509e61d) view.mo13979q("meta", DnsFilterMetaJsonDto_N86_4509e61d.INSTANCE), view.mo13978p("relativePathToFilteringRules"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DnsFilterJsonDto_N86_4509e61d(DnsFilterMetaJsonDto_N86_4509e61d dnsFilterMetaJsonDto_N86_4509e61d, String str) {
        this.meta = dnsFilterMetaJsonDto_N86_4509e61d;
        this.relativePathToFilteringRules = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DnsFilterMetaJsonDto_N86_4509e61d getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRelativePathToFilteringRules() {
        return this.relativePathToFilteringRules;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsFilterJsonDto_N86_4509e61d)) {
            return false;
        }
        DnsFilterJsonDto_N86_4509e61d dnsFilterJsonDto_N86_4509e61d = (DnsFilterJsonDto_N86_4509e61d) other;
        return Intrinsics3.m34262b(this.meta, dnsFilterJsonDto_N86_4509e61d.meta) && Intrinsics3.m34262b(this.relativePathToFilteringRules, dnsFilterJsonDto_N86_4509e61d.relativePathToFilteringRules);
    }

    public int hashCode() {
        DnsFilterMetaJsonDto_N86_4509e61d dnsFilterMetaJsonDto_N86_4509e61d = this.meta;
        int iHashCode = (dnsFilterMetaJsonDto_N86_4509e61d == null ? 0 : dnsFilterMetaJsonDto_N86_4509e61d.hashCode()) * 31;
        String str = this.relativePathToFilteringRules;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        DnsFilterMetaJsonDto_N86_4509e61d dnsFilterMetaJsonDto_N86_4509e61d = this.meta;
        if (dnsFilterMetaJsonDto_N86_4509e61d != null) {
            view.mo13995c("meta", dnsFilterMetaJsonDto_N86_4509e61d);
        }
        view.mo13997e("relativePathToFilteringRules", this.relativePathToFilteringRules);
    }

    public String toString() {
        return "DnsFilterJsonDto_N86_4509e61d(meta=" + this.meta + ", relativePathToFilteringRules=" + this.relativePathToFilteringRules + ")";
    }
}
