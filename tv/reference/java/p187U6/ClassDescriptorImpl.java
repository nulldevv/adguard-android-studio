package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p017B7.MemberScope3;
import p071H7.StorageManager;
import p080I7.ClassTypeConstructorImpl;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.TypeConstructor;
import p089J7.KotlinTypeRefiner;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueClassRepresentation;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.h, reason: use source file name */
/* JADX INFO: compiled from: ClassDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClassDescriptorImpl extends ClassDescriptorBase {

    /* JADX INFO: renamed from: p */
    public final Modality f5735p;

    /* JADX INFO: renamed from: q */
    public final ClassKind f5736q;

    /* JADX INFO: renamed from: r */
    public final TypeConstructor f5737r;

    /* JADX INFO: renamed from: s */
    public MemberScope3 f5738s;

    /* JADX INFO: renamed from: t */
    public Set<ClassConstructorDescriptor> f5739t;

    /* JADX INFO: renamed from: u */
    public ClassConstructorDescriptor f5740u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassDescriptorImpl(DeclarationDescriptor declarationDescriptor, Name2 name2, Modality modality, ClassKind classKind, Collection<KotlinType2> collection, SourceElement sourceElement, boolean z9, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, name2, sourceElement, z9);
        if (declarationDescriptor == null) {
            m6725y0(0);
        }
        if (name2 == null) {
            m6725y0(1);
        }
        if (modality == null) {
            m6725y0(2);
        }
        if (classKind == null) {
            m6725y0(3);
        }
        if (collection == null) {
            m6725y0(4);
        }
        if (sourceElement == null) {
            m6725y0(5);
        }
        if (storageManager == null) {
            m6725y0(6);
        }
        this.f5735p = modality;
        this.f5736q = classKind;
        this.f5737r = new ClassTypeConstructorImpl(this, Collections.emptyList(), collection, storageManager);
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m6725y0(int i9) {
        String str;
        int i10;
        switch (i9) {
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
        switch (i9) {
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
                i10 = 2;
                break;
            case 12:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo1788E0() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: G */
    public boolean mo1789G() {
        return false;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m6726H0(MemberScope3 memberScope3, Set<ClassConstructorDescriptor> set, ClassConstructorDescriptor classConstructorDescriptor) {
        if (memberScope3 == null) {
            m6725y0(7);
        }
        if (set == null) {
            m6725y0(8);
        }
        this.f5738s = memberScope3;
        this.f5739t = set;
        this.f5740u = classConstructorDescriptor;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return false;
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor mo1792O() {
        return this.f5740u;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: P */
    public MemberScope3 mo1793P() {
        MemberScope3.b bVar = MemberScope3.b.f336b;
        if (bVar == null) {
            m6725y0(14);
        }
        return bVar;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: R */
    public ClassDescriptor mo1795R() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo1810g() {
        Set<ClassConstructorDescriptor> set = this.f5739t;
        if (set == null) {
            m6725y0(11);
        }
        return set;
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3M6144b = Annotations3.f5341b.m6144b();
        if (annotations3M6144b == null) {
            m6725y0(9);
        }
        return annotations3M6144b;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5126e;
        if (descriptorVisibility2 == null) {
            m6725y0(17);
        }
        return descriptorVisibility2;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        TypeConstructor typeConstructor = this.f5737r;
        if (typeConstructor == null) {
            m6725y0(10);
        }
        return typeConstructor;
    }

    @Override // p160R6.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo1812j() {
        ClassKind classKind = this.f5736q;
        if (classKind == null) {
            m6725y0(15);
        }
        return classKind;
    }

    @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        Modality modality = this.f5735p;
        if (modality == null) {
            m6725y0(16);
        }
        return modality;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<ClassDescriptor> mo1814l() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6725y0(19);
        }
        return listEmptyList;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: n0 */
    public MemberScope3 mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m6725y0(12);
        }
        MemberScope3 memberScope3 = this.f5738s;
        if (memberScope3 == null) {
            m6725y0(13);
        }
        return memberScope3;
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6725y0(18);
        }
        return listEmptyList;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: v */
    public boolean mo1817v() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: x0 */
    public ValueClassRepresentation<KotlinType4> mo1818x0() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: z */
    public boolean mo1819z() {
        return false;
    }
}
