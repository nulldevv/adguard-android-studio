package p003A2;

import java.util.List;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.n, reason: use source file name */
/* JADX INFO: compiled from: ListExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"T", "", "", "index", "a", "(Ljava/util/List;I)Ljava/lang/Object;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ListExtensions {
    /* JADX INFO: renamed from: a */
    public static final <T> T m96a(List<? extends T> list, int i9) {
        Intrinsics.m19859f(list, "<this>");
        if (i9 < 0 || i9 >= list.size()) {
            return null;
        }
        return list.get(i9);
    }
}
