package androidx.p562lifecycle;

import p159P8.Dispatchers;
import p159P8.Supervisor2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.lifecycle.LifecycleKt, reason: use source file name */
/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"coroutineScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroidx/lifecycle/Lifecycle;", "getCoroutineScope", "(Landroidx/lifecycle/Lifecycle;)Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycle-common"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class Lifecycle4 {
    public static final Lifecycle2 getCoroutineScope(Lifecycle lifecycle) {
        Lifecycle3 lifecycle3;
        Intrinsics3.m34267g(lifecycle, "<this>");
        do {
            Lifecycle3 lifecycle4 = (Lifecycle3) lifecycle.getInternalScopeRef().get();
            if (lifecycle4 != null) {
                return lifecycle4;
            }
            lifecycle3 = new Lifecycle3(lifecycle, Supervisor2.m9840b(null, 1, null).plus(Dispatchers.m9888c().getImmediate()));
        } while (!C3554e.m15112a(lifecycle.getInternalScopeRef(), null, lifecycle3));
        lifecycle3.register();
        return lifecycle3;
    }
}
