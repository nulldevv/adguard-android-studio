package p371j0;

import java.util.List;
import p110L.Category;
import p110L.DataToImpEx;
import p110L.ImpExMigrationStorage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j0.e, reason: use source file name */
/* JADX INFO: compiled from: RequisiteForImport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lj0/e;", "", "LL/j;", "storage", "LL/d;", "dataToImport", "", "LL/a;", "categories", "<init>", "(LL/j;LL/d;Ljava/util/List;)V", "a", "LL/j;", "c", "()LL/j;", "b", "LL/d;", "()LL/d;", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RequisiteForImport {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ImpExMigrationStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DataToImpEx dataToImport;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<Category> categories;

    public RequisiteForImport(ImpExMigrationStorage storage, DataToImpEx dataToImport, List<Category> categories) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(dataToImport, "dataToImport");
        Intrinsics3.m34267g(categories, "categories");
        this.storage = storage;
        this.dataToImport = dataToImport;
        this.categories = categories;
    }

    /* JADX INFO: renamed from: a */
    public final List<Category> m32951a() {
        return this.categories;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DataToImpEx getDataToImport() {
        return this.dataToImport;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ImpExMigrationStorage getStorage() {
        return this.storage;
    }
}
