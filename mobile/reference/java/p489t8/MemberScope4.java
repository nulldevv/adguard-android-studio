package p489t8;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p334f7.MutableCollections;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t8.j, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberScope4 {
    /* JADX INFO: renamed from: a */
    public static final Set<Name2> m38220a(Iterable<? extends MemberScope3> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator<? extends MemberScope3> it = iterable.iterator();
        while (it.hasNext()) {
            Set<Name2> setMo1457f = it.next().mo1457f();
            if (setMo1457f == null) {
                return null;
            }
            MutableCollections.m28640C(hashSet, setMo1457f);
        }
        return hashSet;
    }
}
