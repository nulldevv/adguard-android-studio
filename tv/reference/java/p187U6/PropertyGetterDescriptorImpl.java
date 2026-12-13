package p187U6;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p080I7.KotlinType2;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.SourceElement;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.D, reason: use source file name */
/* JADX INFO: compiled from: PropertyGetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class PropertyGetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertyGetterDescriptor {

    /* JADX INFO: renamed from: t */
    public KotlinType2 f5667t;

    /* JADX INFO: renamed from: u */
    public final PropertyGetterDescriptor f5668u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PropertyGetterDescriptorImpl(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, boolean z10, boolean z11, CallableMemberDescriptor.a aVar, PropertyGetterDescriptor propertyGetterDescriptor, SourceElement sourceElement) {
        PropertyGetterDescriptor propertyGetterDescriptor2;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        super(modality, descriptorVisibility2, propertyDescriptor2, annotations3, Name2.m23596m("<get-" + propertyDescriptor2.getName() + ">"), z9, z10, z11, aVar, sourceElement);
        if (propertyDescriptor2 == null) {
            m6645E(0);
        }
        if (annotations3 == null) {
            m6645E(1);
        }
        if (modality == null) {
            m6645E(2);
        }
        if (descriptorVisibility2 == null) {
            m6645E(3);
        }
        if (aVar == null) {
            m6645E(4);
        }
        if (sourceElement == null) {
            m6645E(5);
        }
        if (propertyGetterDescriptor != null) {
            propertyGetterDescriptorImpl = this;
            propertyGetterDescriptor2 = propertyGetterDescriptor;
        } else {
            propertyGetterDescriptor2 = this;
            propertyGetterDescriptorImpl = propertyGetterDescriptor2;
        }
        propertyGetterDescriptorImpl.f5668u = propertyGetterDescriptor2;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6645E(int i9) {
        String str = (i9 == 6 || i9 == 7 || i9 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 6 || i9 == 7 || i9 == 8) ? 2 : 3];
        switch (i9) {
            case 1:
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
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i9 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i9 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i9 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i9 != 6 && i9 != 7 && i9 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 6 && i9 != 7 && i9 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p187U6.PropertyAccessorDescriptorImpl, p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public PropertyGetterDescriptor mo3423a() {
        PropertyGetterDescriptor propertyGetterDescriptor = this.f5668u;
        if (propertyGetterDescriptor == null) {
            m6645E(8);
        }
        return propertyGetterDescriptor;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo5825e(this, d9);
    }

    /* JADX INFO: renamed from: N0 */
    public void m6647N0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            kotlinType2 = mo5781z0().getType();
        }
        this.f5667t = kotlinType2;
    }

    @Override // p160R6.FunctionDescriptor, p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertyGetterDescriptor> mo3434e() {
        Collection<PropertyAccessorDescriptor> collectionM6598I0 = super.m6598I0(true);
        if (collectionM6598I0 == null) {
            m6645E(6);
        }
        return collectionM6598I0;
    }

    @Override // p160R6.CallableDescriptor
    public KotlinType2 getReturnType() {
        return this.f5667t;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo3437i() {
        List<ValueParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6645E(7);
        }
        return listEmptyList;
    }
}
