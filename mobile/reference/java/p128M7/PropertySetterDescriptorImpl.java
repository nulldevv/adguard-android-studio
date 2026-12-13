package p128M7;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertySetterDescriptor;
import p098J7.SourceElement;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;
import p368i8.SpecialNames;
import p456q8.DescriptorUtils2;

/* JADX INFO: renamed from: M7.E, reason: use source file name */
/* JADX INFO: compiled from: PropertySetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class PropertySetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertySetterDescriptor {

    /* JADX INFO: renamed from: t */
    public ValueParameterDescriptor f6866t;

    /* JADX INFO: renamed from: u */
    public final PropertySetterDescriptor f6867u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PropertySetterDescriptorImpl(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, boolean z10, boolean z11, CallableMemberDescriptor.a aVar, PropertySetterDescriptor propertySetterDescriptor, SourceElement sourceElement) {
        PropertySetterDescriptor propertySetterDescriptor2;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        super(modality, descriptorVisibility2, propertyDescriptor2, annotations3, Name2.m29899m("<set-" + propertyDescriptor2.getName() + ">"), z9, z10, z11, aVar, sourceElement);
        if (propertyDescriptor2 == null) {
            m7950G(0);
        }
        if (annotations3 == null) {
            m7950G(1);
        }
        if (modality == null) {
            m7950G(2);
        }
        if (descriptorVisibility2 == null) {
            m7950G(3);
        }
        if (aVar == null) {
            m7950G(4);
        }
        if (sourceElement == null) {
            m7950G(5);
        }
        if (propertySetterDescriptor != null) {
            propertySetterDescriptorImpl = this;
            propertySetterDescriptor2 = propertySetterDescriptor;
        } else {
            propertySetterDescriptor2 = this;
            propertySetterDescriptorImpl = propertySetterDescriptor2;
        }
        propertySetterDescriptorImpl.f6867u = propertySetterDescriptor2;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7950G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: M0 */
    public static ValueParameterDescriptorImpl m7951M0(PropertySetterDescriptor propertySetterDescriptor, KotlinType2 kotlinType2, Annotations3 annotations3) {
        if (propertySetterDescriptor == null) {
            m7950G(7);
        }
        if (kotlinType2 == null) {
            m7950G(8);
        }
        if (annotations3 == null) {
            m7950G(9);
        }
        return new ValueParameterDescriptorImpl(propertySetterDescriptor, null, 0, annotations3, SpecialNames.f33787n, kotlinType2, false, false, false, null, SourceElement.f5860a);
    }

    @Override // p128M7.PropertyAccessorDescriptorImpl, p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public PropertySetterDescriptor mo7899H0() {
        PropertySetterDescriptor propertySetterDescriptor = this.f6867u;
        if (propertySetterDescriptor == null) {
            m7950G(13);
        }
        return propertySetterDescriptor;
    }

    /* JADX INFO: renamed from: O0 */
    public void m7953O0(ValueParameterDescriptor valueParameterDescriptor) {
        if (valueParameterDescriptor == null) {
            m7950G(6);
        }
        this.f6866t = valueParameterDescriptor;
    }

    @Override // p098J7.FunctionDescriptor, p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertySetterDescriptor> mo1441e() {
        Collection<PropertyAccessorDescriptor> collectionM7900I0 = super.m7900I0(false);
        if (collectionM7900I0 == null) {
            m7950G(10);
        }
        return collectionM7900I0;
    }

    @Override // p098J7.CallableDescriptor
    public KotlinType2 getReturnType() {
        KotlinType4 kotlinType4M3981Z = DescriptorUtils2.m37637j(this).m3981Z();
        if (kotlinType4M3981Z == null) {
            m7950G(12);
        }
        return kotlinType4M3981Z;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo1444i() {
        ValueParameterDescriptor valueParameterDescriptor = this.f6866t;
        if (valueParameterDescriptor == null) {
            throw new IllegalStateException();
        }
        List<ValueParameterDescriptor> listSingletonList = Collections.singletonList(valueParameterDescriptor);
        if (listSingletonList == null) {
            m7950G(11);
        }
        return listSingletonList;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo6951k(this, d10);
    }
}
