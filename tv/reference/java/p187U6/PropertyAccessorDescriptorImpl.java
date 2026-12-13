package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p080I7.TypeSubstitutor;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorWithSource;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.B, reason: use source file name */
/* JADX INFO: compiled from: PropertyAccessorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyAccessorDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PropertyAccessorDescriptor {

    /* JADX INFO: renamed from: l */
    public boolean f5626l;

    /* JADX INFO: renamed from: m */
    public final boolean f5627m;

    /* JADX INFO: renamed from: n */
    public final Modality f5628n;

    /* JADX INFO: renamed from: o */
    public final PropertyDescriptor2 f5629o;

    /* JADX INFO: renamed from: p */
    public final boolean f5630p;

    /* JADX INFO: renamed from: q */
    public final CallableMemberDescriptor.a f5631q;

    /* JADX INFO: renamed from: r */
    public DescriptorVisibility2 f5632r;

    /* JADX INFO: renamed from: s */
    public FunctionDescriptor f5633s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyAccessorDescriptorImpl(Modality modality, DescriptorVisibility2 descriptorVisibility2, PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Name2 name2, boolean z9, boolean z10, boolean z11, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(propertyDescriptor2.mo1806b(), annotations3, name2, sourceElement);
        if (modality == null) {
            m6595E(0);
        }
        if (descriptorVisibility2 == null) {
            m6595E(1);
        }
        if (propertyDescriptor2 == null) {
            m6595E(2);
        }
        if (annotations3 == null) {
            m6595E(3);
        }
        if (name2 == null) {
            m6595E(4);
        }
        if (sourceElement == null) {
            m6595E(5);
        }
        this.f5633s = null;
        this.f5628n = modality;
        this.f5632r = descriptorVisibility2;
        this.f5629o = propertyDescriptor2;
        this.f5626l = z9;
        this.f5627m = z10;
        this.f5630p = z11;
        this.f5631q = aVar;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6595E(int i9) {
        String str;
        int i10;
        switch (i9) {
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
        switch (i9) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i10 = 2;
                break;
            case 7:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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

    @Override // p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: A0 */
    public boolean mo5872A0() {
        return false;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return false;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return false;
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public PropertyAccessorDescriptor mo3397t0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: H0 */
    public abstract PropertyAccessorDescriptor mo3423a();

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return false;
    }

    /* JADX INFO: renamed from: I0 */
    public Collection<PropertyAccessorDescriptor> m6598I0(boolean z9) {
        ArrayList arrayList = new ArrayList(0);
        for (PropertyDescriptor2 propertyDescriptor2 : mo5781z0().mo3434e()) {
            DeclarationDescriptorWithSource getter = z9 ? propertyDescriptor2.getGetter() : propertyDescriptor2.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J0 */
    public void m6599J0(boolean z9) {
        this.f5626l = z9;
    }

    /* JADX INFO: renamed from: K0 */
    public void m6600K0(FunctionDescriptor functionDescriptor) {
        this.f5633s = functionDescriptor;
    }

    /* JADX INFO: renamed from: L0 */
    public void m6601L0(DescriptorVisibility2 descriptorVisibility2) {
        this.f5632r = descriptorVisibility2;
    }

    @Override // p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: M */
    public boolean mo1769M() {
        return false;
    }

    @Override // p160R6.PropertyAccessorDescriptor
    /* JADX INFO: renamed from: S */
    public boolean mo5780S() {
        return this.f5626l;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: W */
    public <V> V mo3394W(CallableDescriptor.a<V> aVar) {
        return null;
    }

    @Override // p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: a0 */
    public FunctionDescriptor mo5873a0() {
        return this.f5633s;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo3433b0() {
        return mo5781z0().mo3433b0();
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    public FunctionDescriptor mo1933c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6595E(7);
        }
        return this;
    }

    @Override // p160R6.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6595E(9);
        }
        return listEmptyList;
    }

    @Override // p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f5632r;
        if (descriptorVisibility2 == null) {
            m6595E(11);
        }
        return descriptorVisibility2;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: h0 */
    public ReceiverParameterDescriptor mo3436h0() {
        return mo5781z0().mo3436h0();
    }

    @Override // p160R6.MemberDescriptor
    public boolean isExternal() {
        return this.f5627m;
    }

    @Override // p160R6.FunctionDescriptor
    public boolean isInfix() {
        return false;
    }

    @Override // p160R6.FunctionDescriptor
    public boolean isInline() {
        return this.f5630p;
    }

    @Override // p160R6.FunctionDescriptor
    public boolean isOperator() {
        return false;
    }

    @Override // p160R6.FunctionDescriptor
    public boolean isSuspend() {
        return false;
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo3439j() {
        CallableMemberDescriptor.a aVar = this.f5631q;
        if (aVar == null) {
            m6595E(6);
        }
        return aVar;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        Modality modality = this.f5628n;
        if (modality == null) {
            m6595E(10);
        }
        return modality;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: m0 */
    public List<ReceiverParameterDescriptor> mo3441m0() {
        List<ReceiverParameterDescriptor> listMo3441m0 = mo5781z0().mo3441m0();
        if (listMo3441m0 == null) {
            m6595E(14);
        }
        return listMo3441m0;
    }

    @Override // p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: u0 */
    public boolean mo5874u0() {
        return false;
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: v0 */
    public void mo3398v0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            m6595E(16);
        }
    }

    @Override // p160R6.PropertyAccessorDescriptor
    /* JADX INFO: renamed from: z0 */
    public PropertyDescriptor2 mo5781z0() {
        PropertyDescriptor2 propertyDescriptor2 = this.f5629o;
        if (propertyDescriptor2 == null) {
            m6595E(13);
        }
        return propertyDescriptor2;
    }
}
