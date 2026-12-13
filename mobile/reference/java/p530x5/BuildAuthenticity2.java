package p530x5;

import java.util.Collection;
import java.util.Iterator;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.d, reason: use source file name */
/* JADX INFO: compiled from: BuildAuthenticity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"", "", "current", "recorded", "", "a", "(Ljava/util/Collection;Ljava/util/Collection;)Ljava/lang/Boolean;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class BuildAuthenticity2 {
    /* JADX INFO: renamed from: a */
    public static final Boolean m39884a(Collection<String> current, Collection<String> recorded) {
        Intrinsics3.m34267g(current, "current");
        Intrinsics3.m34267g(recorded, "recorded");
        if (current.isEmpty()) {
            return null;
        }
        if (recorded.isEmpty()) {
            return Boolean.FALSE;
        }
        boolean z9 = true;
        if (!current.isEmpty()) {
            Iterator<T> it = current.iterator();
            while (it.hasNext()) {
                if (!recorded.contains((String) it.next())) {
                    z9 = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z9);
    }
}
