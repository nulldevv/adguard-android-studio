package p210V;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: V.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterImpExEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012\"\u0004\b\u001b\u0010\"¨\u0006#"}, m34209d2 = {"LV/a;", "LX3/b;", "LX3/a;", "LV/b;", "meta", "", "relativePathToFilteringRules", "<init>", "(LV/b;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", "b", "(Lc4/a;)LV/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "LV/b;", "c", "()LV/b;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilterImpExEntry implements JsonSerializable2, JsonDeserializable<FilterImpExEntry> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final FilterMetaImpExEntry meta;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String relativePathToFilteringRules;

    public FilterImpExEntry(FilterMetaImpExEntry filterMetaImpExEntry, String str) {
        this.meta = filterMetaImpExEntry;
        this.relativePathToFilteringRules = str;
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FilterImpExEntry mo0a(DeserializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        return new FilterImpExEntry((FilterMetaImpExEntry) view.mo13979q("meta", FilterMetaImpExEntry.INSTANCE), view.mo13978p("relativePathToFilteringRules"));
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FilterMetaImpExEntry getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRelativePathToFilteringRules() {
        return this.relativePathToFilteringRules;
    }

    /* JADX INFO: renamed from: e */
    public final void m12026e(String str) {
        this.relativePathToFilteringRules = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterImpExEntry)) {
            return false;
        }
        FilterImpExEntry filterImpExEntry = (FilterImpExEntry) other;
        return Intrinsics3.m34262b(this.meta, filterImpExEntry.meta) && Intrinsics3.m34262b(this.relativePathToFilteringRules, filterImpExEntry.relativePathToFilteringRules);
    }

    public int hashCode() {
        FilterMetaImpExEntry filterMetaImpExEntry = this.meta;
        int iHashCode = (filterMetaImpExEntry == null ? 0 : filterMetaImpExEntry.hashCode()) * 31;
        String str = this.relativePathToFilteringRules;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        FilterMetaImpExEntry filterMetaImpExEntry = this.meta;
        if (filterMetaImpExEntry != null) {
            view.mo13995c("meta", filterMetaImpExEntry);
        }
        view.mo13997e("relativePathToFilteringRules", this.relativePathToFilteringRules);
    }

    public String toString() {
        return "FilterImpExEntry(meta=" + this.meta + ", relativePathToFilteringRules=" + this.relativePathToFilteringRules + ")";
    }
}
