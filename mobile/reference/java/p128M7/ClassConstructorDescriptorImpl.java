package p128M7;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p009A8.TypeSubstitutor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;
import p368i8.SpecialNames;

/* JADX INFO: renamed from: M7.f, reason: use source file name */
/* JADX INFO: compiled from: ClassConstructorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClassConstructorDescriptorImpl extends FunctionDescriptorImpl implements ClassConstructorDescriptor {

    /* JADX INFO: renamed from: L */
    public final boolean f6928L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassConstructorDescriptorImpl(ClassDescriptor classDescriptor, ConstructorDescriptor constructorDescriptor, Annotations3 annotations3, boolean z9, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(classDescriptor, constructorDescriptor, annotations3, SpecialNames.f33782i, aVar, sourceElement);
        if (classDescriptor == null) {
            m8021G(0);
        }
        if (annotations3 == null) {
            m8021G(1);
        }
        if (aVar == null) {
            m8021G(2);
        }
        if (sourceElement == null) {
            m8021G(3);
        }
        this.f6928L = z9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m8021G(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: k1 */
    public static ClassConstructorDescriptorImpl m8022k1(ClassDescriptor classDescriptor, Annotations3 annotations3, boolean z9, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m8021G(4);
        }
        if (annotations3 == null) {
            m8021G(5);
        }
        if (sourceElement == null) {
            m8021G(6);
        }
        return new ClassConstructorDescriptorImpl(classDescriptor, null, annotations3, z9, CallableMemberDescriptor.a.DECLARATION, sourceElement);
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor, p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends FunctionDescriptor> mo1441e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m8021G(21);
        }
        return setEmptySet;
    }

    /* JADX INFO: renamed from: h1 */
    public final List<ReceiverParameterDescriptor> m8023h1() {
        ClassDescriptor classDescriptorMo1427b = mo1427b();
        if (classDescriptorMo1427b.mo6913D0().isEmpty()) {
            List<ReceiverParameterDescriptor> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m8021G(16);
            }
            return listEmptyList;
        }
        List<ReceiverParameterDescriptor> listMo6913D0 = classDescriptorMo1427b.mo6913D0();
        if (listMo6913D0 == null) {
            m8021G(15);
        }
        return listMo6913D0;
    }

    /* JADX INFO: renamed from: i1 */
    public ReceiverParameterDescriptor m8024i1() {
        ClassDescriptor classDescriptorMo1427b = mo1427b();
        if (!classDescriptorMo1427b.mo4423K()) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo1427b = classDescriptorMo1427b.mo1427b();
        if (declarationDescriptorMo1427b instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptorMo1427b).mo6914F0();
        }
        return null;
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptor mo1397H0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo1397H0(declarationDescriptor, modality, descriptorVisibility2, aVar, z9);
        if (classConstructorDescriptor == null) {
            m8021G(27);
        }
        return classConstructorDescriptor;
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptorImpl mo1398I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m8021G(23);
        }
        if (aVar == null) {
            m8021G(24);
        }
        if (annotations3 == null) {
            m8021G(25);
        }
        if (sourceElement == null) {
            m8021G(26);
        }
        CallableMemberDescriptor.a aVar2 = CallableMemberDescriptor.a.DECLARATION;
        if (aVar == aVar2 || aVar == CallableMemberDescriptor.a.SYNTHESIZED) {
            return new ClassConstructorDescriptorImpl((ClassDescriptor) declarationDescriptor, this, annotations3, this.f6928L, aVar2, sourceElement);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + aVar);
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1427b() {
        ClassDescriptor classDescriptor = (ClassDescriptor) super.mo1427b();
        if (classDescriptor == null) {
            m8021G(17);
        }
        return classDescriptor;
    }

    /* JADX INFO: renamed from: n1 */
    public ClassConstructorDescriptorImpl m8028n1(List<ValueParameterDescriptor> list, DescriptorVisibility2 descriptorVisibility2) {
        if (list == null) {
            m8021G(13);
        }
        if (descriptorVisibility2 == null) {
            m8021G(14);
        }
        m8029o1(list, descriptorVisibility2, mo1427b().mo4440t());
        return this;
    }

    /* JADX INFO: renamed from: o1 */
    public ClassConstructorDescriptorImpl m8029o1(List<ValueParameterDescriptor> list, DescriptorVisibility2 descriptorVisibility2, List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m8021G(10);
        }
        if (descriptorVisibility2 == null) {
            m8021G(11);
        }
        if (list2 == null) {
            m8021G(12);
        }
        super.mo7957O0(null, m8024i1(), m8023h1(), list2, list, null, Modality.FINAL, descriptorVisibility2);
        return this;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo2076c(this, d10);
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: r0 */
    public void mo1400r0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            m8021G(22);
        }
    }

    @Override // p098J7.ConstructorDescriptor
    /* JADX INFO: renamed from: y */
    public boolean mo6938y() {
        return this.f6928L;
    }

    @Override // p098J7.ConstructorDescriptor
    /* JADX INFO: renamed from: z */
    public ClassDescriptor mo6939z() {
        ClassDescriptor classDescriptorMo1427b = mo1427b();
        if (classDescriptorMo1427b == null) {
            m8021G(18);
        }
        return classDescriptorMo1427b;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor, p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    public ClassConstructorDescriptor mo1395c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m8021G(20);
        }
        return (ClassConstructorDescriptor) super.mo1395c(typeSubstitutor);
    }

    @Override // p128M7.FunctionDescriptorImpl, p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassConstructorDescriptor mo1426a() {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo1426a();
        if (classConstructorDescriptor == null) {
            m8021G(19);
        }
        return classConstructorDescriptor;
    }
}
