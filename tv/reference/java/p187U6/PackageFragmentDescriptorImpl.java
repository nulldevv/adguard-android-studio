package p187U6;

import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.z, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PackageFragmentDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PackageFragmentDescriptor {

    /* JADX INFO: renamed from: l */
    public final FqName f5860l;

    /* JADX INFO: renamed from: m */
    public final String f5861m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageFragmentDescriptorImpl(ModuleDescriptor module, FqName fqName) {
        super(module, Annotations3.f5341b.m6144b(), fqName.m23568h(), SourceElement.f5097a);
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(fqName, "fqName");
        this.f5860l = fqName;
        this.f5861m = "package " + fqName + " of " + module;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> visitor, D d9) {
        Intrinsics.m19859f(visitor, "visitor");
        return visitor.mo5822b(this, d9);
    }

    @Override // p160R6.PackageFragmentDescriptor
    /* JADX INFO: renamed from: d */
    public final FqName mo5767d() {
        return this.f5860l;
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl, p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f5097a;
        Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p187U6.DeclarationDescriptorImpl
    public String toString() {
        return this.f5861m;
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public ModuleDescriptor mo1806b() {
        DeclarationDescriptor declarationDescriptorMo1806b = super.mo1806b();
        Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (ModuleDescriptor) declarationDescriptorMo1806b;
    }
}
