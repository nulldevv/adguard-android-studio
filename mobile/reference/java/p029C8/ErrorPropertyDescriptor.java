package p029C8;

import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeSubstitutor;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FieldDescriptor;
import p098J7.Modality;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.PropertySetterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p128M7.PropertyDescriptorImpl;
import p334f7.Collections4;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C8.e, reason: use source file name */
/* JADX INFO: compiled from: ErrorPropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorPropertyDescriptor implements PropertyDescriptor2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PropertyDescriptorImpl f877e;

    public ErrorPropertyDescriptor() {
        ErrorUtils errorUtils = ErrorUtils.f890a;
        PropertyDescriptorImpl propertyDescriptorImplM7906L0 = PropertyDescriptorImpl.m7906L0(errorUtils.m1477h(), Annotations3.f6132a.m7218b(), Modality.OPEN, DescriptorVisibilities.f5889e, true, Name2.m29899m(ErrorEntity.ERROR_PROPERTY.getDebugText()), CallableMemberDescriptor.a.DECLARATION, SourceElement.f5860a, false, false, false, false, false, false);
        propertyDescriptorImplM7906L0.m7922Y0(errorUtils.m1480k(), Collections4.m28624m(), null, null, Collections4.m28624m());
        this.f877e = propertyDescriptorImplM7906L0;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public CallableMemberDescriptor mo1397H0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        return this.f877e.mo1397H0(declarationDescriptor, modality, descriptorVisibility2, aVar, z9);
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: E */
    public boolean mo1435E() {
        return this.f877e.mo1435E();
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return this.f877e.mo1436J();
    }

    @Override // p098J7.VariableDescriptorWithAccessors
    /* JADX INFO: renamed from: L */
    public boolean mo1437L() {
        return this.f877e.mo1437L();
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: T */
    public AbstractC9874g<?> mo1438T() {
        return this.f877e.mo1438T();
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: Z */
    public ReceiverParameterDescriptor mo1439Z() {
        return this.f877e.mo1439Z();
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public PropertyDescriptor2 mo7899H0() {
        return this.f877e.mo7899H0();
    }

    @Override // p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        return this.f877e.mo1427b();
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    public PropertyDescriptor2 mo1395c(TypeSubstitutor substitutor) {
        Intrinsics3.m34267g(substitutor, "substitutor");
        return this.f877e.mo1395c(substitutor);
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: c0 */
    public boolean mo1440c0() {
        return this.f877e.mo1440c0();
    }

    @Override // p098J7.PropertyDescriptor2, p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertyDescriptor2> mo1441e() {
        return this.f877e.mo1441e();
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo1442e0() {
        return this.f877e.mo1442e0();
    }

    @Override // p098J7.PropertyDescriptor2
    /* JADX INFO: renamed from: f0 */
    public FieldDescriptor mo1443f0() {
        return this.f877e.mo1443f0();
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations = this.f877e.getAnnotations();
        Intrinsics3.m34266f(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // p098J7.PropertyDescriptor2
    public PropertyGetterDescriptor getGetter() {
        return this.f877e.getGetter();
    }

    @Override // p098J7.Named2
    public Name2 getName() {
        return this.f877e.getName();
    }

    @Override // p098J7.CallableDescriptor
    public KotlinType2 getReturnType() {
        return this.f877e.getReturnType();
    }

    @Override // p098J7.PropertyDescriptor2
    public PropertySetterDescriptor getSetter() {
        return this.f877e.getSetter();
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return this.f877e.getSource();
    }

    @Override // p098J7.ValueDescriptor
    public KotlinType2 getType() {
        return this.f877e.getType();
    }

    @Override // p098J7.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        return this.f877e.getTypeParameters();
    }

    @Override // p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        return this.f877e.getVisibility();
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo1444i() {
        return this.f877e.mo1444i();
    }

    @Override // p098J7.PropertyDescriptor2
    /* JADX INFO: renamed from: i0 */
    public FieldDescriptor mo1445i0() {
        return this.f877e.mo1445i0();
    }

    @Override // p098J7.VariableDescriptor
    public boolean isConst() {
        return this.f877e.isConst();
    }

    @Override // p098J7.MemberDescriptor
    public boolean isExternal() {
        return this.f877e.isExternal();
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo1446j() {
        return this.f877e.mo1446j();
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: j0 */
    public List<ReceiverParameterDescriptor> mo1447j0() {
        return this.f877e.mo1447j0();
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        return this.f877e.mo1448k();
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: k0 */
    public boolean mo1449k0() {
        return this.f877e.mo1449k0();
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return (R) this.f877e.mo1432p0(declarationDescriptorVisitor, d10);
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: r0 */
    public void mo1400r0(Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        Intrinsics3.m34267g(overriddenDescriptors, "overriddenDescriptors");
        this.f877e.mo1400r0(overriddenDescriptors);
    }

    @Override // p098J7.PropertyDescriptor2
    /* JADX INFO: renamed from: u */
    public List<PropertyAccessorDescriptor> mo1450u() {
        return this.f877e.mo1450u();
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: v */
    public <V> V mo1402v(CallableDescriptor.a<V> aVar) {
        return (V) this.f877e.mo1402v(aVar);
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return this.f877e.mo1451y0();
    }
}
