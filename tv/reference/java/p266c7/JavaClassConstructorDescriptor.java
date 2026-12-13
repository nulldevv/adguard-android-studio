package p266c7;

import java.util.List;
import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.ClassConstructorDescriptorImpl;
import p376m6.Tuples;
import p386n6.Collections5;
import p417q7.Name2;
import p457u7.DescriptorFactory;

/* JADX INFO: renamed from: c7.b, reason: use source file name */
/* JADX INFO: compiled from: JavaClassConstructorDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: M */
    public Boolean f8545M;

    /* JADX INFO: renamed from: N */
    public Boolean f8546N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaClassConstructorDescriptor(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, Annotations3 annotations3, boolean z9, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(classDescriptor, javaClassConstructorDescriptor, annotations3, z9, aVar, sourceElement);
        if (classDescriptor == null) {
            m10293E(0);
        }
        if (annotations3 == null) {
            m10293E(1);
        }
        if (aVar == null) {
            m10293E(2);
        }
        if (sourceElement == null) {
            m10293E(3);
        }
        this.f8545M = null;
        this.f8546N = null;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m10293E(int i9) {
        String str = (i9 == 11 || i9 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 11 || i9 == 18) ? 2 : 3];
        switch (i9) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i9 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i9 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i9) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 11 && i9 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: q1 */
    public static JavaClassConstructorDescriptor m10294q1(ClassDescriptor classDescriptor, Annotations3 annotations3, boolean z9, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m10293E(4);
        }
        if (annotations3 == null) {
            m10293E(5);
        }
        if (sourceElement == null) {
            m10293E(6);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, null, annotations3, z9, CallableMemberDescriptor.a.DECLARATION, sourceElement);
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return this.f8546N.booleanValue();
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: N0 */
    public boolean mo6755N0() {
        return this.f8545M.booleanValue();
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: V0 */
    public void mo6762V0(boolean z9) {
        this.f8545M = Boolean.valueOf(z9);
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: W0 */
    public void mo6763W0(boolean z9) {
        this.f8546N = Boolean.valueOf(z9);
    }

    /* JADX INFO: renamed from: p1 */
    public JavaClassConstructorDescriptor m10295p1(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, CallableMemberDescriptor.a aVar, SourceElement sourceElement, Annotations3 annotations3) {
        if (classDescriptor == null) {
            m10293E(12);
        }
        if (aVar == null) {
            m10293E(13);
        }
        if (sourceElement == null) {
            m10293E(14);
        }
        if (annotations3 == null) {
            m10293E(15);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, javaClassConstructorDescriptor, annotations3, this.f5731L, aVar, sourceElement);
    }

    @Override // p187U6.ClassConstructorDescriptorImpl
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo1768I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m10293E(7);
        }
        if (aVar == null) {
            m10293E(8);
        }
        if (annotations3 == null) {
            m10293E(9);
        }
        if (sourceElement == null) {
            m10293E(10);
        }
        if (aVar == CallableMemberDescriptor.a.DECLARATION || aVar == CallableMemberDescriptor.a.SYNTHESIZED) {
            JavaClassConstructorDescriptor javaClassConstructorDescriptorM10295p1 = m10295p1((ClassDescriptor) declarationDescriptor, (JavaClassConstructorDescriptor) functionDescriptor, aVar, sourceElement, annotations3);
            javaClassConstructorDescriptorM10295p1.mo6762V0(mo6755N0());
            javaClassConstructorDescriptorM10295p1.mo6763W0(mo3430C());
            return javaClassConstructorDescriptorM10295p1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + aVar);
    }

    @Override // p266c7.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo10292H(KotlinType2 kotlinType2, List<KotlinType2> list, KotlinType2 kotlinType3, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        if (list == null) {
            m10293E(16);
        }
        if (kotlinType3 == null) {
            m10293E(17);
        }
        JavaClassConstructorDescriptor javaClassConstructorDescriptorMo1768I0 = mo1768I0(mo1806b(), null, mo3439j(), null, getAnnotations(), getSource());
        javaClassConstructorDescriptorMo1768I0.mo6655O0(kotlinType2 == null ? null : DescriptorFactory.m25283i(javaClassConstructorDescriptorMo1768I0, kotlinType2, Annotations3.f5341b.m6144b()), mo3433b0(), Collections5.m22325m(), getTypeParameters(), util3.m10305a(list, mo3437i(), javaClassConstructorDescriptorMo1768I0), kotlinType3, mo1813k(), getVisibility());
        if (tuples != null) {
            javaClassConstructorDescriptorMo1768I0.m6758R0(tuples.m21610c(), tuples.m21611d());
        }
        return javaClassConstructorDescriptorMo1768I0;
    }
}
