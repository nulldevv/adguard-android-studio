package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p009A8.ClassTypeConstructorImpl;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.TypeConstructor;
import p019B8.KotlinTypeRefiner;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueClassRepresentation;
import p108K7.Annotations3;
import p368i8.Name2;
import p489t8.MemberScope3;
import p553z8.StorageManager;

/* JADX INFO: renamed from: M7.h, reason: use source file name */
/* JADX INFO: compiled from: ClassDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClassDescriptorImpl extends ClassDescriptorBase {

    /* JADX INFO: renamed from: p */
    public final Modality f6932p;

    /* JADX INFO: renamed from: q */
    public final ClassKind f6933q;

    /* JADX INFO: renamed from: r */
    public final TypeConstructor f6934r;

    /* JADX INFO: renamed from: s */
    public MemberScope3 f6935s;

    /* JADX INFO: renamed from: t */
    public Set<ClassConstructorDescriptor> f6936t;

    /* JADX INFO: renamed from: u */
    public ClassConstructorDescriptor f6937u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassDescriptorImpl(DeclarationDescriptor declarationDescriptor, Name2 name2, Modality modality, ClassKind classKind, Collection<KotlinType2> collection, SourceElement sourceElement, boolean z9, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, name2, sourceElement, z9);
        if (declarationDescriptor == null) {
            m8031A0(0);
        }
        if (name2 == null) {
            m8031A0(1);
        }
        if (modality == null) {
            m8031A0(2);
        }
        if (classKind == null) {
            m8031A0(3);
        }
        if (collection == null) {
            m8031A0(4);
        }
        if (sourceElement == null) {
            m8031A0(5);
        }
        if (storageManager == null) {
            m8031A0(6);
        }
        this.f6932p = modality;
        this.f6933q = classKind;
        this.f6934r = new ClassTypeConstructorImpl(this, Collections.emptyList(), collection, storageManager);
    }

    /* JADX INFO: renamed from: A0 */
    private static /* synthetic */ void m8031A0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo4420B() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo4421E0() {
        return false;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m8032H0(MemberScope3 memberScope3, Set<ClassConstructorDescriptor> set, ClassConstructorDescriptor classConstructorDescriptor) {
        if (memberScope3 == null) {
            m8031A0(7);
        }
        if (set == null) {
            m8031A0(8);
        }
        this.f6935s = memberScope3;
        this.f6936t = set;
        this.f6937u = classConstructorDescriptor;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo4422I() {
        return false;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return false;
    }

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: K */
    public boolean mo4423K() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: N */
    public ClassConstructorDescriptor mo4424N() {
        return this.f6937u;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public MemberScope3 mo4426O() {
        MemberScope3.b bVar = MemberScope3.b.f40053b;
        if (bVar == null) {
            m8031A0(14);
        }
        return bVar;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: Q */
    public ClassDescriptor mo4429Q() {
        return null;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo4436g() {
        Set<ClassConstructorDescriptor> set = this.f6936t;
        if (set == null) {
            m8031A0(11);
        }
        return set;
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3M7218b = Annotations3.f6132a.m7218b();
        if (annotations3M7218b == null) {
            m8031A0(9);
        }
        return annotations3M7218b;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5889e;
        if (descriptorVisibility2 == null) {
            m8031A0(17);
        }
        return descriptorVisibility2;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        TypeConstructor typeConstructor = this.f6934r;
        if (typeConstructor == null) {
            m8031A0(10);
        }
        return typeConstructor;
    }

    @Override // p098J7.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo4438j() {
        ClassKind classKind = this.f6933q;
        if (classKind == null) {
            m8031A0(15);
        }
        return classKind;
    }

    @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        Modality modality = this.f6932p;
        if (modality == null) {
            m8031A0(16);
        }
        return modality;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: m */
    public Collection<ClassDescriptor> mo4439m() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8031A0(19);
        }
        return listEmptyList;
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8031A0(18);
        }
        return listEmptyList;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: t0 */
    public ValueClassRepresentation<KotlinType4> mo4441t0() {
        return null;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: u0 */
    public MemberScope3 mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m8031A0(12);
        }
        MemberScope3 memberScope3 = this.f6935s;
        if (memberScope3 == null) {
            m8031A0(13);
        }
        return memberScope3;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: w */
    public boolean mo4443w() {
        return false;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return false;
    }
}
