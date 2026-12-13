package p089J7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p160R6.ModuleCapability;
import p386n6.Iterables2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.h, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeRefiner2 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<KotlinTypeRefiner3<KotlinTypeRefiner4>> f2461a = new ModuleCapability<>("KotlinTypeRefiner");

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<KotlinTypeRefiner3<KotlinTypeRefiner4>> m3058a() {
        return f2461a;
    }

    /* JADX INFO: renamed from: b */
    public static final List<KotlinType2> m3059b(KotlinTypeRefiner kotlinTypeRefiner, Iterable<? extends KotlinType2> types) {
        Intrinsics.m19859f(kotlinTypeRefiner, "<this>");
        Intrinsics.m19859f(types, "types");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(types, 10));
        Iterator<? extends KotlinType2> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinTypeRefiner.mo2713a(it.next()));
        }
        return arrayList;
    }
}
