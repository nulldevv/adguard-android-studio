package p098J7;

import p500u8.ReceiverValue;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.u, reason: use source file name */
/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DescriptorVisibility2 {
    /* JADX INFO: renamed from: a */
    public final Integer m6985a(DescriptorVisibility2 visibility) {
        Intrinsics3.m34267g(visibility, "visibility");
        return mo6956b().mo6953a(visibility.mo6956b());
    }

    /* JADX INFO: renamed from: b */
    public abstract Visibility2 mo6956b();

    /* JADX INFO: renamed from: c */
    public abstract String mo6957c();

    /* JADX INFO: renamed from: d */
    public final boolean m6986d() {
        return mo6956b().m6954c();
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9);

    /* JADX INFO: renamed from: f */
    public abstract DescriptorVisibility2 mo6958f();

    public final String toString() {
        return mo6956b().toString();
    }
}
