package androidx.p516lifecycle;

import p215X7.Dispatchers;
import p215X7.Supervisor2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.LifecycleKt, reason: use source file name */
/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"coroutineScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroidx/lifecycle/Lifecycle;", "getCoroutineScope", "(Landroidx/lifecycle/Lifecycle;)Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycle-common"}, m19803k = 2, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class Lifecycle4 {
    public static final Lifecycle2 getCoroutineScope(Lifecycle lifecycle) {
        Lifecycle3 lifecycle3;
        Intrinsics.m19859f(lifecycle, "<this>");
        do {
            Lifecycle3 lifecycle4 = (Lifecycle3) lifecycle.getInternalScopeRef().get();
            if (lifecycle4 != null) {
                return lifecycle4;
            }
            lifecycle3 = new Lifecycle3(lifecycle, Supervisor2.m7829b(null, 1, null).plus(Dispatchers.m7877c().getImmediate()));
        } while (!C2833e.m9462a(lifecycle.getInternalScopeRef(), null, lifecycle3));
        lifecycle3.register();
        return lifecycle3;
    }
}
