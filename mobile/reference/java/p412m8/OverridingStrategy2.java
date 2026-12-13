package p412m8;

import java.util.Collection;
import p098J7.CallableMemberDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.k, reason: use source file name */
/* JADX INFO: compiled from: OverridingStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class OverridingStrategy2 {
    /* JADX INFO: renamed from: a */
    public abstract void mo8055a(CallableMemberDescriptor callableMemberDescriptor);

    /* JADX INFO: renamed from: b */
    public abstract void mo35219b(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);

    /* JADX INFO: renamed from: c */
    public abstract void mo35220c(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);

    /* JADX INFO: renamed from: d */
    public void mo11635d(CallableMemberDescriptor member, Collection<? extends CallableMemberDescriptor> overridden) {
        Intrinsics3.m34267g(member, "member");
        Intrinsics3.m34267g(overridden, "overridden");
        member.mo1400r0(overridden);
    }
}
