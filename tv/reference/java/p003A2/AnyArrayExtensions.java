package p003A2;

import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.a, reason: use source file name */
/* JADX INFO: compiled from: AnyArrayExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\b\u001a\u0004\u0018\u00010\u0007*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"", "", "", "index", "", "a", "([Ljava/lang/Object;I)Ljava/lang/Long;", "", "b", "([Ljava/lang/Object;I)Ljava/lang/String;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class AnyArrayExtensions {
    /* JADX INFO: renamed from: a */
    public static final Long m65a(Object[] objArr, int i9) {
        Intrinsics.m19859f(objArr, "<this>");
        Object objM22182O = _Arrays.m22182O(objArr, i9);
        if (objM22182O instanceof Long) {
            return (Long) objM22182O;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m66b(Object[] objArr, int i9) {
        Intrinsics.m19859f(objArr, "<this>");
        Object objM22182O = _Arrays.m22182O(objArr, i9);
        if (objM22182O instanceof String) {
            return (String) objM22182O;
        }
        return null;
    }
}
