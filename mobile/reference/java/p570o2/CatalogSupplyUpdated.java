package p570o2;

import java.util.List;
import java.util.Set;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.n, reason: use source file name and from toString */
/* JADX INFO: compiled from: CatalogSupplyUpdated.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lo2/n;", "", "", "Lo2/k;", "rows", "", "Lo2/A0;", "changedKeys", "", "isReseed", "<init>", "(Ljava/util/List;Ljava/util/Set;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/util/Set;", "()Ljava/util/Set;", "c", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CatalogSupplyUpdated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<CatalogRow> rows;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Set<SettingKey> changedKeys;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isReseed;

    /* JADX WARN: Multi-variable type inference failed */
    public CatalogSupplyUpdated(List<CatalogRow> rows, Set<? extends SettingKey> changedKeys, boolean z9) {
        Intrinsics3.m34267g(rows, "rows");
        Intrinsics3.m34267g(changedKeys, "changedKeys");
        this.rows = rows;
        this.changedKeys = changedKeys;
        this.isReseed = z9;
    }

    /* JADX INFO: renamed from: a */
    public final Set<SettingKey> m36039a() {
        return this.changedKeys;
    }

    /* JADX INFO: renamed from: b */
    public final List<CatalogRow> m36040b() {
        return this.rows;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsReseed() {
        return this.isReseed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogSupplyUpdated)) {
            return false;
        }
        CatalogSupplyUpdated catalogSupplyUpdated = (CatalogSupplyUpdated) other;
        return Intrinsics3.m34262b(this.rows, catalogSupplyUpdated.rows) && Intrinsics3.m34262b(this.changedKeys, catalogSupplyUpdated.changedKeys) && this.isReseed == catalogSupplyUpdated.isReseed;
    }

    public int hashCode() {
        return (((this.rows.hashCode() * 31) + this.changedKeys.hashCode()) * 31) + Boolean.hashCode(this.isReseed);
    }

    public String toString() {
        return "CatalogSupplyUpdated(rows=" + this.rows + ", changedKeys=" + this.changedKeys + ", isReseed=" + this.isReseed + ")";
    }
}
