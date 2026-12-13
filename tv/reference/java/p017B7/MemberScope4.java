package p017B7;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p386n6.MutableCollections;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B7.j, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberScope4 {
    /* JADX INFO: renamed from: a */
    public static final Set<Name2> m432a(Iterable<? extends MemberScope3> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator<? extends MemberScope3> it = iterable.iterator();
        while (it.hasNext()) {
            Set<Name2> setMo387f = it.next().mo387f();
            if (setMo387f == null) {
                return null;
            }
            MutableCollections.m22341C(hashSet, setMo387f);
        }
        return hashSet;
    }
}
