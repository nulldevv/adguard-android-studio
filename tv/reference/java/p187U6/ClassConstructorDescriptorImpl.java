package p187U6;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p080I7.TypeSubstitutor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;
import p417q7.SpecialNames;

/* JADX INFO: renamed from: U6.f, reason: use source file name */
/* JADX INFO: compiled from: ClassConstructorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClassConstructorDescriptorImpl extends FunctionDescriptorImpl implements ClassConstructorDescriptor {

    /* JADX INFO: renamed from: L */
    public final boolean f5731L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassConstructorDescriptorImpl(ClassDescriptor classDescriptor, ConstructorDescriptor constructorDescriptor, Annotations3 annotations3, boolean z9, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(classDescriptor, constructorDescriptor, annotations3, SpecialNames.f19920i, aVar, sourceElement);
        if (classDescriptor == null) {
            m6716E(0);
        }
        if (annotations3 == null) {
            m6716E(1);
        }
        if (aVar == null) {
            m6716E(2);
        }
        if (sourceElement == null) {
            m6716E(3);
        }
        this.f5731L = z9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6716E(int i9) {
        String str;
        int i10;
        if (i9 != 21 && i9 != 27) {
            switch (i9) {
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
        if (i9 != 21 && i9 != 27) {
            switch (i9) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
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
        if (i9 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i9 != 27) {
            switch (i9) {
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
        switch (i9) {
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
        if (i9 != 21 && i9 != 27) {
            switch (i9) {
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
    public static ClassConstructorDescriptorImpl m6717k1(ClassDescriptor classDescriptor, Annotations3 annotations3, boolean z9, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m6716E(4);
        }
        if (annotations3 == null) {
            m6716E(5);
        }
        if (sourceElement == null) {
            m6716E(6);
        }
        return new ClassConstructorDescriptorImpl(classDescriptor, null, annotations3, z9, CallableMemberDescriptor.a.DECLARATION, sourceElement);
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo3919i(this, d9);
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor, p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends FunctionDescriptor> mo3434e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m6716E(21);
        }
        return setEmptySet;
    }

    /* JADX INFO: renamed from: h1 */
    public final List<ReceiverParameterDescriptor> m6718h1() {
        ClassDescriptor classDescriptorMo1806b = mo1806b();
        if (classDescriptorMo1806b.mo1787D0().isEmpty()) {
            List<ReceiverParameterDescriptor> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m6716E(16);
            }
            return listEmptyList;
        }
        List<ReceiverParameterDescriptor> listMo1787D0 = classDescriptorMo1806b.mo1787D0();
        if (listMo1787D0 == null) {
            m6716E(15);
        }
        return listMo1787D0;
    }

    /* JADX INFO: renamed from: i1 */
    public ReceiverParameterDescriptor m6719i1() {
        ClassDescriptor classDescriptorMo1806b = mo1806b();
        if (!classDescriptorMo1806b.mo1791J()) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo1806b = classDescriptorMo1806b.mo1806b();
        if (declarationDescriptorMo1806b instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptorMo1806b).mo5798F0();
        }
        return null;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptor mo3397t0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo3397t0(declarationDescriptor, modality, descriptorVisibility2, aVar, z9);
        if (classConstructorDescriptor == null) {
            m6716E(27);
        }
        return classConstructorDescriptor;
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptorImpl mo1768I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m6716E(23);
        }
        if (aVar == null) {
            m6716E(24);
        }
        if (annotations3 == null) {
            m6716E(25);
        }
        if (sourceElement == null) {
            m6716E(26);
        }
        CallableMemberDescriptor.a aVar2 = CallableMemberDescriptor.a.DECLARATION;
        if (aVar == aVar2 || aVar == CallableMemberDescriptor.a.SYNTHESIZED) {
            return new ClassConstructorDescriptorImpl((ClassDescriptor) declarationDescriptor, this, annotations3, this.f5731L, aVar2, sourceElement);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + aVar);
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1806b() {
        ClassDescriptor classDescriptor = (ClassDescriptor) super.mo1806b();
        if (classDescriptor == null) {
            m6716E(17);
        }
        return classDescriptor;
    }

    /* JADX INFO: renamed from: n1 */
    public ClassConstructorDescriptorImpl m6722n1(List<ValueParameterDescriptor> list, DescriptorVisibility2 descriptorVisibility2) {
        if (list == null) {
            m6716E(13);
        }
        if (descriptorVisibility2 == null) {
            m6716E(14);
        }
        m6723o1(list, descriptorVisibility2, mo1806b().mo1816t());
        return this;
    }

    /* JADX INFO: renamed from: o1 */
    public ClassConstructorDescriptorImpl m6723o1(List<ValueParameterDescriptor> list, DescriptorVisibility2 descriptorVisibility2, List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m6716E(10);
        }
        if (descriptorVisibility2 == null) {
            m6716E(11);
        }
        if (list2 == null) {
            m6716E(12);
        }
        super.mo6655O0(null, m6719i1(), m6718h1(), list2, list, null, Modality.FINAL, descriptorVisibility2);
        return this;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: v0 */
    public void mo3398v0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            m6716E(22);
        }
    }

    @Override // p160R6.ConstructorDescriptor
    /* JADX INFO: renamed from: x */
    public boolean mo5817x() {
        return this.f5731L;
    }

    @Override // p160R6.ConstructorDescriptor
    /* JADX INFO: renamed from: y */
    public ClassDescriptor mo5818y() {
        ClassDescriptor classDescriptorMo1806b = mo1806b();
        if (classDescriptorMo1806b == null) {
            m6716E(18);
        }
        return classDescriptorMo1806b;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor, p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    public ClassConstructorDescriptor mo1933c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6716E(20);
        }
        return (ClassConstructorDescriptor) super.mo1933c(typeSubstitutor);
    }

    @Override // p187U6.FunctionDescriptorImpl, p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public ClassConstructorDescriptor mo3423a() {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo3423a();
        if (classConstructorDescriptor == null) {
            m6716E(19);
        }
        return classConstructorDescriptor;
    }
}
