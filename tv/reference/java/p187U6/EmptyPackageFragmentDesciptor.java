package p187U6;

import p017B7.MemberScope3;
import p160R6.ModuleDescriptor;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.m, reason: use source file name */
/* JADX INFO: compiled from: EmptyPackageFragmentDesciptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class EmptyPackageFragmentDesciptor extends PackageFragmentDescriptorImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyPackageFragmentDesciptor(ModuleDescriptor module, FqName fqName) {
        super(module, fqName);
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(fqName, "fqName");
    }

    @Override // p160R6.PackageFragmentDescriptor
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public MemberScope3.b mo1327o() {
        return MemberScope3.b.f336b;
    }
}
