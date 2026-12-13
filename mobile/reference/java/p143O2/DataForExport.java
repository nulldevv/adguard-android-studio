package p143O2;

import android.net.Uri;
import p371j0.RequisiteForExport;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExportUiState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LO2/b;", "", "Landroid/net/Uri;", "uri", "Lj0/d;", "requisite", "<init>", "(Landroid/net/Uri;Lj0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "Lj0/d;", "()Lj0/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DataForExport {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Uri uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final RequisiteForExport requisite;

    public DataForExport(Uri uri, RequisiteForExport requisite) {
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(requisite, "requisite");
        this.uri = uri;
        this.requisite = requisite;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RequisiteForExport getRequisite() {
        return this.requisite;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataForExport)) {
            return false;
        }
        DataForExport dataForExport = (DataForExport) other;
        return Intrinsics3.m34262b(this.uri, dataForExport.uri) && Intrinsics3.m34262b(this.requisite, dataForExport.requisite);
    }

    public int hashCode() {
        return (this.uri.hashCode() * 31) + this.requisite.hashCode();
    }

    public String toString() {
        return "DataForExport(uri=" + this.uri + ", requisite=" + this.requisite + ")";
    }
}
