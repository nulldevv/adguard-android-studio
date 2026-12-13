package p098K7;

import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeSubstitutor;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FieldDescriptor;
import p160R6.Modality;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.PropertySetterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p187U6.PropertyDescriptorImpl;
import p386n6.Collections5;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.e, reason: use source file name */
/* JADX INFO: compiled from: ErrorPropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorPropertyDescriptor implements PropertyDescriptor2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PropertyDescriptorImpl f2790e;

    public ErrorPropertyDescriptor() {
        ErrorUtils errorUtils = ErrorUtils.f2803a;
        PropertyDescriptorImpl propertyDescriptorImplM6605L0 = PropertyDescriptorImpl.m6605L0(errorUtils.m3462h(), Annotations3.f5341b.m6144b(), Modality.OPEN, DescriptorVisibilities.f5126e, true, Name2.m23596m(ErrorEntity.ERROR_PROPERTY.getDebugText()), CallableMemberDescriptor.a.DECLARATION, SourceElement.f5097a, false, false, false, false, false, false);
        propertyDescriptorImplM6605L0.m6620Y0(errorUtils.m3465k(), Collections5.m22325m(), null, null, Collections5.m22325m());
        this.f2790e = propertyDescriptorImplM6605L0;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return this.f2790e.mo3430C();
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return this.f2790e.mo1786C0();
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return this.f2790e.mo1790I();
    }

    @Override // p160R6.VariableDescriptorWithAccessors
    /* JADX INFO: renamed from: L */
    public boolean mo3431L() {
        return this.f2790e.mo3431L();
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return (R) this.f2790e.mo3422N(declarationDescriptorVisitor, d9);
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: U */
    public AbstractC7384g<?> mo3432U() {
        return this.f2790e.mo3432U();
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: W */
    public <V> V mo3394W(CallableDescriptor.a<V> aVar) {
        return (V) this.f2790e.mo3394W(aVar);
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public PropertyDescriptor2 mo3423a() {
        return this.f2790e.mo3423a();
    }

    @Override // p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        return this.f2790e.mo1806b();
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo3433b0() {
        return this.f2790e.mo3433b0();
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    public PropertyDescriptor2 mo1933c(TypeSubstitutor substitutor) {
        Intrinsics.m19859f(substitutor, "substitutor");
        return this.f2790e.mo1933c(substitutor);
    }

    @Override // p160R6.PropertyDescriptor2, p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertyDescriptor2> mo3434e() {
        return this.f2790e.mo3434e();
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: f0 */
    public boolean mo3435f0() {
        return this.f2790e.mo3435f0();
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations = this.f2790e.getAnnotations();
        Intrinsics.m19858e(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // p160R6.PropertyDescriptor2
    public PropertyGetterDescriptor getGetter() {
        return this.f2790e.getGetter();
    }

    @Override // p160R6.Named2
    public Name2 getName() {
        return this.f2790e.getName();
    }

    @Override // p160R6.CallableDescriptor
    public KotlinType2 getReturnType() {
        return this.f2790e.getReturnType();
    }

    @Override // p160R6.PropertyDescriptor2
    public PropertySetterDescriptor getSetter() {
        return this.f2790e.getSetter();
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return this.f2790e.getSource();
    }

    @Override // p160R6.ValueDescriptor
    public KotlinType2 getType() {
        return this.f2790e.getType();
    }

    @Override // p160R6.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        return this.f2790e.getTypeParameters();
    }

    @Override // p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        return this.f2790e.getVisibility();
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: h0 */
    public ReceiverParameterDescriptor mo3436h0() {
        return this.f2790e.mo3436h0();
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo3437i() {
        return this.f2790e.mo3437i();
    }

    @Override // p160R6.PropertyDescriptor2
    /* JADX INFO: renamed from: i0 */
    public FieldDescriptor mo3438i0() {
        return this.f2790e.mo3438i0();
    }

    @Override // p160R6.VariableDescriptor
    public boolean isConst() {
        return this.f2790e.isConst();
    }

    @Override // p160R6.MemberDescriptor
    public boolean isExternal() {
        return this.f2790e.isExternal();
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo3439j() {
        return this.f2790e.mo3439j();
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        return this.f2790e.mo1813k();
    }

    @Override // p160R6.PropertyDescriptor2
    /* JADX INFO: renamed from: l0 */
    public FieldDescriptor mo3440l0() {
        return this.f2790e.mo3440l0();
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: m0 */
    public List<ReceiverParameterDescriptor> mo3441m0() {
        return this.f2790e.mo3441m0();
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: o0 */
    public boolean mo3442o0() {
        return this.f2790e.mo3442o0();
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: t0 */
    public CallableMemberDescriptor mo3397t0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        return this.f2790e.mo3397t0(declarationDescriptor, modality, descriptorVisibility2, aVar, z9);
    }

    @Override // p160R6.PropertyDescriptor2
    /* JADX INFO: renamed from: u */
    public List<PropertyAccessorDescriptor> mo3443u() {
        return this.f2790e.mo3443u();
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: v0 */
    public void mo3398v0(Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        Intrinsics.m19859f(overriddenDescriptors, "overriddenDescriptors");
        this.f2790e.mo3398v0(overriddenDescriptors);
    }
}
