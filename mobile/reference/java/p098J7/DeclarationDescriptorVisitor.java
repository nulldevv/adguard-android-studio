package p098J7;

/* JADX INFO: renamed from: J7.o, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface DeclarationDescriptorVisitor<R, D> {
    /* JADX INFO: renamed from: a */
    R mo6943a(ClassDescriptor classDescriptor, D d10);

    /* JADX INFO: renamed from: b */
    R mo6944b(ModuleDescriptor moduleDescriptor, D d10);

    /* JADX INFO: renamed from: c */
    R mo2076c(ConstructorDescriptor constructorDescriptor, D d10);

    /* JADX INFO: renamed from: d */
    R mo6945d(TypeParameterDescriptor typeParameterDescriptor, D d10);

    /* JADX INFO: renamed from: e */
    R mo6946e(TypeAliasDescriptor typeAliasDescriptor, D d10);

    /* JADX INFO: renamed from: f */
    R mo6947f(ReceiverParameterDescriptor receiverParameterDescriptor, D d10);

    /* JADX INFO: renamed from: g */
    R mo6948g(PackageViewDescriptor packageViewDescriptor, D d10);

    /* JADX INFO: renamed from: h */
    R mo1951h(PropertyDescriptor2 propertyDescriptor2, D d10);

    /* JADX INFO: renamed from: i */
    R mo6949i(PackageFragmentDescriptor packageFragmentDescriptor, D d10);

    /* JADX INFO: renamed from: j */
    R mo6950j(ValueParameterDescriptor valueParameterDescriptor, D d10);

    /* JADX INFO: renamed from: k */
    R mo6951k(PropertySetterDescriptor propertySetterDescriptor, D d10);

    /* JADX INFO: renamed from: l */
    R mo1952l(FunctionDescriptor functionDescriptor, D d10);

    /* JADX INFO: renamed from: m */
    R mo6952m(PropertyGetterDescriptor propertyGetterDescriptor, D d10);
}
