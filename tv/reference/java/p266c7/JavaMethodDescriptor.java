package p266c7;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import java.util.Map;
import p080I7.KotlinType2;
import p143P7.C1192p;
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
import p187U6.SimpleFunctionDescriptorImpl;
import p376m6.Tuples;
import p417q7.Name2;
import p457u7.DescriptorFactory;

/* JADX INFO: renamed from: c7.e, reason: use source file name */
/* JADX INFO: compiled from: JavaMethodDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaMethodDescriptor extends SimpleFunctionDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: N */
    public static final CallableDescriptor.a<ValueParameterDescriptor> f8550N = new a();

    /* JADX INFO: renamed from: O */
    public static final CallableDescriptor.a<Boolean> f8551O = new b();

    /* JADX INFO: renamed from: L */
    public c f8552L;

    /* JADX INFO: renamed from: M */
    public final boolean f8553M;

    /* JADX INFO: renamed from: c7.e$a */
    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    public static class a implements CallableDescriptor.a<ValueParameterDescriptor> {
    }

    /* JADX INFO: renamed from: c7.e$b */
    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    public static class b implements CallableDescriptor.a<Boolean> {
    }

    /* JADX INFO: renamed from: c7.e$c */
    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    public enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);

        public final boolean isStable;
        public final boolean isSynthesized;

        private static /* synthetic */ void $$$reportNull$$$0(int i9) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        c(boolean z9, boolean z10) {
            this.isStable = z9;
            this.isSynthesized = z10;
        }

        public static c get(boolean z9, boolean z10) {
            c cVar;
            if (z9) {
                cVar = z10 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                cVar = z10 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (cVar == null) {
                $$$reportNull$$$0(0);
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaMethodDescriptor(DeclarationDescriptor declarationDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement, boolean z9) {
        super(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, sourceElement);
        if (declarationDescriptor == null) {
            m10298E(0);
        }
        if (annotations3 == null) {
            m10298E(1);
        }
        if (name2 == null) {
            m10298E(2);
        }
        if (aVar == null) {
            m10298E(3);
        }
        if (sourceElement == null) {
            m10298E(4);
        }
        this.f8552L = null;
        this.f8553M = z9;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m10298E(int i9) {
        String str = (i9 == 13 || i9 == 18 || i9 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 13 || i9 == 18 || i9 == 21) ? 2 : 3];
        switch (i9) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i9 == 13) {
            objArr[1] = "initialize";
        } else if (i9 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i9 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i9) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 13 && i9 != 18 && i9 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: m1 */
    public static JavaMethodDescriptor m10299m1(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, SourceElement sourceElement, boolean z9) {
        if (declarationDescriptor == null) {
            m10298E(5);
        }
        if (annotations3 == null) {
            m10298E(6);
        }
        if (name2 == null) {
            m10298E(7);
        }
        if (sourceElement == null) {
            m10298E(8);
        }
        return new JavaMethodDescriptor(declarationDescriptor, null, annotations3, name2, CallableMemberDescriptor.a.DECLARATION, sourceElement, z9);
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return this.f8552L.isSynthesized;
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: N0 */
    public boolean mo6755N0() {
        return this.f8552L.isStable;
    }

    @Override // p187U6.SimpleFunctionDescriptorImpl
    /* JADX INFO: renamed from: l1 */
    public SimpleFunctionDescriptorImpl mo6658l1(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2, Map<? extends CallableDescriptor.a<?>, ?> map) {
        if (list == null) {
            m10298E(9);
        }
        if (list2 == null) {
            m10298E(10);
        }
        if (list3 == null) {
            m10298E(11);
        }
        if (descriptorVisibility2 == null) {
            m10298E(12);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplMo6658l1 = super.mo6658l1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2, map);
        m6768c1(C1192p.f4509a.m5263a(simpleFunctionDescriptorImplMo6658l1).m5273a());
        if (simpleFunctionDescriptorImplMo6658l1 == null) {
            m10298E(13);
        }
        return simpleFunctionDescriptorImplMo6658l1;
    }

    @Override // p187U6.SimpleFunctionDescriptorImpl, p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo1768I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m10298E(14);
        }
        if (aVar == null) {
            m10298E(15);
        }
        if (annotations3 == null) {
            m10298E(16);
        }
        if (sourceElement == null) {
            m10298E(17);
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name2 == null) {
            name2 = getName();
        }
        JavaMethodDescriptor javaMethodDescriptor = new JavaMethodDescriptor(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, sourceElement, this.f8553M);
        javaMethodDescriptor.m10302p1(mo6755N0(), mo3430C());
        return javaMethodDescriptor;
    }

    @Override // p266c7.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo10292H(KotlinType2 kotlinType2, List<KotlinType2> list, KotlinType2 kotlinType3, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        if (list == null) {
            m10298E(19);
        }
        if (kotlinType3 == null) {
            m10298E(20);
        }
        JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) mo3396s().mo3402d(util3.m10305a(list, mo3437i(), this)).mo3407i(kotlinType3).mo3417s(kotlinType2 == null ? null : DescriptorFactory.m25283i(this, kotlinType2, Annotations3.f5341b.m6144b())).mo3399a().mo3406h().build();
        if (tuples != null) {
            javaMethodDescriptor.m6758R0(tuples.m21610c(), tuples.m21611d());
        }
        if (javaMethodDescriptor == null) {
            m10298E(21);
        }
        return javaMethodDescriptor;
    }

    /* JADX INFO: renamed from: p1 */
    public void m10302p1(boolean z9, boolean z10) {
        this.f8552L = c.get(z9, z10);
    }
}
