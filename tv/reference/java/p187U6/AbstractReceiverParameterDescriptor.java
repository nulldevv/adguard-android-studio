package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p026C7.TransientReceiver;
import p080I7.KotlinType2;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.ParameterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;
import p417q7.SpecialNames;

/* JADX INFO: renamed from: U6.c, reason: use source file name */
/* JADX INFO: compiled from: AbstractReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractReceiverParameterDescriptor extends DeclarationDescriptorImpl implements ReceiverParameterDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractReceiverParameterDescriptor(Annotations3 annotations3) {
        super(annotations3, SpecialNames.f19919h);
        if (annotations3 == null) {
            m6699E(0);
        }
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6699E(int i9) {
        String str;
        int i10;
        switch (i9) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i9) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 2:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i9) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i9) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i9) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return false;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo5826g(this, d9);
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo3433b0() {
        return null;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends CallableDescriptor> mo3434e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m6699E(8);
        }
        return setEmptySet;
    }

    @Override // p160R6.CallableDescriptor
    public KotlinType2 getReturnType() {
        return getType();
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = SourceElement.f5097a;
        if (sourceElement == null) {
            m6699E(11);
        }
        return sourceElement;
    }

    @Override // p160R6.ValueDescriptor
    public KotlinType2 getType() {
        KotlinType2 type = getValue().getType();
        if (type == null) {
            m6699E(6);
        }
        return type;
    }

    @Override // p160R6.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6699E(5);
        }
        return listEmptyList;
    }

    @Override // p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5127f;
        if (descriptorVisibility2 == null) {
            m6699E(9);
        }
        return descriptorVisibility2;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: h0 */
    public ReceiverParameterDescriptor mo3436h0() {
        return null;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo3437i() {
        List<ValueParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6699E(7);
        }
        return listEmptyList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractReceiverParameterDescriptor(Annotations3 annotations3, Name2 name2) {
        super(annotations3, name2);
        if (annotations3 == null) {
            m6699E(1);
        }
        if (name2 == null) {
            m6699E(2);
        }
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    public ReceiverParameterDescriptor mo1933c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6699E(3);
        }
        if (typeSubstitutor.m2773k()) {
            return this;
        }
        KotlinType2 kotlinType2M2776p = mo1806b() instanceof ClassDescriptor ? typeSubstitutor.m2776p(getType(), Variance.OUT_VARIANCE) : typeSubstitutor.m2776p(getType(), Variance.INVARIANT);
        if (kotlinType2M2776p == null) {
            return null;
        }
        return kotlinType2M2776p == getType() ? this : new ReceiverParameterDescriptorImpl(mo1806b(), new TransientReceiver(kotlinType2M2776p), getAnnotations());
    }

    @Override // p187U6.DeclarationDescriptorImpl, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public ParameterDescriptor mo3423a() {
        return this;
    }
}
