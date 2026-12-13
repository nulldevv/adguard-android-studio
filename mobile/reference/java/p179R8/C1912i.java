package p179R8;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: R8.i */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1912i {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m10519a(AtomicReferenceArray atomicReferenceArray, int i10, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i10, obj, obj2)) {
            if (atomicReferenceArray.get(i10) != obj) {
                return false;
            }
        }
        return true;
    }
}
