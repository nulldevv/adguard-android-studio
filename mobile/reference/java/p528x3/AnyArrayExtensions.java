package p528x3;

import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.a, reason: use source file name */
/* JADX INFO: compiled from: AnyArrayExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\b\u001a\u0004\u0018\u00010\u0007*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"", "", "", "index", "", "a", "([Ljava/lang/Object;I)Ljava/lang/Long;", "", "b", "([Ljava/lang/Object;I)Ljava/lang/String;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class AnyArrayExtensions {
    /* JADX INFO: renamed from: a */
    public static final Long m39791a(Object[] objArr, int i10) {
        Intrinsics3.m34267g(objArr, "<this>");
        Object objM28480O = _Arrays.m28480O(objArr, i10);
        if (objM28480O instanceof Long) {
            return (Long) objM28480O;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m39792b(Object[] objArr, int i10) {
        Intrinsics3.m34267g(objArr, "<this>");
        Object objM28480O = _Arrays.m28480O(objArr, i10);
        if (objM28480O instanceof String) {
            return (String) objM28480O;
        }
        return null;
    }
}
