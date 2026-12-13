package p300f0;

import java.util.List;
import p081J.Category;
import p081J.DataToImpEx;
import p081J.ImpExMigrationStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f0.c, reason: use source file name */
/* JADX INFO: compiled from: RequisiteForExport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lf0/c;", "", "LJ/i;", "storage", "LJ/c;", "dataToExport", "", "LJ/a;", "categories", "<init>", "(LJ/i;LJ/c;Ljava/util/List;)V", "a", "LJ/i;", "c", "()LJ/i;", "b", "LJ/c;", "()LJ/c;", "Ljava/util/List;", "()Ljava/util/List;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RequisiteForExport {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ImpExMigrationStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DataToImpEx dataToExport;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<Category> categories;

    public RequisiteForExport(ImpExMigrationStorage storage, DataToImpEx dataToExport, List<Category> categories) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(dataToExport, "dataToExport");
        Intrinsics.m19859f(categories, "categories");
        this.storage = storage;
        this.dataToExport = dataToExport;
        this.categories = categories;
    }

    /* JADX INFO: renamed from: a */
    public final List<Category> m14795a() {
        return this.categories;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DataToImpEx getDataToExport() {
        return this.dataToExport;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ImpExMigrationStorage getStorage() {
        return this.storage;
    }
}
