package p143O2;

import android.net.Uri;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p110L.Category;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.l, reason: use source file name and from toString */
/* JADX INFO: compiled from: PendingImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u001dB3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b!\u0010(¨\u0006)"}, m34209d2 = {"LO2/l;", "", "", "LO2/n;", "skipped", "LO2/m;", "pendingCheck", "Landroid/net/Uri;", "uri", "", "LL/a;", "selectedCategories", "<init>", "(Ljava/util/Set;LO2/m;Landroid/net/Uri;Ljava/util/List;)V", "Landroid/os/Bundle;", "bundle", "Le7/E;", "e", "(Landroid/os/Bundle;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "b", "LO2/m;", "()LO2/m;", "Landroid/net/Uri;", DateTokenConverter.CONVERTER_KEY, "()Landroid/net/Uri;", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class PendingImport {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Set<ImportUiState6> skipped;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final ImportUiState5 pendingCheck;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Uri uri;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Category> selectedCategories;

    /* JADX INFO: renamed from: O2.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PendingImport.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m34209d2 = {"LO2/l$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "LO2/l;", "a", "(Landroid/os/Bundle;)LO2/l;", "", "KEY_PENDING_CHECK", "Ljava/lang/String;", "KEY_SELECTED_CATEGORIES", "KEY_SKIPPED", "KEY_URI", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PendingImport m9181a(Bundle bundle) {
            Category next;
            ImportUiState6 next2;
            Intrinsics3.m34267g(bundle, "bundle");
            String string = bundle.getString("pending_import.pending_check");
            if (string == null) {
                return null;
            }
            String[] stringArray = bundle.getStringArray("pending_import.skipped");
            if (stringArray == null) {
                stringArray = new String[0];
            }
            String string2 = bundle.getString("pending_import.uri");
            if (string2 == null) {
                return null;
            }
            String[] stringArray2 = bundle.getStringArray("pending_import.selected_categories");
            if (stringArray2 == null) {
                stringArray2 = new String[0];
            }
            ArrayList arrayList = new ArrayList();
            for (String str : stringArray) {
                Iterator<ImportUiState6> it = ImportUiState6.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics3.m34262b(next2.name(), str));
                ImportUiState6 importUiState6 = next2;
                if (importUiState6 != null) {
                    arrayList.add(importUiState6);
                }
            }
            Set setM28202d1 = _Collections.m28202d1(arrayList);
            ImportUiState5 importUiState5ValueOf = ImportUiState5.valueOf(string);
            Uri uri = Uri.parse(string2);
            Intrinsics3.m34266f(uri, "parse(...)");
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : stringArray2) {
                Iterator<Category> it2 = Category.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics3.m34262b(next.name(), str2));
                Category category = next;
                if (category != null) {
                    arrayList2.add(category);
                }
            }
            return new PendingImport(setM28202d1, importUiState5ValueOf, uri, arrayList2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PendingImport(Set<? extends ImportUiState6> skipped, ImportUiState5 pendingCheck, Uri uri, List<? extends Category> selectedCategories) {
        Intrinsics3.m34267g(skipped, "skipped");
        Intrinsics3.m34267g(pendingCheck, "pendingCheck");
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(selectedCategories, "selectedCategories");
        this.skipped = skipped;
        this.pendingCheck = pendingCheck;
        this.uri = uri;
        this.selectedCategories = selectedCategories;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ImportUiState5 getPendingCheck() {
        return this.pendingCheck;
    }

    /* JADX INFO: renamed from: b */
    public final List<Category> m9177b() {
        return this.selectedCategories;
    }

    /* JADX INFO: renamed from: c */
    public final Set<ImportUiState6> m9178c() {
        return this.skipped;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: e */
    public final void m9180e(Bundle bundle) {
        Intrinsics3.m34267g(bundle, "bundle");
        Set<ImportUiState6> set = this.skipped;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((ImportUiState6) it.next()).name());
        }
        bundle.putStringArray("pending_import.skipped", (String[]) arrayList.toArray(new String[0]));
        bundle.putString("pending_import.pending_check", this.pendingCheck.name());
        bundle.putString("pending_import.uri", this.uri.toString());
        List<Category> list = this.selectedCategories;
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Category) it2.next()).name());
        }
        bundle.putStringArray("pending_import.selected_categories", (String[]) arrayList2.toArray(new String[0]));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingImport)) {
            return false;
        }
        PendingImport pendingImport = (PendingImport) other;
        return Intrinsics3.m34262b(this.skipped, pendingImport.skipped) && this.pendingCheck == pendingImport.pendingCheck && Intrinsics3.m34262b(this.uri, pendingImport.uri) && Intrinsics3.m34262b(this.selectedCategories, pendingImport.selectedCategories);
    }

    public int hashCode() {
        return (((((this.skipped.hashCode() * 31) + this.pendingCheck.hashCode()) * 31) + this.uri.hashCode()) * 31) + this.selectedCategories.hashCode();
    }

    public String toString() {
        return "PendingImport(skipped=" + this.skipped + ", pendingCheck=" + this.pendingCheck + ", uri=" + this.uri + ", selectedCategories=" + this.selectedCategories + ")";
    }
}
