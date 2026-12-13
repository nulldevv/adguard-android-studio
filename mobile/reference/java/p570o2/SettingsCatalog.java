package p570o2;

import java.util.ArrayList;
import java.util.List;
import p334f7.Iterables2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.G0, reason: use source file name */
/* JADX INFO: compiled from: SettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u000f\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m34209d2 = {"Lo2/G0;", "", "", "Lo2/y0;", "a", "()Ljava/util/List;", "Lo2/l;", "store", "Lo2/k;", "b", "(Lo2/l;)Ljava/util/List;", "Lo2/a;", "Lo2/c;", "Lo2/g;", "Lo2/r;", "Lo2/s;", "Lo2/t;", "Lo2/z;", "Lo2/K;", "Lo2/L;", "Lo2/a0;", "Lo2/b0;", "Lo2/d0;", "Lo2/i0;", "Lo2/L0;", "Lo2/O0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SettingsCatalog {

    /* JADX INFO: renamed from: o2.G0$a */
    /* JADX INFO: compiled from: SettingsCatalog.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static List<CatalogRow> m35529a(SettingsCatalog settingsCatalog, CatalogStore store) {
            Intrinsics3.m34267g(store, "store");
            List<SettingDescriptor> listMo35527a = settingsCatalog.mo35527a();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo35527a, 10));
            for (SettingDescriptor settingDescriptor : listMo35527a) {
                arrayList.add(new CatalogRow(settingDescriptor, SettingsCatalog2.m35535a(settingDescriptor, store)));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: a */
    List<SettingDescriptor> mo35527a();

    /* JADX INFO: renamed from: b */
    List<CatalogRow> mo35528b(CatalogStore store);
}
