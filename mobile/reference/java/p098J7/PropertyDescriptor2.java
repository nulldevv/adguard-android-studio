package p098J7;

import java.util.Collection;
import java.util.List;
import p009A8.TypeSubstitutor;

/* JADX INFO: renamed from: J7.V, reason: use source file name */
/* JADX INFO: compiled from: PropertyDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface PropertyDescriptor2 extends CallableMemberDescriptor, VariableDescriptorWithAccessors {
    @Override // p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    PropertyDescriptor2 mo1426a();

    /* JADX INFO: renamed from: c */
    PropertyDescriptor2 mo1395c(TypeSubstitutor typeSubstitutor);

    @Override // p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<? extends PropertyDescriptor2> mo1441e();

    /* JADX INFO: renamed from: f0 */
    FieldDescriptor mo1443f0();

    PropertyGetterDescriptor getGetter();

    PropertySetterDescriptor getSetter();

    /* JADX INFO: renamed from: i0 */
    FieldDescriptor mo1445i0();

    /* JADX INFO: renamed from: u */
    List<PropertyAccessorDescriptor> mo1450u();
}
