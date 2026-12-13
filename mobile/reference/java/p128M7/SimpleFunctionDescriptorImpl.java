package p128M7;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.joran.action.Action;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;

/* JADX INFO: renamed from: M7.G, reason: use source file name */
/* JADX INFO: compiled from: SimpleFunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class SimpleFunctionDescriptorImpl extends FunctionDescriptorImpl implements SimpleFunctionDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleFunctionDescriptorImpl(DeclarationDescriptor declarationDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, sourceElement);
        if (declarationDescriptor == null) {
            m7955G(0);
        }
        if (annotations3 == null) {
            m7955G(1);
        }
        if (name2 == null) {
            m7955G(2);
        }
        if (aVar == null) {
            m7955G(3);
        }
        if (sourceElement == null) {
            m7955G(4);
        }
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7955G(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: i1 */
    public static SimpleFunctionDescriptorImpl m7956i1(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m7955G(5);
        }
        if (annotations3 == null) {
            m7955G(6);
        }
        if (name2 == null) {
            m7955G(7);
        }
        if (aVar == null) {
            m7955G(8);
        }
        if (sourceElement == null) {
            m7955G(9);
        }
        return new SimpleFunctionDescriptorImpl(declarationDescriptor, null, annotations3, name2, aVar, sourceElement);
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1398I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m7955G(25);
        }
        if (aVar == null) {
            m7955G(26);
        }
        if (annotations3 == null) {
            m7955G(27);
        }
        if (sourceElement == null) {
            m7955G(28);
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name2 == null) {
            name2 = getName();
        }
        return new SimpleFunctionDescriptorImpl(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, sourceElement);
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptor mo1397H0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) super.mo1397H0(declarationDescriptor, modality, descriptorVisibility2, aVar, z9);
        if (simpleFunctionDescriptor == null) {
            m7955G(29);
        }
        return simpleFunctionDescriptor;
    }

    @Override // p128M7.FunctionDescriptorImpl, p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptor mo1426a() {
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) super.mo1426a();
        if (simpleFunctionDescriptor == null) {
            m7955G(24);
        }
        return simpleFunctionDescriptor;
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptorImpl mo7957O0(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2) {
        if (list == null) {
            m7955G(14);
        }
        if (list2 == null) {
            m7955G(15);
        }
        if (list3 == null) {
            m7955G(16);
        }
        if (descriptorVisibility2 == null) {
            m7955G(17);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplMo7960l1 = mo7960l1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2, null);
        if (simpleFunctionDescriptorImplMo7960l1 == null) {
            m7955G(18);
        }
        return simpleFunctionDescriptorImplMo7960l1;
    }

    /* JADX INFO: renamed from: l1 */
    public SimpleFunctionDescriptorImpl mo7960l1(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2, Map<? extends CallableDescriptor.a<?>, ?> map) {
        if (list == null) {
            m7955G(19);
        }
        if (list2 == null) {
            m7955G(20);
        }
        if (list3 == null) {
            m7955G(21);
        }
        if (descriptorVisibility2 == null) {
            m7955G(22);
        }
        super.mo7957O0(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2);
        if (map != null && !map.isEmpty()) {
            this.f6970K = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor, p098J7.SimpleFunctionDescriptor
    /* JADX INFO: renamed from: s */
    public FunctionDescriptor.a<? extends SimpleFunctionDescriptor> mo1401s() {
        FunctionDescriptor.a aVarMo1401s = super.mo1401s();
        if (aVarMo1401s == null) {
            m7955G(30);
        }
        return aVarMo1401s;
    }
}
