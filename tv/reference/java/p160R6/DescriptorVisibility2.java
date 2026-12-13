package p160R6;

import p026C7.ReceiverValue;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.u, reason: use source file name */
/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DescriptorVisibility2 {
    /* JADX INFO: renamed from: a */
    public final Integer m5864a(DescriptorVisibility2 visibility) {
        Intrinsics.m19859f(visibility, "visibility");
        return mo5835b().mo5832a(visibility.mo5835b());
    }

    /* JADX INFO: renamed from: b */
    public abstract Visibility2 mo5835b();

    /* JADX INFO: renamed from: c */
    public abstract String mo5836c();

    /* JADX INFO: renamed from: d */
    public final boolean m5865d() {
        return mo5835b().m5833c();
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9);

    /* JADX INFO: renamed from: f */
    public abstract DescriptorVisibility2 mo5837f();

    public final String toString() {
        return mo5835b().toString();
    }
}
