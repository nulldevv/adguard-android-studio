package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p009A8.KotlinType2;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.ParameterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;
import p368i8.SpecialNames;
import p500u8.TransientReceiver;

/* JADX INFO: renamed from: M7.c, reason: use source file name */
/* JADX INFO: compiled from: AbstractReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractReceiverParameterDescriptor extends DeclarationDescriptorImpl implements ReceiverParameterDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractReceiverParameterDescriptor(Annotations3 annotations3) {
        super(annotations3, SpecialNames.f33781h);
        if (annotations3 == null) {
            m8003G(0);
        }
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m8003G(int i10) {
        String str;
        int i11;
        switch (i10) {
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
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: E */
    public boolean mo1435E() {
        return false;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: Z */
    public ReceiverParameterDescriptor mo1439Z() {
        return null;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends CallableDescriptor> mo1441e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m8003G(8);
        }
        return setEmptySet;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo1442e0() {
        return null;
    }

    @Override // p098J7.CallableDescriptor
    public KotlinType2 getReturnType() {
        return getType();
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = SourceElement.f5860a;
        if (sourceElement == null) {
            m8003G(11);
        }
        return sourceElement;
    }

    @Override // p098J7.ValueDescriptor
    public KotlinType2 getType() {
        KotlinType2 type = getValue().getType();
        if (type == null) {
            m8003G(6);
        }
        return type;
    }

    @Override // p098J7.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8003G(5);
        }
        return listEmptyList;
    }

    @Override // p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5890f;
        if (descriptorVisibility2 == null) {
            m8003G(9);
        }
        return descriptorVisibility2;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo1444i() {
        List<ValueParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8003G(7);
        }
        return listEmptyList;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo6947f(this, d10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractReceiverParameterDescriptor(Annotations3 annotations3, Name2 name2) {
        super(annotations3, name2);
        if (annotations3 == null) {
            m8003G(1);
        }
        if (name2 == null) {
            m8003G(2);
        }
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    public ReceiverParameterDescriptor mo1395c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m8003G(3);
        }
        if (typeSubstitutor.m546k()) {
            return this;
        }
        KotlinType2 kotlinType2M549p = mo1427b() instanceof ClassDescriptor ? typeSubstitutor.m549p(getType(), Variance.OUT_VARIANCE) : typeSubstitutor.m549p(getType(), Variance.INVARIANT);
        if (kotlinType2M549p == null) {
            return null;
        }
        return kotlinType2M549p == getType() ? this : new ReceiverParameterDescriptorImpl(mo1427b(), new TransientReceiver(kotlinType2M549p), getAnnotations());
    }

    @Override // p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public ParameterDescriptor mo1426a() {
        return this;
    }
}
