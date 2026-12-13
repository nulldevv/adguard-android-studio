package p188S7;

import p098J7.DeclarationDescriptor;
import p445p8.DeprecationInfo2;
import p445p8.DescriptorBasedDeprecationInfo;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.j, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils6 extends DescriptorBasedDeprecationInfo {

    /* JADX INFO: renamed from: e */
    public final DeclarationDescriptor f9502e;

    public utils6(DeclarationDescriptor target) {
        Intrinsics3.m34267g(target, "target");
        this.f9502e = target;
    }

    @Override // p445p8.DeprecationInfo
    /* JADX INFO: renamed from: d */
    public DeprecationInfo2 mo10970d() {
        return DeprecationInfo2.ERROR;
    }
}
