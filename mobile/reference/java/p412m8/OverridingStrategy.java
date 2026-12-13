package p412m8;

import p098J7.CallableMemberDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.j, reason: use source file name */
/* JADX INFO: compiled from: OverridingStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class OverridingStrategy extends OverridingStrategy2 {
    @Override // p412m8.OverridingStrategy2
    /* JADX INFO: renamed from: b */
    public void mo35219b(CallableMemberDescriptor first, CallableMemberDescriptor second) {
        Intrinsics3.m34267g(first, "first");
        Intrinsics3.m34267g(second, "second");
        mo8056e(first, second);
    }

    @Override // p412m8.OverridingStrategy2
    /* JADX INFO: renamed from: c */
    public void mo35220c(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
        Intrinsics3.m34267g(fromSuper, "fromSuper");
        Intrinsics3.m34267g(fromCurrent, "fromCurrent");
        mo8056e(fromSuper, fromCurrent);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo8056e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);
}
