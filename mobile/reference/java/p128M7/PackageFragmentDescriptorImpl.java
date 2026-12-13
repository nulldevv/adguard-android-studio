package p128M7;

import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.z, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PackageFragmentDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PackageFragmentDescriptor {

    /* JADX INFO: renamed from: l */
    public final FqName f7057l;

    /* JADX INFO: renamed from: m */
    public final String f7058m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageFragmentDescriptorImpl(ModuleDescriptor module, FqName fqName) {
        super(module, Annotations3.f6132a.m7218b(), fqName.m29871h(), SourceElement.f5860a);
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(fqName, "fqName");
        this.f7057l = fqName;
        this.f7058m = "package " + fqName + " of " + module;
    }

    @Override // p098J7.PackageFragmentDescriptor
    /* JADX INFO: renamed from: d */
    public final FqName mo6879d() {
        return this.f7057l;
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f5860a;
        Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> visitor, D d10) {
        Intrinsics3.m34267g(visitor, "visitor");
        return visitor.mo6949i(this, d10);
    }

    @Override // p128M7.DeclarationDescriptorImpl
    public String toString() {
        return this.f7058m;
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public ModuleDescriptor mo1427b() {
        DeclarationDescriptor declarationDescriptorMo1427b = super.mo1427b();
        Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (ModuleDescriptor) declarationDescriptorMo1427b;
    }
}
