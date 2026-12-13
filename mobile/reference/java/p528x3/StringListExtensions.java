package p528x3;

import java.util.ArrayList;
import java.util.List;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.w, reason: use source file name */
/* JADX INFO: compiled from: StringListExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m34209d2 = {"", "", "a", "(Ljava/util/List;)Ljava/util/List;", "", "b", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StringListExtensions {
    /* JADX INFO: renamed from: a */
    public static final List<String> m39843a(List<String> list) {
        Intrinsics3.m34267g(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!StringsJVM.m8988K((String) obj, "//", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final List<String> m39844b(List<String> list) {
        Intrinsics3.m34267g(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!StringsJVM.m8988K((String) obj, "//", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
