package p161R7;

import java.util.Collection;
import java.util.LinkedHashSet;
import p017B7.MemberScope3;
import p170S7.SmartList;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R7.a, reason: use source file name */
/* JADX INFO: compiled from: scopeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class scopeUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <T> Collection<T> m5877a(Collection<? extends T> collection, Collection<? extends T> collection2) {
        Intrinsics.m19859f(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == 0) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final SmartList<MemberScope3> m5878b(Iterable<? extends MemberScope3> scopes) {
        Intrinsics.m19859f(scopes, "scopes");
        SmartList<MemberScope3> smartList = new SmartList<>();
        for (MemberScope3 memberScope3 : scopes) {
            MemberScope3 memberScope4 = memberScope3;
            if (memberScope4 != null && memberScope4 != MemberScope3.b.f336b) {
                smartList.add(memberScope3);
            }
        }
        return smartList;
    }
}
