package p143O2;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p110L.Category;
import p371j0.RequisiteForImport;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: ImportUiState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ>\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m34209d2 = {"LO2/c;", "", "Landroid/net/Uri;", "uri", "Lj0/e;", "requisite", "LO2/o;", "themeSnapshot", "", "LL/a;", "selectedCategories", "<init>", "(Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;)V", "a", "(Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;)LO2/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", "b", "Lj0/e;", "c", "()Lj0/e;", "LO2/o;", "e", "()LO2/o;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DataForImport {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Uri uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final RequisiteForImport requisite;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final ThemeSnapshot themeSnapshot;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Category> selectedCategories;

    /* JADX WARN: Multi-variable type inference failed */
    public DataForImport(Uri uri, RequisiteForImport requisite, ThemeSnapshot themeSnapshot, List<? extends Category> selectedCategories) {
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(requisite, "requisite");
        Intrinsics3.m34267g(themeSnapshot, "themeSnapshot");
        Intrinsics3.m34267g(selectedCategories, "selectedCategories");
        this.uri = uri;
        this.requisite = requisite;
        this.themeSnapshot = themeSnapshot;
        this.selectedCategories = selectedCategories;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DataForImport m9134b(DataForImport dataForImport, Uri uri, RequisiteForImport requisiteForImport, ThemeSnapshot themeSnapshot, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uri = dataForImport.uri;
        }
        if ((i10 & 2) != 0) {
            requisiteForImport = dataForImport.requisite;
        }
        if ((i10 & 4) != 0) {
            themeSnapshot = dataForImport.themeSnapshot;
        }
        if ((i10 & 8) != 0) {
            list = dataForImport.selectedCategories;
        }
        return dataForImport.m9135a(uri, requisiteForImport, themeSnapshot, list);
    }

    /* JADX INFO: renamed from: a */
    public final DataForImport m9135a(Uri uri, RequisiteForImport requisite, ThemeSnapshot themeSnapshot, List<? extends Category> selectedCategories) {
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(requisite, "requisite");
        Intrinsics3.m34267g(themeSnapshot, "themeSnapshot");
        Intrinsics3.m34267g(selectedCategories, "selectedCategories");
        return new DataForImport(uri, requisite, themeSnapshot, selectedCategories);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RequisiteForImport getRequisite() {
        return this.requisite;
    }

    /* JADX INFO: renamed from: d */
    public final List<Category> m9137d() {
        return this.selectedCategories;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ThemeSnapshot getThemeSnapshot() {
        return this.themeSnapshot;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataForImport)) {
            return false;
        }
        DataForImport dataForImport = (DataForImport) other;
        return Intrinsics3.m34262b(this.uri, dataForImport.uri) && Intrinsics3.m34262b(this.requisite, dataForImport.requisite) && Intrinsics3.m34262b(this.themeSnapshot, dataForImport.themeSnapshot) && Intrinsics3.m34262b(this.selectedCategories, dataForImport.selectedCategories);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (((((this.uri.hashCode() * 31) + this.requisite.hashCode()) * 31) + this.themeSnapshot.hashCode()) * 31) + this.selectedCategories.hashCode();
    }

    public String toString() {
        return "DataForImport(uri=" + this.uri + ", requisite=" + this.requisite + ", themeSnapshot=" + this.themeSnapshot + ", selectedCategories=" + this.selectedCategories + ")";
    }
}
