package p457u7;

import java.util.Collection;
import p160R6.CallableMemberDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.k, reason: use source file name */
/* JADX INFO: compiled from: OverridingStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class OverridingStrategy2 {
    /* JADX INFO: renamed from: a */
    public abstract void mo426a(CallableMemberDescriptor callableMemberDescriptor);

    /* JADX INFO: renamed from: b */
    public abstract void mo25346b(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);

    /* JADX INFO: renamed from: c */
    public abstract void mo25347c(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);

    /* JADX INFO: renamed from: d */
    public void mo10034d(CallableMemberDescriptor member, Collection<? extends CallableMemberDescriptor> overridden) {
        Intrinsics.m19859f(member, "member");
        Intrinsics.m19859f(overridden, "overridden");
        member.mo3398v0(overridden);
    }
}
