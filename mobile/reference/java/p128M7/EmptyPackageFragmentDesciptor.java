package p128M7;

import p098J7.ModuleDescriptor;
import p368i8.FqName;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.m, reason: use source file name */
/* JADX INFO: compiled from: EmptyPackageFragmentDesciptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class EmptyPackageFragmentDesciptor extends PackageFragmentDescriptorImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyPackageFragmentDesciptor(ModuleDescriptor module, FqName fqName) {
        super(module, fqName);
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(fqName, "fqName");
    }

    @Override // p098J7.PackageFragmentDescriptor
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public MemberScope3.b mo6451p() {
        return MemberScope3.b.f40053b;
    }
}
