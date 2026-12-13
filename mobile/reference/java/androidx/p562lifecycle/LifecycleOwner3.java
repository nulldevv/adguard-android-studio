package androidx.p562lifecycle;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.lifecycle.LifecycleOwnerKt, reason: use source file name */
/* JADX INFO: compiled from: LifecycleOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"lifecycleScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleScope", "(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycle-common"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class LifecycleOwner3 {
    public static final Lifecycle2 getLifecycleScope(LifecycleOwner lifecycleOwner) {
        Intrinsics3.m34267g(lifecycleOwner, "<this>");
        return Lifecycle4.getCoroutineScope(lifecycleOwner.getLifecycle());
    }
}
