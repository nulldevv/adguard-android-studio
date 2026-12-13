package p187U6;

import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.FunctionDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageViewDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.PropertySetterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.VariableDescriptor;

/* JADX INFO: renamed from: U6.l, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorVisitorEmptyBodies.java */
/* JADX INFO: loaded from: classes3.dex */
public class DeclarationDescriptorVisitorEmptyBodies<R, D> implements DeclarationDescriptorVisitor<R, D> {
    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: a */
    public R mo3795a(FunctionDescriptor functionDescriptor, D d9) {
        return m6730n(functionDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: b */
    public R mo5822b(PackageFragmentDescriptor packageFragmentDescriptor, D d9) {
        return m6730n(packageFragmentDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: c */
    public R mo5823c(PackageViewDescriptor packageViewDescriptor, D d9) {
        return m6730n(packageViewDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: d */
    public R mo5824d(TypeParameterDescriptor typeParameterDescriptor, D d9) {
        return m6730n(typeParameterDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: e */
    public R mo5825e(PropertyGetterDescriptor propertyGetterDescriptor, D d9) {
        return mo3795a(propertyGetterDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: f */
    public R mo3796f(PropertyDescriptor2 propertyDescriptor2, D d9) {
        return m6731o(propertyDescriptor2, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: g */
    public R mo5826g(ReceiverParameterDescriptor receiverParameterDescriptor, D d9) {
        return m6730n(receiverParameterDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: h */
    public R mo5827h(TypeAliasDescriptor typeAliasDescriptor, D d9) {
        return m6730n(typeAliasDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: i */
    public R mo3919i(ConstructorDescriptor constructorDescriptor, D d9) {
        return mo3795a(constructorDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: j */
    public R mo5828j(ClassDescriptor classDescriptor, D d9) {
        return m6730n(classDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: k */
    public R mo5829k(ValueParameterDescriptor valueParameterDescriptor, D d9) {
        return m6731o(valueParameterDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: l */
    public R mo5830l(ModuleDescriptor moduleDescriptor, D d9) {
        return m6730n(moduleDescriptor, d9);
    }

    @Override // p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: m */
    public R mo5831m(PropertySetterDescriptor propertySetterDescriptor, D d9) {
        return mo3795a(propertySetterDescriptor, d9);
    }

    /* JADX INFO: renamed from: n */
    public R m6730n(DeclarationDescriptor declarationDescriptor, D d9) {
        return null;
    }

    /* JADX INFO: renamed from: o */
    public R m6731o(VariableDescriptor variableDescriptor, D d9) {
        return m6730n(variableDescriptor, d9);
    }
}
