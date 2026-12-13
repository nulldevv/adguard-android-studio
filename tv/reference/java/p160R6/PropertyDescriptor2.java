package p160R6;

import java.util.Collection;
import java.util.List;
import p080I7.TypeSubstitutor;

/* JADX INFO: renamed from: R6.V, reason: use source file name */
/* JADX INFO: compiled from: PropertyDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface PropertyDescriptor2 extends CallableMemberDescriptor, VariableDescriptorWithAccessors {
    @Override // p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    PropertyDescriptor2 mo3423a();

    /* JADX INFO: renamed from: c */
    PropertyDescriptor2 mo1933c(TypeSubstitutor typeSubstitutor);

    @Override // p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<? extends PropertyDescriptor2> mo3434e();

    PropertyGetterDescriptor getGetter();

    PropertySetterDescriptor getSetter();

    /* JADX INFO: renamed from: i0 */
    FieldDescriptor mo3438i0();

    /* JADX INFO: renamed from: l0 */
    FieldDescriptor mo3440l0();

    /* JADX INFO: renamed from: u */
    List<PropertyAccessorDescriptor> mo3443u();
}
