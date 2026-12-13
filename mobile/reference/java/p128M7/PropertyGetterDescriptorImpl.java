package p128M7;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.SourceElement;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;

/* JADX INFO: renamed from: M7.D, reason: use source file name */
/* JADX INFO: compiled from: PropertyGetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class PropertyGetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertyGetterDescriptor {

    /* JADX INFO: renamed from: t */
    public KotlinType2 f6864t;

    /* JADX INFO: renamed from: u */
    public final PropertyGetterDescriptor f6865u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PropertyGetterDescriptorImpl(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, boolean z10, boolean z11, CallableMemberDescriptor.a aVar, PropertyGetterDescriptor propertyGetterDescriptor, SourceElement sourceElement) {
        PropertyGetterDescriptor propertyGetterDescriptor2;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        super(modality, descriptorVisibility2, propertyDescriptor2, annotations3, Name2.m29899m("<get-" + propertyDescriptor2.getName() + ">"), z9, z10, z11, aVar, sourceElement);
        if (propertyDescriptor2 == null) {
            m7947G(0);
        }
        if (annotations3 == null) {
            m7947G(1);
        }
        if (modality == null) {
            m7947G(2);
        }
        if (descriptorVisibility2 == null) {
            m7947G(3);
        }
        if (aVar == null) {
            m7947G(4);
        }
        if (sourceElement == null) {
            m7947G(5);
        }
        if (propertyGetterDescriptor != null) {
            propertyGetterDescriptorImpl = this;
            propertyGetterDescriptor2 = propertyGetterDescriptor;
        } else {
            propertyGetterDescriptor2 = this;
            propertyGetterDescriptorImpl = propertyGetterDescriptor2;
        }
        propertyGetterDescriptorImpl.f6865u = propertyGetterDescriptor2;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7947G(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p128M7.PropertyAccessorDescriptorImpl, p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public PropertyGetterDescriptor mo1426a() {
        PropertyGetterDescriptor propertyGetterDescriptor = this.f6865u;
        if (propertyGetterDescriptor == null) {
            m7947G(8);
        }
        return propertyGetterDescriptor;
    }

    /* JADX INFO: renamed from: N0 */
    public void m7949N0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            kotlinType2 = mo6897v0().getType();
        }
        this.f6864t = kotlinType2;
    }

    @Override // p098J7.FunctionDescriptor, p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertyGetterDescriptor> mo1441e() {
        Collection<PropertyAccessorDescriptor> collectionM7900I0 = super.m7900I0(true);
        if (collectionM7900I0 == null) {
            m7947G(6);
        }
        return collectionM7900I0;
    }

    @Override // p098J7.CallableDescriptor
    public KotlinType2 getReturnType() {
        return this.f6864t;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo1444i() {
        List<ValueParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m7947G(7);
        }
        return listEmptyList;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo6952m(this, d10);
    }
}
