package p160R6;

/* JADX INFO: renamed from: R6.o, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface DeclarationDescriptorVisitor<R, D> {
    /* JADX INFO: renamed from: a */
    R mo3795a(FunctionDescriptor functionDescriptor, D d9);

    /* JADX INFO: renamed from: b */
    R mo5822b(PackageFragmentDescriptor packageFragmentDescriptor, D d9);

    /* JADX INFO: renamed from: c */
    R mo5823c(PackageViewDescriptor packageViewDescriptor, D d9);

    /* JADX INFO: renamed from: d */
    R mo5824d(TypeParameterDescriptor typeParameterDescriptor, D d9);

    /* JADX INFO: renamed from: e */
    R mo5825e(PropertyGetterDescriptor propertyGetterDescriptor, D d9);

    /* JADX INFO: renamed from: f */
    R mo3796f(PropertyDescriptor2 propertyDescriptor2, D d9);

    /* JADX INFO: renamed from: g */
    R mo5826g(ReceiverParameterDescriptor receiverParameterDescriptor, D d9);

    /* JADX INFO: renamed from: h */
    R mo5827h(TypeAliasDescriptor typeAliasDescriptor, D d9);

    /* JADX INFO: renamed from: i */
    R mo3919i(ConstructorDescriptor constructorDescriptor, D d9);

    /* JADX INFO: renamed from: j */
    R mo5828j(ClassDescriptor classDescriptor, D d9);

    /* JADX INFO: renamed from: k */
    R mo5829k(ValueParameterDescriptor valueParameterDescriptor, D d9);

    /* JADX INFO: renamed from: l */
    R mo5830l(ModuleDescriptor moduleDescriptor, D d9);

    /* JADX INFO: renamed from: m */
    R mo5831m(PropertySetterDescriptor propertySetterDescriptor, D d9);
}
