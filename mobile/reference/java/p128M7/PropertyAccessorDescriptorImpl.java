package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p009A8.TypeSubstitutor;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.Substitutable;
import p098J7.TypeParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;

/* JADX INFO: renamed from: M7.B, reason: use source file name */
/* JADX INFO: compiled from: PropertyAccessorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyAccessorDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PropertyAccessorDescriptor {

    /* JADX INFO: renamed from: l */
    public boolean f6823l;

    /* JADX INFO: renamed from: m */
    public final boolean f6824m;

    /* JADX INFO: renamed from: n */
    public final Modality f6825n;

    /* JADX INFO: renamed from: o */
    public final PropertyDescriptor2 f6826o;

    /* JADX INFO: renamed from: p */
    public final boolean f6827p;

    /* JADX INFO: renamed from: q */
    public final CallableMemberDescriptor.a f6828q;

    /* JADX INFO: renamed from: r */
    public DescriptorVisibility2 f6829r;

    /* JADX INFO: renamed from: s */
    public FunctionDescriptor f6830s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyAccessorDescriptorImpl(Modality modality, DescriptorVisibility2 descriptorVisibility2, PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Name2 name2, boolean z9, boolean z10, boolean z11, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(propertyDescriptor2.mo1427b(), annotations3, name2, sourceElement);
        if (modality == null) {
            m7896G(0);
        }
        if (descriptorVisibility2 == null) {
            m7896G(1);
        }
        if (propertyDescriptor2 == null) {
            m7896G(2);
        }
        if (annotations3 == null) {
            m7896G(3);
        }
        if (name2 == null) {
            m7896G(4);
        }
        if (sourceElement == null) {
            m7896G(5);
        }
        this.f6830s = null;
        this.f6825n = modality;
        this.f6829r = descriptorVisibility2;
        this.f6826o = propertyDescriptor2;
        this.f6823l = z9;
        this.f6824m = z10;
        this.f6827p = z11;
        this.f6828q = aVar;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7896G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: E */
    public boolean mo1435E() {
        return false;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public PropertyAccessorDescriptor mo1397H0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract PropertyAccessorDescriptor mo1426a();

    /* JADX INFO: renamed from: I0 */
    public Collection<PropertyAccessorDescriptor> m7900I0(boolean z9) {
        ArrayList arrayList = new ArrayList(0);
        for (PropertyDescriptor2 propertyDescriptor2 : mo6897v0().mo1441e()) {
            Substitutable getter = z9 ? propertyDescriptor2.getGetter() : propertyDescriptor2.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return false;
    }

    /* JADX INFO: renamed from: J0 */
    public void m7901J0(boolean z9) {
        this.f6823l = z9;
    }

    /* JADX INFO: renamed from: K0 */
    public void m7902K0(FunctionDescriptor functionDescriptor) {
        this.f6830s = functionDescriptor;
    }

    /* JADX INFO: renamed from: L0 */
    public void m7903L0(DescriptorVisibility2 descriptorVisibility2) {
        this.f6829r = descriptorVisibility2;
    }

    @Override // p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: M */
    public boolean mo4447M() {
        return false;
    }

    @Override // p098J7.PropertyAccessorDescriptor
    /* JADX INFO: renamed from: R */
    public boolean mo6896R() {
        return this.f6823l;
    }

    @Override // p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: Y */
    public FunctionDescriptor mo6993Y() {
        return this.f6830s;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: Z */
    public ReceiverParameterDescriptor mo1439Z() {
        return mo6897v0().mo1439Z();
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    public FunctionDescriptor mo1395c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m7896G(7);
        }
        return this;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo1442e0() {
        return mo6897v0().mo1442e0();
    }

    @Override // p098J7.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m7896G(9);
        }
        return listEmptyList;
    }

    @Override // p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f6829r;
        if (descriptorVisibility2 == null) {
            m7896G(11);
        }
        return descriptorVisibility2;
    }

    @Override // p098J7.MemberDescriptor
    public boolean isExternal() {
        return this.f6824m;
    }

    @Override // p098J7.FunctionDescriptor
    public boolean isInfix() {
        return false;
    }

    @Override // p098J7.FunctionDescriptor
    public boolean isInline() {
        return this.f6827p;
    }

    @Override // p098J7.FunctionDescriptor
    public boolean isOperator() {
        return false;
    }

    @Override // p098J7.FunctionDescriptor
    public boolean isSuspend() {
        return false;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo1446j() {
        CallableMemberDescriptor.a aVar = this.f6828q;
        if (aVar == null) {
            m7896G(6);
        }
        return aVar;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: j0 */
    public List<ReceiverParameterDescriptor> mo1447j0() {
        List<ReceiverParameterDescriptor> listMo1447j0 = mo6897v0().mo1447j0();
        if (listMo1447j0 == null) {
            m7896G(14);
        }
        return listMo1447j0;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        Modality modality = this.f6825n;
        if (modality == null) {
            m7896G(10);
        }
        return modality;
    }

    @Override // p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo6994q0() {
        return false;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: r0 */
    public void mo1400r0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            m7896G(16);
        }
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: v */
    public <V> V mo1402v(CallableDescriptor.a<V> aVar) {
        return null;
    }

    @Override // p098J7.PropertyAccessorDescriptor
    /* JADX INFO: renamed from: v0 */
    public PropertyDescriptor2 mo6897v0() {
        PropertyDescriptor2 propertyDescriptor2 = this.f6826o;
        if (propertyDescriptor2 == null) {
            m7896G(13);
        }
        return propertyDescriptor2;
    }

    @Override // p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: w0 */
    public boolean mo6995w0() {
        return false;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return false;
    }
}
