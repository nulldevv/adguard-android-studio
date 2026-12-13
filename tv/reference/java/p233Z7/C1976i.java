package p233Z7;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: Z7.i */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1976i {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m8632a(AtomicReferenceArray atomicReferenceArray, int i9, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i9, obj, obj2)) {
            if (atomicReferenceArray.get(i9) != obj) {
                return false;
            }
        }
        return true;
    }
}
