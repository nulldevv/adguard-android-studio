package p450q2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p461r2.SearchQueryNormalization;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.CatalogRow;

/* JADX INFO: renamed from: q2.c, reason: use source file name */
/* JADX INFO: compiled from: SearchableSetting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lq2/c;", "", "Lo2/k;", "row", "", "categoryTitle", "categorySummary", "", "searchableTexts", "<init>", "(Lo2/k;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "query", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Z", "a", "Lo2/k;", "c", "()Lo2/k;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "Ljava/util/List;", "getSearchableTexts", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SearchableSetting {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CatalogRow row;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String categoryTitle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String categorySummary;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<String> searchableTexts;

    public SearchableSetting(CatalogRow row, String categoryTitle, String str, List<String> searchableTexts) {
        Intrinsics3.m34267g(row, "row");
        Intrinsics3.m34267g(categoryTitle, "categoryTitle");
        Intrinsics3.m34267g(searchableTexts, "searchableTexts");
        this.row = row;
        this.categoryTitle = categoryTitle;
        this.categorySummary = str;
        this.searchableTexts = searchableTexts;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCategorySummary() {
        return this.categorySummary;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CatalogRow getRow() {
        return this.row;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m37466d(String query) {
        Intrinsics3.m34267g(query, "query");
        String strM37726b = SearchQueryNormalization.m37726b(query);
        if (StringsJVM.m8997y(strM37726b)) {
            return false;
        }
        List<String> list = this.searchableTexts;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Strings2.m9014N((String) it.next(), strM37726b, true)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object other) {
        if (other instanceof SearchableSetting) {
            SearchableSetting searchableSetting = (SearchableSetting) other;
            if (Intrinsics3.m34262b(this.row.getDescriptor().getKey(), searchableSetting.row.getDescriptor().getKey()) && Intrinsics3.m34262b(this.row.getSnapshot(), searchableSetting.row.getSnapshot())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.row.getDescriptor().getKey().hashCode() * 31) + this.row.getSnapshot().hashCode();
    }
}
