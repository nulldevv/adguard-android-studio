package p128M7;

import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.FunctionDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageViewDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.PropertySetterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.VariableDescriptor;

/* JADX INFO: renamed from: M7.l, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorVisitorEmptyBodies.java */
/* JADX INFO: loaded from: classes3.dex */
public class DeclarationDescriptorVisitorEmptyBodies<R, D> implements DeclarationDescriptorVisitor<R, D> {
    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: a */
    public R mo6943a(ClassDescriptor classDescriptor, D d10) {
        return m8036n(classDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: b */
    public R mo6944b(ModuleDescriptor moduleDescriptor, D d10) {
        return m8036n(moduleDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: c */
    public R mo2076c(ConstructorDescriptor constructorDescriptor, D d10) {
        return mo1952l(constructorDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: d */
    public R mo6945d(TypeParameterDescriptor typeParameterDescriptor, D d10) {
        return m8036n(typeParameterDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: e */
    public R mo6946e(TypeAliasDescriptor typeAliasDescriptor, D d10) {
        return m8036n(typeAliasDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: f */
    public R mo6947f(ReceiverParameterDescriptor receiverParameterDescriptor, D d10) {
        return m8036n(receiverParameterDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: g */
    public R mo6948g(PackageViewDescriptor packageViewDescriptor, D d10) {
        return m8036n(packageViewDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: h */
    public R mo1951h(PropertyDescriptor2 propertyDescriptor2, D d10) {
        return m8037o(propertyDescriptor2, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: i */
    public R mo6949i(PackageFragmentDescriptor packageFragmentDescriptor, D d10) {
        return m8036n(packageFragmentDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: j */
    public R mo6950j(ValueParameterDescriptor valueParameterDescriptor, D d10) {
        return m8037o(valueParameterDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: k */
    public R mo6951k(PropertySetterDescriptor propertySetterDescriptor, D d10) {
        return mo1952l(propertySetterDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: l */
    public R mo1952l(FunctionDescriptor functionDescriptor, D d10) {
        return m8036n(functionDescriptor, d10);
    }

    @Override // p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: m */
    public R mo6952m(PropertyGetterDescriptor propertyGetterDescriptor, D d10) {
        return mo1952l(propertyGetterDescriptor, d10);
    }

    /* JADX INFO: renamed from: n */
    public R m8036n(DeclarationDescriptor declarationDescriptor, D d10) {
        return null;
    }

    /* JADX INFO: renamed from: o */
    public R m8037o(VariableDescriptor variableDescriptor, D d10) {
        return m8036n(variableDescriptor, d10);
    }
}
