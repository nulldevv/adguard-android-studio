package p187U6;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.joran.action.Action;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.G, reason: use source file name */
/* JADX INFO: compiled from: SimpleFunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class SimpleFunctionDescriptorImpl extends FunctionDescriptorImpl implements SimpleFunctionDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleFunctionDescriptorImpl(DeclarationDescriptor declarationDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, sourceElement);
        if (declarationDescriptor == null) {
            m6653E(0);
        }
        if (annotations3 == null) {
            m6653E(1);
        }
        if (name2 == null) {
            m6653E(2);
        }
        if (aVar == null) {
            m6653E(3);
        }
        if (sourceElement == null) {
            m6653E(4);
        }
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6653E(int i9) {
        String str = (i9 == 13 || i9 == 18 || i9 == 23 || i9 == 24 || i9 == 29 || i9 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 13 || i9 == 18 || i9 == 23 || i9 == 24 || i9 == 29 || i9 == 30) ? 2 : 3];
        switch (i9) {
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
        if (i9 == 13 || i9 == 18 || i9 == 23) {
            objArr[1] = "initialize";
        } else if (i9 == 24) {
            objArr[1] = "getOriginal";
        } else if (i9 == 29) {
            objArr[1] = "copy";
        } else if (i9 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i9) {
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
        if (i9 != 13 && i9 != 18 && i9 != 23 && i9 != 24 && i9 != 29 && i9 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: i1 */
    public static SimpleFunctionDescriptorImpl m6654i1(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m6653E(5);
        }
        if (annotations3 == null) {
            m6653E(6);
        }
        if (name2 == null) {
            m6653E(7);
        }
        if (aVar == null) {
            m6653E(8);
        }
        if (sourceElement == null) {
            m6653E(9);
        }
        return new SimpleFunctionDescriptorImpl(declarationDescriptor, null, annotations3, name2, aVar, sourceElement);
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1768I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m6653E(25);
        }
        if (aVar == null) {
            m6653E(26);
        }
        if (annotations3 == null) {
            m6653E(27);
        }
        if (sourceElement == null) {
            m6653E(28);
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name2 == null) {
            name2 = getName();
        }
        return new SimpleFunctionDescriptorImpl(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, sourceElement);
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptor mo3397t0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) super.mo3397t0(declarationDescriptor, modality, descriptorVisibility2, aVar, z9);
        if (simpleFunctionDescriptor == null) {
            m6653E(29);
        }
        return simpleFunctionDescriptor;
    }

    @Override // p187U6.FunctionDescriptorImpl, p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptor mo3423a() {
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) super.mo3423a();
        if (simpleFunctionDescriptor == null) {
            m6653E(24);
        }
        return simpleFunctionDescriptor;
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptorImpl mo6655O0(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2) {
        if (list == null) {
            m6653E(14);
        }
        if (list2 == null) {
            m6653E(15);
        }
        if (list3 == null) {
            m6653E(16);
        }
        if (descriptorVisibility2 == null) {
            m6653E(17);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplMo6658l1 = mo6658l1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2, null);
        if (simpleFunctionDescriptorImplMo6658l1 == null) {
            m6653E(18);
        }
        return simpleFunctionDescriptorImplMo6658l1;
    }

    /* JADX INFO: renamed from: l1 */
    public SimpleFunctionDescriptorImpl mo6658l1(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2, Map<? extends CallableDescriptor.a<?>, ?> map) {
        if (list == null) {
            m6653E(19);
        }
        if (list2 == null) {
            m6653E(20);
        }
        if (list3 == null) {
            m6653E(21);
        }
        if (descriptorVisibility2 == null) {
            m6653E(22);
        }
        super.mo6655O0(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2);
        if (map != null && !map.isEmpty()) {
            this.f5773K = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor, p160R6.SimpleFunctionDescriptor
    /* JADX INFO: renamed from: s */
    public FunctionDescriptor.a<? extends SimpleFunctionDescriptor> mo3396s() {
        FunctionDescriptor.a aVarMo3396s = super.mo3396s();
        if (aVarMo3396s == null) {
            m6653E(30);
        }
        return aVarMo3396s;
    }
}
