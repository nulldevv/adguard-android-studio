package p099J8;

import java.util.Collection;
import java.util.LinkedHashSet;
import p109K8.SmartList;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J8.a, reason: use source file name */
/* JADX INFO: compiled from: scopeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class scopeUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <T> Collection<T> m6998a(Collection<? extends T> collection, Collection<? extends T> collection2) {
        Intrinsics3.m34267g(collection2, "collection");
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
    public static final SmartList<MemberScope3> m6999b(Iterable<? extends MemberScope3> scopes) {
        Intrinsics3.m34267g(scopes, "scopes");
        SmartList<MemberScope3> smartList = new SmartList<>();
        for (MemberScope3 memberScope3 : scopes) {
            MemberScope3 memberScope4 = memberScope3;
            if (memberScope4 != null && memberScope4 != MemberScope3.b.f40053b) {
                smartList.add(memberScope3);
            }
        }
        return smartList;
    }
}
