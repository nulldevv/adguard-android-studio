package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collections;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.DeclarationDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.VariableDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;

/* JADX INFO: renamed from: M7.M, reason: use source file name */
/* JADX INFO: compiled from: VariableDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VariableDescriptorImpl extends DeclarationDescriptorNonRootImpl implements VariableDescriptor {

    /* JADX INFO: renamed from: l */
    public KotlinType2 f6892l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariableDescriptorImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, KotlinType2 kotlinType2, SourceElement sourceElement) {
        super(declarationDescriptor, annotations3, name2, sourceElement);
        if (declarationDescriptor == null) {
            m7992G(0);
        }
        if (annotations3 == null) {
            m7992G(1);
        }
        if (name2 == null) {
            m7992G(2);
        }
        if (sourceElement == null) {
            m7992G(3);
        }
        this.f6892l = kotlinType2;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7992G(int i10) {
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
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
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

    /* JADX INFO: renamed from: G0 */
    public void m7993G0(KotlinType2 kotlinType2) {
        this.f6892l = kotlinType2;
    }

    /* JADX INFO: renamed from: Z */
    public ReceiverParameterDescriptor mo1439Z() {
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo1442e0() {
        return null;
    }

    public KotlinType2 getReturnType() {
        KotlinType2 type = getType();
        if (type == null) {
            m7992G(10);
        }
        return type;
    }

    @Override // p098J7.ValueDescriptor
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f6892l;
        if (kotlinType2 == null) {
            m7992G(4);
        }
        return kotlinType2;
    }

    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m7992G(8);
        }
        return listEmptyList;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo1444i() {
        List<ValueParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m7992G(6);
        }
        return listEmptyList;
    }
}
