package p187U6;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertySetterDescriptor;
import p160R6.SourceElement;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;
import p417q7.SpecialNames;
import p497y7.DescriptorUtils2;

/* JADX INFO: renamed from: U6.E, reason: use source file name */
/* JADX INFO: compiled from: PropertySetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class PropertySetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertySetterDescriptor {

    /* JADX INFO: renamed from: t */
    public ValueParameterDescriptor f5669t;

    /* JADX INFO: renamed from: u */
    public final PropertySetterDescriptor f5670u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PropertySetterDescriptorImpl(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, boolean z10, boolean z11, CallableMemberDescriptor.a aVar, PropertySetterDescriptor propertySetterDescriptor, SourceElement sourceElement) {
        PropertySetterDescriptor propertySetterDescriptor2;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        super(modality, descriptorVisibility2, propertyDescriptor2, annotations3, Name2.m23596m("<set-" + propertyDescriptor2.getName() + ">"), z9, z10, z11, aVar, sourceElement);
        if (propertyDescriptor2 == null) {
            m6648E(0);
        }
        if (annotations3 == null) {
            m6648E(1);
        }
        if (modality == null) {
            m6648E(2);
        }
        if (descriptorVisibility2 == null) {
            m6648E(3);
        }
        if (aVar == null) {
            m6648E(4);
        }
        if (sourceElement == null) {
            m6648E(5);
        }
        if (propertySetterDescriptor != null) {
            propertySetterDescriptorImpl = this;
            propertySetterDescriptor2 = propertySetterDescriptor;
        } else {
            propertySetterDescriptor2 = this;
            propertySetterDescriptorImpl = propertySetterDescriptor2;
        }
        propertySetterDescriptorImpl.f5670u = propertySetterDescriptor2;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6648E(int i9) {
        String str;
        int i10;
        switch (i9) {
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
        switch (i9) {
            case 10:
            case 11:
            case 12:
            case 13:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
    public static ValueParameterDescriptorImpl m6649M0(PropertySetterDescriptor propertySetterDescriptor, KotlinType2 kotlinType2, Annotations3 annotations3) {
        if (propertySetterDescriptor == null) {
            m6648E(7);
        }
        if (kotlinType2 == null) {
            m6648E(8);
        }
        if (annotations3 == null) {
            m6648E(9);
        }
        return new ValueParameterDescriptorImpl(propertySetterDescriptor, null, 0, annotations3, SpecialNames.f19925n, kotlinType2, false, false, false, null, SourceElement.f5097a);
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo5831m(this, d9);
    }

    @Override // p187U6.PropertyAccessorDescriptorImpl, p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public PropertySetterDescriptor mo3423a() {
        PropertySetterDescriptor propertySetterDescriptor = this.f5670u;
        if (propertySetterDescriptor == null) {
            m6648E(13);
        }
        return propertySetterDescriptor;
    }

    /* JADX INFO: renamed from: O0 */
    public void m6651O0(ValueParameterDescriptor valueParameterDescriptor) {
        if (valueParameterDescriptor == null) {
            m6648E(6);
        }
        this.f5669t = valueParameterDescriptor;
    }

    @Override // p160R6.FunctionDescriptor, p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertySetterDescriptor> mo3434e() {
        Collection<PropertyAccessorDescriptor> collectionM6598I0 = super.m6598I0(false);
        if (collectionM6598I0 == null) {
            m6648E(10);
        }
        return collectionM6598I0;
    }

    @Override // p160R6.CallableDescriptor
    public KotlinType2 getReturnType() {
        KotlinType4 kotlinType4M4922Z = DescriptorUtils2.m26262j(this).m4922Z();
        if (kotlinType4M4922Z == null) {
            m6648E(12);
        }
        return kotlinType4M4922Z;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo3437i() {
        ValueParameterDescriptor valueParameterDescriptor = this.f5669t;
        if (valueParameterDescriptor == null) {
            throw new IllegalStateException();
        }
        List<ValueParameterDescriptor> listSingletonList = Collections.singletonList(valueParameterDescriptor);
        if (listSingletonList == null) {
            m6648E(11);
        }
        return listSingletonList;
    }
}
