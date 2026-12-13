package p357h8;

import java.util.ArrayList;
import java.util.List;
import p346g8.JvmProtoBuf;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.h, reason: use source file name */
/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmNameResolver2 {
    /* JADX INFO: renamed from: a */
    public static final List<JvmProtoBuf.e.c> m29620a(List<JvmProtoBuf.e.c> list) {
        Intrinsics3.m34267g(list, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list.size());
        for (JvmProtoBuf.e.c cVar : list) {
            int iM29319F = cVar.m29319F();
            for (int i10 = 0; i10 < iM29319F; i10++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
