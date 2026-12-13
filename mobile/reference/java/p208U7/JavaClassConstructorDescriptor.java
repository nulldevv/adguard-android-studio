package p208U7;

import java.util.List;
import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.ClassConstructorDescriptorImpl;
import p323e7.Tuples;
import p334f7.Collections4;
import p368i8.Name2;
import p412m8.DescriptorFactory;

/* JADX INFO: renamed from: U7.b, reason: use source file name */
/* JADX INFO: compiled from: JavaClassConstructorDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: M */
    public Boolean f10468M;

    /* JADX INFO: renamed from: N */
    public Boolean f10469N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaClassConstructorDescriptor(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, Annotations3 annotations3, boolean z9, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(classDescriptor, javaClassConstructorDescriptor, annotations3, z9, aVar, sourceElement);
        if (classDescriptor == null) {
            m11871G(0);
        }
        if (annotations3 == null) {
            m11871G(1);
        }
        if (aVar == null) {
            m11871G(2);
        }
        if (sourceElement == null) {
            m11871G(3);
        }
        this.f10468M = null;
        this.f10469N = null;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m11871G(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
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
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: q1 */
    public static JavaClassConstructorDescriptor m11872q1(ClassDescriptor classDescriptor, Annotations3 annotations3, boolean z9, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m11871G(4);
        }
        if (annotations3 == null) {
            m11871G(5);
        }
        if (sourceElement == null) {
            m11871G(6);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, null, annotations3, z9, CallableMemberDescriptor.a.DECLARATION, sourceElement);
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: E */
    public boolean mo1435E() {
        return this.f10469N.booleanValue();
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: N0 */
    public boolean mo8063N0() {
        return this.f10468M.booleanValue();
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: V0 */
    public void mo8070V0(boolean z9) {
        this.f10468M = Boolean.valueOf(z9);
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: W0 */
    public void mo8071W0(boolean z9) {
        this.f10469N = Boolean.valueOf(z9);
    }

    /* JADX INFO: renamed from: p1 */
    public JavaClassConstructorDescriptor m11873p1(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, CallableMemberDescriptor.a aVar, SourceElement sourceElement, Annotations3 annotations3) {
        if (classDescriptor == null) {
            m11871G(12);
        }
        if (aVar == null) {
            m11871G(13);
        }
        if (sourceElement == null) {
            m11871G(14);
        }
        if (annotations3 == null) {
            m11871G(15);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, javaClassConstructorDescriptor, annotations3, this.f6928L, aVar, sourceElement);
    }

    @Override // p128M7.ClassConstructorDescriptorImpl
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo1398I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m11871G(7);
        }
        if (aVar == null) {
            m11871G(8);
        }
        if (annotations3 == null) {
            m11871G(9);
        }
        if (sourceElement == null) {
            m11871G(10);
        }
        if (aVar == CallableMemberDescriptor.a.DECLARATION || aVar == CallableMemberDescriptor.a.SYNTHESIZED) {
            JavaClassConstructorDescriptor javaClassConstructorDescriptorM11873p1 = m11873p1((ClassDescriptor) declarationDescriptor, (JavaClassConstructorDescriptor) functionDescriptor, aVar, sourceElement, annotations3);
            javaClassConstructorDescriptorM11873p1.mo8070V0(mo8063N0());
            javaClassConstructorDescriptorM11873p1.mo8071W0(mo1435E());
            return javaClassConstructorDescriptorM11873p1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + aVar);
    }

    @Override // p208U7.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo11870F(KotlinType2 kotlinType2, List<KotlinType2> list, KotlinType2 kotlinType3, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        if (list == null) {
            m11871G(16);
        }
        if (kotlinType3 == null) {
            m11871G(17);
        }
        JavaClassConstructorDescriptor javaClassConstructorDescriptorMo1398I0 = mo1398I0(mo1427b(), null, mo1446j(), null, getAnnotations(), getSource());
        javaClassConstructorDescriptorMo1398I0.mo7957O0(kotlinType2 == null ? null : DescriptorFactory.m35156i(javaClassConstructorDescriptorMo1398I0, kotlinType2, Annotations3.f6132a.m7218b()), mo1439Z(), Collections4.m28624m(), getTypeParameters(), util3.m11883a(list, mo1444i(), javaClassConstructorDescriptorMo1398I0), kotlinType3, mo1448k(), getVisibility());
        if (tuples != null) {
            javaClassConstructorDescriptorMo1398I0.m8066R0(tuples.m27666c(), tuples.m27667d());
        }
        return javaClassConstructorDescriptorMo1398I0;
    }
}
