package p128M7;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p009A8.ClassTypeConstructorImpl;
import p009A8.DescriptorSubstitutor;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributeTranslator2;
import p009A8.TypeConstructor;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitutor;
import p009A8.TypeUtils;
import p009A8.Variance;
import p019B8.KotlinTypeRefiner;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueClassRepresentation;
import p108K7.Annotations3;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p489t8.MemberScope3;
import p489t8.SubstitutingScope;
import p553z8.LockBasedStorageManager;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: M7.s, reason: use source file name */
/* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {

    /* JADX INFO: renamed from: i */
    public final ModuleAwareClassDescriptor f7024i;

    /* JADX INFO: renamed from: j */
    public final TypeSubstitutor f7025j;

    /* JADX INFO: renamed from: k */
    public TypeSubstitutor f7026k;

    /* JADX INFO: renamed from: l */
    public List<TypeParameterDescriptor> f7027l;

    /* JADX INFO: renamed from: m */
    public List<TypeParameterDescriptor> f7028m;

    /* JADX INFO: renamed from: n */
    public TypeConstructor f7029n;

    /* JADX INFO: renamed from: M7.s$a */
    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    public class a implements Function1<TypeParameterDescriptor, Boolean> {
        public a() {
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(TypeParameterDescriptor typeParameterDescriptor) {
            return Boolean.valueOf(!typeParameterDescriptor.mo6910g0());
        }
    }

    /* JADX INFO: renamed from: M7.s$b */
    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    public class b implements Function1<KotlinType4, KotlinType4> {
        public b() {
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KotlinType4 invoke(KotlinType4 kotlinType4) {
            return LazySubstitutingClassDescriptor.this.m8120J0(kotlinType4);
        }
    }

    public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor moduleAwareClassDescriptor, TypeSubstitutor typeSubstitutor) {
        this.f7024i = moduleAwareClassDescriptor;
        this.f7025j = typeSubstitutor;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX INFO: renamed from: A0 */
    private static /* synthetic */ void m8116A0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo4420B() {
        return this.f7024i.mo4420B();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo6913D0() {
        List<ReceiverParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8116A0(17);
        }
        return listEmptyList;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo4421E0() {
        return this.f7024i.mo4421E0();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public ReceiverParameterDescriptor mo6914F0() {
        throw new UnsupportedOperationException();
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: G */
    public MemberScope3 mo1393G(TypeSubstitution3 typeSubstitution3, KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution3 == null) {
            m8116A0(5);
        }
        if (kotlinTypeRefiner == null) {
            m8116A0(6);
        }
        MemberScope3 memberScope3Mo1393G = this.f7024i.mo1393G(typeSubstitution3, kotlinTypeRefiner);
        if (!this.f7025j.m546k()) {
            return new SubstitutingScope(memberScope3Mo1393G, m8118H0());
        }
        if (memberScope3Mo1393G == null) {
            m8116A0(7);
        }
        return memberScope3Mo1393G;
    }

    /* JADX INFO: renamed from: H0 */
    public final TypeSubstitutor m8118H0() {
        if (this.f7026k == null) {
            if (this.f7025j.m546k()) {
                this.f7026k = this.f7025j;
            } else {
                List<TypeParameterDescriptor> parameters = this.f7024i.mo4437h().getParameters();
                this.f7027l = new ArrayList(parameters.size());
                this.f7026k = DescriptorSubstitutor.m567b(parameters, this.f7025j.m545j(), this, this.f7027l);
                this.f7028m = _Collections.m28209h0(this.f7027l, new a());
            }
        }
        return this.f7026k;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo4422I() {
        return this.f7024i.mo4422I();
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1395c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m8116A0(23);
        }
        return typeSubstitutor.m546k() ? this : new LazySubstitutingClassDescriptor(this, TypeSubstitutor.m541h(typeSubstitutor.m545j(), m8118H0().m545j()));
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return this.f7024i.mo1436J();
    }

    /* JADX INFO: renamed from: J0 */
    public final KotlinType4 m8120J0(KotlinType4 kotlinType4) {
        return (kotlinType4 == null || this.f7025j.m546k()) ? kotlinType4 : (KotlinType4) m8118H0().m549p(kotlinType4, Variance.INVARIANT);
    }

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: K */
    public boolean mo4423K() {
        return this.f7024i.mo4423K();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: N */
    public ClassConstructorDescriptor mo4424N() {
        return this.f7024i.mo4424N();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public MemberScope3 mo4426O() {
        MemberScope3 memberScope3Mo4426O = this.f7024i.mo4426O();
        if (memberScope3Mo4426O == null) {
            m8116A0(15);
        }
        return memberScope3Mo4426O;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: Q */
    public ClassDescriptor mo4429Q() {
        return this.f7024i.mo4429Q();
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        DeclarationDescriptor declarationDescriptorMo1427b = this.f7024i.mo1427b();
        if (declarationDescriptorMo1427b == null) {
            m8116A0(22);
        }
        return declarationDescriptorMo1427b;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo4436g() {
        Collection<ClassConstructorDescriptor> collectionMo4436g = this.f7024i.mo4436g();
        ArrayList arrayList = new ArrayList(collectionMo4436g.size());
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionMo4436g) {
            arrayList.add(((ClassConstructorDescriptor) classConstructorDescriptor.mo1401s().mo1420r(classConstructorDescriptor.mo7899H0()).mo1419q(classConstructorDescriptor.mo1448k()).mo1413k(classConstructorDescriptor.getVisibility()).mo1409g(classConstructorDescriptor.mo1446j()).mo1411i(false).build()).mo1395c(m8118H0()));
        }
        return arrayList;
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations = this.f7024i.getAnnotations();
        if (annotations == null) {
            m8116A0(19);
        }
        return annotations;
    }

    @Override // p098J7.Named2
    public Name2 getName() {
        Name2 name = this.f7024i.getName();
        if (name == null) {
            m8116A0(20);
        }
        return name;
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = SourceElement.f5860a;
        if (sourceElement == null) {
            m8116A0(29);
        }
        return sourceElement;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 visibility = this.f7024i.getVisibility();
        if (visibility == null) {
            m8116A0(27);
        }
        return visibility;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        TypeConstructor typeConstructorMo4437h = this.f7024i.mo4437h();
        if (this.f7025j.m546k()) {
            if (typeConstructorMo4437h == null) {
                m8116A0(0);
            }
            return typeConstructorMo4437h;
        }
        if (this.f7029n == null) {
            TypeSubstitutor typeSubstitutorM8118H0 = m8118H0();
            Collection<KotlinType2> collectionMo288p = typeConstructorMo4437h.mo288p();
            ArrayList arrayList = new ArrayList(collectionMo288p.size());
            Iterator<KotlinType2> it = collectionMo288p.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorM8118H0.m549p(it.next(), Variance.INVARIANT));
            }
            this.f7029n = new ClassTypeConstructorImpl(this, this.f7027l, arrayList, LockBasedStorageManager.f42524e);
        }
        TypeConstructor typeConstructor = this.f7029n;
        if (typeConstructor == null) {
            m8116A0(1);
        }
        return typeConstructor;
    }

    @Override // p098J7.MemberDescriptor
    public boolean isExternal() {
        return this.f7024i.isExternal();
    }

    @Override // p098J7.ClassDescriptor
    public boolean isInline() {
        return this.f7024i.isInline();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo4438j() {
        ClassKind classKindMo4438j = this.f7024i.mo4438j();
        if (classKindMo4438j == null) {
            m8116A0(25);
        }
        return classKindMo4438j;
    }

    @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        Modality modalityMo1448k = this.f7024i.mo1448k();
        if (modalityMo1448k == null) {
            m8116A0(26);
        }
        return modalityMo1448k;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: m */
    public Collection<ClassDescriptor> mo4439m() {
        Collection<ClassDescriptor> collectionMo4439m = this.f7024i.mo4439m();
        if (collectionMo4439m == null) {
            m8116A0(31);
        }
        return collectionMo4439m;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo6943a(this, d10);
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo6912r() {
        KotlinType4 kotlinType4M305k = KotlinTypeFactory.m305k(TypeAttributeTranslator2.f407a.mo396a(getAnnotations(), null, null), mo4437h(), TypeUtils.m575g(mo4437h().getParameters()), false, mo6917x0());
        if (kotlinType4M305k == null) {
            m8116A0(16);
        }
        return kotlinType4M305k;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: s0 */
    public MemberScope3 mo6915s0() {
        MemberScope3 memberScope3Mo6915s0 = this.f7024i.mo6915s0();
        if (memberScope3Mo6915s0 == null) {
            m8116A0(28);
        }
        return memberScope3Mo6915s0;
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        m8118H0();
        List<TypeParameterDescriptor> list = this.f7028m;
        if (list == null) {
            m8116A0(30);
        }
        return list;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: t0 */
    public ValueClassRepresentation<KotlinType4> mo4441t0() {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo4441t0 = this.f7024i.mo4441t0();
        if (valueClassRepresentationMo4441t0 == null) {
            return null;
        }
        return valueClassRepresentationMo4441t0.m6929c(new b());
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: u0 */
    public MemberScope3 mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m8116A0(13);
        }
        MemberScope3 memberScope3Mo4442u0 = this.f7024i.mo4442u0(kotlinTypeRefiner);
        if (!this.f7025j.m546k()) {
            return new SubstitutingScope(memberScope3Mo4442u0, m8118H0());
        }
        if (memberScope3Mo4442u0 == null) {
            m8116A0(14);
        }
        return memberScope3Mo4442u0;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: w */
    public boolean mo4443w() {
        return this.f7024i.mo4443w();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: x */
    public MemberScope3 mo6916x(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m8116A0(10);
        }
        MemberScope3 memberScope3Mo1393G = mo1393G(typeSubstitution3, DescriptorUtils2.m37642o(DescriptorUtils.m35185g(this)));
        if (memberScope3Mo1393G == null) {
            m8116A0(11);
        }
        return memberScope3Mo1393G;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: x0 */
    public MemberScope3 mo6917x0() {
        MemberScope3 memberScope3Mo4442u0 = mo4442u0(DescriptorUtils2.m37642o(DescriptorUtils.m35185g(this.f7024i)));
        if (memberScope3Mo4442u0 == null) {
            m8116A0(12);
        }
        return memberScope3Mo4442u0;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return this.f7024i.mo1451y0();
    }

    @Override // p128M7.ModuleAwareClassDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo7899H0() {
        ClassDescriptor classDescriptorMo1426a = this.f7024i.mo7899H0();
        if (classDescriptorMo1426a == null) {
            m8116A0(21);
        }
        return classDescriptorMo1426a;
    }
}
