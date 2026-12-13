package p444t4;

import java.util.Collection;
import java.util.Iterator;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.d, reason: use source file name */
/* JADX INFO: compiled from: BuildAuthenticity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "", "current", "recorded", "", "a", "(Ljava/util/Collection;Ljava/util/Collection;)Ljava/lang/Boolean;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class BuildAuthenticity2 {
    /* JADX INFO: renamed from: a */
    public static final Boolean m24708a(Collection<String> current, Collection<String> recorded) {
        Intrinsics.m19859f(current, "current");
        Intrinsics.m19859f(recorded, "recorded");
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
