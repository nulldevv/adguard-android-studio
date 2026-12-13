package p153R;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterImpExEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012\"\u0004\b\u001b\u0010\"¨\u0006#"}, m19802d2 = {"LR/a;", "La3/b;", "La3/a;", "LR/b;", "meta", "", "relativePathToFilteringRules", "<init>", "(LR/b;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Lf3/a;", "b", "(Lf3/a;)LR/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "LR/b;", "c", "()LR/b;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class FilterImpExEntry implements JsonSerializable2, JsonDeserializable<FilterImpExEntry> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final FilterMetaImpExEntry meta;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String relativePathToFilteringRules;

    public FilterImpExEntry(FilterMetaImpExEntry filterMetaImpExEntry, String str) {
        this.meta = filterMetaImpExEntry;
        this.relativePathToFilteringRules = str;
    }

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FilterImpExEntry mo7a(DeserializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        return new FilterImpExEntry((FilterMetaImpExEntry) view.mo10222p("meta", FilterMetaImpExEntry.INSTANCE), view.mo10221o("relativePathToFilteringRules"));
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
    public final void m5635e(String str) {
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
        return Intrinsics.m19854a(this.meta, filterImpExEntry.meta) && Intrinsics.m19854a(this.relativePathToFilteringRules, filterImpExEntry.relativePathToFilteringRules);
    }

    public int hashCode() {
        FilterMetaImpExEntry filterMetaImpExEntry = this.meta;
        int iHashCode = (filterMetaImpExEntry == null ? 0 : filterMetaImpExEntry.hashCode()) * 31;
        String str = this.relativePathToFilteringRules;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        FilterMetaImpExEntry filterMetaImpExEntry = this.meta;
        if (filterMetaImpExEntry != null) {
            view.mo10248n("meta", filterMetaImpExEntry);
        }
        view.mo10236b("relativePathToFilteringRules", this.relativePathToFilteringRules);
    }

    public String toString() {
        return "FilterImpExEntry(meta=" + this.meta + ", relativePathToFilteringRules=" + this.relativePathToFilteringRules + ")";
    }
}
