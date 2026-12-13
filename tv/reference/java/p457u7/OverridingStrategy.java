package p457u7;

import p160R6.CallableMemberDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.j, reason: use source file name */
/* JADX INFO: compiled from: OverridingStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class OverridingStrategy extends OverridingStrategy2 {
    @Override // p457u7.OverridingStrategy2
    /* JADX INFO: renamed from: b */
    public void mo25346b(CallableMemberDescriptor first, CallableMemberDescriptor second) {
        Intrinsics.m19859f(first, "first");
        Intrinsics.m19859f(second, "second");
        mo427e(first, second);
    }

    @Override // p457u7.OverridingStrategy2
    /* JADX INFO: renamed from: c */
    public void mo25347c(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
        Intrinsics.m19859f(fromSuper, "fromSuper");
        Intrinsics.m19859f(fromCurrent, "fromCurrent");
        mo427e(fromSuper, fromCurrent);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo427e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);
}
