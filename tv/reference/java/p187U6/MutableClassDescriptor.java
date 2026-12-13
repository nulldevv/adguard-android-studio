package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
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
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueClassRepresentation;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.y, reason: use source file name */
/* JADX INFO: compiled from: MutableClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class MutableClassDescriptor extends ClassDescriptorBase {

    /* JADX INFO: renamed from: p */
    public final ClassKind f5852p;

    /* JADX INFO: renamed from: q */
    public final boolean f5853q;

    /* JADX INFO: renamed from: r */
    public Modality f5854r;

    /* JADX INFO: renamed from: s */
    public DescriptorVisibility2 f5855s;

    /* JADX INFO: renamed from: t */
    public TypeConstructor f5856t;

    /* JADX INFO: renamed from: u */
    public List<TypeParameterDescriptor> f5857u;

    /* JADX INFO: renamed from: v */
    public final Collection<KotlinType2> f5858v;

    /* JADX INFO: renamed from: w */
    public final StorageManager f5859w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableClassDescriptor(DeclarationDescriptor declarationDescriptor, ClassKind classKind, boolean z9, boolean z10, Name2 name2, SourceElement sourceElement, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, name2, sourceElement, z10);
        if (declarationDescriptor == null) {
            m6841y0(0);
        }
        if (classKind == null) {
            m6841y0(1);
        }
        if (name2 == null) {
            m6841y0(2);
        }
        if (sourceElement == null) {
            m6841y0(3);
        }
        if (storageManager == null) {
            m6841y0(4);
        }
        this.f5858v = new ArrayList();
        this.f5859w = storageManager;
        this.f5852p = classKind;
        this.f5853q = z9;
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m6841y0(int i9) {
        String str;
        int i10;
        switch (i9) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i9) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i10 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i9) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i9) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i9) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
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
    public void m6842H0() {
        this.f5856t = new ClassTypeConstructorImpl(this, this.f5857u, this.f5858v, this.f5859w);
        Iterator<ClassConstructorDescriptor> it = mo1810g().iterator();
        while (it.hasNext()) {
            ((ClassConstructorDescriptorImpl) it.next()).m6769d1(mo1936r());
        }
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public Set<ClassConstructorDescriptor> mo1810g() {
        Set<ClassConstructorDescriptor> setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m6841y0(13);
        }
        return setEmptySet;
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        return this.f5853q;
    }

    /* JADX INFO: renamed from: J0 */
    public void m6844J0(Modality modality) {
        if (modality == null) {
            m6841y0(6);
        }
        this.f5854r = modality;
    }

    /* JADX INFO: renamed from: K0 */
    public void m6845K0(List<TypeParameterDescriptor> list) {
        if (list == null) {
            m6841y0(14);
        }
        if (this.f5857u == null) {
            this.f5857u = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    /* JADX INFO: renamed from: L0 */
    public void m6846L0(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m6841y0(9);
        }
        this.f5855s = descriptorVisibility2;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor mo1792O() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: P */
    public MemberScope3 mo1793P() {
        MemberScope3.b bVar = MemberScope3.b.f336b;
        if (bVar == null) {
            m6841y0(18);
        }
        return bVar;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: R */
    public ClassDescriptor mo1795R() {
        return null;
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3M6144b = Annotations3.f5341b.m6144b();
        if (annotations3M6144b == null) {
            m6841y0(5);
        }
        return annotations3M6144b;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f5855s;
        if (descriptorVisibility2 == null) {
            m6841y0(10);
        }
        return descriptorVisibility2;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        TypeConstructor typeConstructor = this.f5856t;
        if (typeConstructor == null) {
            m6841y0(11);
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
        ClassKind classKind = this.f5852p;
        if (classKind == null) {
            m6841y0(8);
        }
        return classKind;
    }

    @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        Modality modality = this.f5854r;
        if (modality == null) {
            m6841y0(7);
        }
        return modality;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<ClassDescriptor> mo1814l() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6841y0(19);
        }
        return listEmptyList;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: n0 */
    public MemberScope3 mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m6841y0(16);
        }
        MemberScope3.b bVar = MemberScope3.b.f336b;
        if (bVar == null) {
            m6841y0(17);
        }
        return bVar;
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        List<TypeParameterDescriptor> list = this.f5857u;
        if (list == null) {
            m6841y0(15);
        }
        return list;
    }

    public String toString() {
        return DeclarationDescriptorImpl.m6728n0(this);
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
