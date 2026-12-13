package p208U7;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import java.util.Map;
import p009A8.KotlinType2;
import p079H8.C0803p;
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
import p128M7.SimpleFunctionDescriptorImpl;
import p323e7.Tuples;
import p368i8.Name2;
import p412m8.DescriptorFactory;

/* JADX INFO: renamed from: U7.e, reason: use source file name */
/* JADX INFO: compiled from: JavaMethodDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaMethodDescriptor extends SimpleFunctionDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: N */
    public static final CallableDescriptor.a<ValueParameterDescriptor> f10473N = new a();

    /* JADX INFO: renamed from: O */
    public static final CallableDescriptor.a<Boolean> f10474O = new b();

    /* JADX INFO: renamed from: L */
    public c f10475L;

    /* JADX INFO: renamed from: M */
    public final boolean f10476M;

    /* JADX INFO: renamed from: U7.e$a */
    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    public static class a implements CallableDescriptor.a<ValueParameterDescriptor> {
    }

    /* JADX INFO: renamed from: U7.e$b */
    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    public static class b implements CallableDescriptor.a<Boolean> {
    }

    /* JADX INFO: renamed from: U7.e$c */
    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    public enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);

        public final boolean isStable;
        public final boolean isSynthesized;

        private static /* synthetic */ void $$$reportNull$$$0(int i10) {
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
            m11876G(0);
        }
        if (annotations3 == null) {
            m11876G(1);
        }
        if (name2 == null) {
            m11876G(2);
        }
        if (aVar == null) {
            m11876G(3);
        }
        if (sourceElement == null) {
            m11876G(4);
        }
        this.f10475L = null;
        this.f10476M = z9;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m11876G(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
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
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: m1 */
    public static JavaMethodDescriptor m11877m1(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, SourceElement sourceElement, boolean z9) {
        if (declarationDescriptor == null) {
            m11876G(5);
        }
        if (annotations3 == null) {
            m11876G(6);
        }
        if (name2 == null) {
            m11876G(7);
        }
        if (sourceElement == null) {
            m11876G(8);
        }
        return new JavaMethodDescriptor(declarationDescriptor, null, annotations3, name2, CallableMemberDescriptor.a.DECLARATION, sourceElement, z9);
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: E */
    public boolean mo1435E() {
        return this.f10475L.isSynthesized;
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: N0 */
    public boolean mo8063N0() {
        return this.f10475L.isStable;
    }

    @Override // p128M7.SimpleFunctionDescriptorImpl
    /* JADX INFO: renamed from: l1 */
    public SimpleFunctionDescriptorImpl mo7960l1(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2, Map<? extends CallableDescriptor.a<?>, ?> map) {
        if (list == null) {
            m11876G(9);
        }
        if (list2 == null) {
            m11876G(10);
        }
        if (list3 == null) {
            m11876G(11);
        }
        if (descriptorVisibility2 == null) {
            m11876G(12);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplMo7960l1 = super.mo7960l1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2, map);
        m8076c1(C0803p.f3311a.m4466a(simpleFunctionDescriptorImplMo7960l1).m4476a());
        if (simpleFunctionDescriptorImplMo7960l1 == null) {
            m11876G(13);
        }
        return simpleFunctionDescriptorImplMo7960l1;
    }

    @Override // p128M7.SimpleFunctionDescriptorImpl, p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo1398I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m11876G(14);
        }
        if (aVar == null) {
            m11876G(15);
        }
        if (annotations3 == null) {
            m11876G(16);
        }
        if (sourceElement == null) {
            m11876G(17);
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name2 == null) {
            name2 = getName();
        }
        JavaMethodDescriptor javaMethodDescriptor = new JavaMethodDescriptor(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, sourceElement, this.f10476M);
        javaMethodDescriptor.m11880p1(mo8063N0(), mo1435E());
        return javaMethodDescriptor;
    }

    @Override // p208U7.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo11870F(KotlinType2 kotlinType2, List<KotlinType2> list, KotlinType2 kotlinType3, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        if (list == null) {
            m11876G(19);
        }
        if (kotlinType3 == null) {
            m11876G(20);
        }
        JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) mo1401s().mo1405c(util3.m11883a(list, mo1444i(), this)).mo1421s(kotlinType3).mo1415m(kotlinType2 == null ? null : DescriptorFactory.m35156i(this, kotlinType2, Annotations3.f6132a.m7218b())).mo1403a().mo1407e().build();
        if (tuples != null) {
            javaMethodDescriptor.m8066R0(tuples.m27666c(), tuples.m27667d());
        }
        if (javaMethodDescriptor == null) {
            m11876G(21);
        }
        return javaMethodDescriptor;
    }

    /* JADX INFO: renamed from: p1 */
    public void m11880p1(boolean z9, boolean z10) {
        this.f10475L = c.get(z9, z10);
    }
}
