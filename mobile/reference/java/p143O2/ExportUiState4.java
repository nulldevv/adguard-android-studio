package p143O2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.f, reason: use source file name */
/* JADX INFO: compiled from: ExportUiState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"LO2/f;", "", "a", "b", "c", "LO2/f$a;", "LO2/f$b;", "LO2/f$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ExportUiState4 {

    /* JADX INFO: renamed from: O2.f$a, reason: from toString */
    /* JADX INFO: compiled from: ExportUiState.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"LO2/f$a;", "LO2/f;", "", "LO2/a;", "items", "", "busy", "<init>", "(Ljava/util/List;Z)V", "a", "(Ljava/util/List;Z)LO2/f$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "b", "Z", "c", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Categories implements ExportUiState4 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<CategoryItem> items;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean busy;

        public Categories(List<CategoryItem> items, boolean z9) {
            Intrinsics3.m34267g(items, "items");
            this.items = items;
            this.busy = z9;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Categories m9147b(Categories categories, List list, boolean z9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = categories.items;
            }
            if ((i10 & 2) != 0) {
                z9 = categories.busy;
            }
            return categories.m9148a(list, z9);
        }

        /* JADX INFO: renamed from: a */
        public final Categories m9148a(List<CategoryItem> items, boolean busy) {
            Intrinsics3.m34267g(items, "items");
            return new Categories(items, busy);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBusy() {
            return this.busy;
        }

        /* JADX INFO: renamed from: d */
        public final List<CategoryItem> m9150d() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Categories)) {
                return false;
            }
            Categories categories = (Categories) other;
            return Intrinsics3.m34262b(this.items, categories.items) && this.busy == categories.busy;
        }

        public int hashCode() {
            return (this.items.hashCode() * 31) + Boolean.hashCode(this.busy);
        }

        public String toString() {
            return "Categories(items=" + this.items + ", busy=" + this.busy + ")";
        }
    }

    /* JADX INFO: renamed from: O2.f$b */
    /* JADX INFO: compiled from: ExportUiState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LO2/f$b;", "LO2/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class b implements ExportUiState4 {

        /* JADX INFO: renamed from: a */
        public static final b f7684a = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 415948862;
        }

        public String toString() {
            return "Success";
        }
    }

    /* JADX INFO: renamed from: O2.f$c */
    /* JADX INFO: compiled from: ExportUiState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LO2/f$c;", "LO2/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c implements ExportUiState4 {

        /* JADX INFO: renamed from: a */
        public static final c f7685a = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 338818710;
        }

        public String toString() {
            return "Uninitialized";
        }
    }
}
