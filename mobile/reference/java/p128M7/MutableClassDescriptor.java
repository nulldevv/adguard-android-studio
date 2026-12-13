package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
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
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueClassRepresentation;
import p108K7.Annotations3;
import p368i8.Name2;
import p489t8.MemberScope3;
import p553z8.StorageManager;

/* JADX INFO: renamed from: M7.y, reason: use source file name */
/* JADX INFO: compiled from: MutableClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class MutableClassDescriptor extends ClassDescriptorBase {

    /* JADX INFO: renamed from: p */
    public final ClassKind f7049p;

    /* JADX INFO: renamed from: q */
    public final boolean f7050q;

    /* JADX INFO: renamed from: r */
    public Modality f7051r;

    /* JADX INFO: renamed from: s */
    public DescriptorVisibility2 f7052s;

    /* JADX INFO: renamed from: t */
    public TypeConstructor f7053t;

    /* JADX INFO: renamed from: u */
    public List<TypeParameterDescriptor> f7054u;

    /* JADX INFO: renamed from: v */
    public final Collection<KotlinType2> f7055v;

    /* JADX INFO: renamed from: w */
    public final StorageManager f7056w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableClassDescriptor(DeclarationDescriptor declarationDescriptor, ClassKind classKind, boolean z9, boolean z10, Name2 name2, SourceElement sourceElement, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, name2, sourceElement, z10);
        if (declarationDescriptor == null) {
            m8149A0(0);
        }
        if (classKind == null) {
            m8149A0(1);
        }
        if (name2 == null) {
            m8149A0(2);
        }
        if (sourceElement == null) {
            m8149A0(3);
        }
        if (storageManager == null) {
            m8149A0(4);
        }
        this.f7055v = new ArrayList();
        this.f7056w = storageManager;
        this.f7049p = classKind;
        this.f7050q = z9;
    }

    /* JADX INFO: renamed from: A0 */
    private static /* synthetic */ void m8149A0(int i10) {
        String str;
        int i11;
        switch (i10) {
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
        switch (i10) {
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
                i11 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
    public void m8150H0() {
        this.f7053t = new ClassTypeConstructorImpl(this, this.f7054u, this.f7055v, this.f7056w);
        Iterator<ClassConstructorDescriptor> it = mo4436g().iterator();
        while (it.hasNext()) {
            ((ClassConstructorDescriptorImpl) it.next()).m8077d1(mo6912r());
        }
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo4422I() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public Set<ClassConstructorDescriptor> mo4436g() {
        Set<ClassConstructorDescriptor> setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m8149A0(13);
        }
        return setEmptySet;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return false;
    }

    /* JADX INFO: renamed from: J0 */
    public void m8152J0(Modality modality) {
        if (modality == null) {
            m8149A0(6);
        }
        this.f7051r = modality;
    }

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: K */
    public boolean mo4423K() {
        return this.f7050q;
    }

    /* JADX INFO: renamed from: K0 */
    public void m8153K0(List<TypeParameterDescriptor> list) {
        if (list == null) {
            m8149A0(14);
        }
        if (this.f7054u == null) {
            this.f7054u = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    /* JADX INFO: renamed from: L0 */
    public void m8154L0(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m8149A0(9);
        }
        this.f7052s = descriptorVisibility2;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: N */
    public ClassConstructorDescriptor mo4424N() {
        return null;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public MemberScope3 mo4426O() {
        MemberScope3.b bVar = MemberScope3.b.f40053b;
        if (bVar == null) {
            m8149A0(18);
        }
        return bVar;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: Q */
    public ClassDescriptor mo4429Q() {
        return null;
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3M7218b = Annotations3.f6132a.m7218b();
        if (annotations3M7218b == null) {
            m8149A0(5);
        }
        return annotations3M7218b;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f7052s;
        if (descriptorVisibility2 == null) {
            m8149A0(10);
        }
        return descriptorVisibility2;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        TypeConstructor typeConstructor = this.f7053t;
        if (typeConstructor == null) {
            m8149A0(11);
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
        ClassKind classKind = this.f7049p;
        if (classKind == null) {
            m8149A0(8);
        }
        return classKind;
    }

    @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        Modality modality = this.f7051r;
        if (modality == null) {
            m8149A0(7);
        }
        return modality;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: m */
    public Collection<ClassDescriptor> mo4439m() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8149A0(19);
        }
        return listEmptyList;
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        List<TypeParameterDescriptor> list = this.f7054u;
        if (list == null) {
            m8149A0(15);
        }
        return list;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: t0 */
    public ValueClassRepresentation<KotlinType4> mo4441t0() {
        return null;
    }

    public String toString() {
        return DeclarationDescriptorImpl.m8034u0(this);
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: u0 */
    public MemberScope3 mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m8149A0(16);
        }
        MemberScope3.b bVar = MemberScope3.b.f40053b;
        if (bVar == null) {
            m8149A0(17);
        }
        return bVar;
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
