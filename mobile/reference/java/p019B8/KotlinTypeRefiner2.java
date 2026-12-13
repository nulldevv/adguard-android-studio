package p019B8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.ModuleCapability;
import p334f7.Iterables2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.h, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeRefiner2 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<KotlinTypeRefiner3<KotlinTypeRefiner4>> f563a = new ModuleCapability<>("KotlinTypeRefiner");

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<KotlinTypeRefiner3<KotlinTypeRefiner4>> m872a() {
        return f563a;
    }

    /* JADX INFO: renamed from: b */
    public static final List<KotlinType2> m873b(KotlinTypeRefiner kotlinTypeRefiner, Iterable<? extends KotlinType2> types) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "<this>");
        Intrinsics3.m34267g(types, "types");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(types, 10));
        Iterator<? extends KotlinType2> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinTypeRefiner.mo486a(it.next()));
        }
        return arrayList;
    }
}
