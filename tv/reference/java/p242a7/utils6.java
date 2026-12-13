package p242a7;

import p160R6.DeclarationDescriptor;
import p487x7.DeprecationInfo2;
import p487x7.DescriptorBasedDeprecationInfo;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.j, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils6 extends DescriptorBasedDeprecationInfo {

    /* JADX INFO: renamed from: e */
    public final DeclarationDescriptor f7066e;

    public utils6(DeclarationDescriptor target) {
        Intrinsics.m19859f(target, "target");
        this.f7066e = target;
    }

    @Override // p487x7.DeprecationInfo
    /* JADX INFO: renamed from: e */
    public DeprecationInfo2 mo8841e() {
        return DeprecationInfo2.ERROR;
    }
}
