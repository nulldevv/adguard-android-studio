package p407p7;

import java.util.ArrayList;
import java.util.List;
import p397o7.JvmProtoBuf;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.h, reason: use source file name */
/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmNameResolver2 {
    /* JADX INFO: renamed from: a */
    public static final List<JvmProtoBuf.e.c> m23220a(List<JvmProtoBuf.e.c> list) {
        Intrinsics.m19859f(list, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list.size());
        for (JvmProtoBuf.e.c cVar : list) {
            int iM22863F = cVar.m22863F();
            for (int i9 = 0; i9 < iM22863F; i9++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
