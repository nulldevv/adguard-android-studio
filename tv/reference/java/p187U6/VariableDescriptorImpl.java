package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collections;
import java.util.List;
import p080I7.KotlinType2;
import p160R6.DeclarationDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.VariableDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.M, reason: use source file name */
/* JADX INFO: compiled from: VariableDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VariableDescriptorImpl extends DeclarationDescriptorNonRootImpl implements VariableDescriptor {

    /* JADX INFO: renamed from: l */
    public KotlinType2 f5695l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariableDescriptorImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, KotlinType2 kotlinType2, SourceElement sourceElement) {
        super(declarationDescriptor, annotations3, name2, sourceElement);
        if (declarationDescriptor == null) {
            m6688E(0);
        }
        if (annotations3 == null) {
            m6688E(1);
        }
        if (name2 == null) {
            m6688E(2);
        }
        if (sourceElement == null) {
            m6688E(3);
        }
        this.f5695l = kotlinType2;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6688E(int i9) {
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
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return false;
    }

    /* JADX INFO: renamed from: G0 */
    public void m6689G0(KotlinType2 kotlinType2) {
        this.f5695l = kotlinType2;
    }

    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo3433b0() {
        return null;
    }

    public KotlinType2 getReturnType() {
        KotlinType2 type = getType();
        if (type == null) {
            m6688E(10);
        }
        return type;
    }

    @Override // p160R6.ValueDescriptor
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f5695l;
        if (kotlinType2 == null) {
            m6688E(4);
        }
        return kotlinType2;
    }

    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6688E(8);
        }
        return listEmptyList;
    }

    /* JADX INFO: renamed from: h0 */
    public ReceiverParameterDescriptor mo3436h0() {
        return null;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo3437i() {
        List<ValueParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6688E(6);
        }
        return listEmptyList;
    }
}
