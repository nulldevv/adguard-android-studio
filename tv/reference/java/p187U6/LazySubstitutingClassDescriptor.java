package p187U6;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p017B7.MemberScope3;
import p017B7.SubstitutingScope;
import p071H7.LockBasedStorageManager;
import p080I7.ClassTypeConstructorImpl;
import p080I7.DescriptorSubstitutor;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributeTranslator2;
import p080I7.TypeConstructor;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitutor;
import p080I7.TypeUtils;
import p080I7.Variance;
import p089J7.KotlinTypeRefiner;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueClassRepresentation;
import p169S6.Annotations3;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: U6.s, reason: use source file name */
/* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {

    /* JADX INFO: renamed from: i */
    public final ModuleAwareClassDescriptor f5827i;

    /* JADX INFO: renamed from: j */
    public final TypeSubstitutor f5828j;

    /* JADX INFO: renamed from: k */
    public TypeSubstitutor f5829k;

    /* JADX INFO: renamed from: l */
    public List<TypeParameterDescriptor> f5830l;

    /* JADX INFO: renamed from: m */
    public List<TypeParameterDescriptor> f5831m;

    /* JADX INFO: renamed from: n */
    public TypeConstructor f5832n;

    /* JADX INFO: renamed from: U6.s$a */
    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    public class a implements Function1<TypeParameterDescriptor, Boolean> {
        public a() {
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(TypeParameterDescriptor typeParameterDescriptor) {
            return Boolean.valueOf(!typeParameterDescriptor.mo5794j0());
        }
    }

    /* JADX INFO: renamed from: U6.s$b */
    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    public class b implements Function1<KotlinType4, KotlinType4> {
        public b() {
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KotlinType4 invoke(KotlinType4 kotlinType4) {
            return LazySubstitutingClassDescriptor.this.m6812J0(kotlinType4);
        }
    }

    public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor moduleAwareClassDescriptor, TypeSubstitutor typeSubstitutor) {
        this.f5827i = moduleAwareClassDescriptor;
        this.f5828j = typeSubstitutor;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m6809y0(int i9) {
        String str = (i9 == 2 || i9 == 3 || i9 == 5 || i9 == 6 || i9 == 8 || i9 == 10 || i9 == 13 || i9 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i9 == 2 || i9 == 3 || i9 == 5 || i9 == 6 || i9 == 8 || i9 == 10 || i9 == 13 || i9 == 23) ? 3 : 2];
        if (i9 == 2) {
            objArr[0] = "typeArguments";
        } else if (i9 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i9 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i9 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i9 == 8) {
            objArr[0] = "typeArguments";
        } else if (i9 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i9 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i9 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i9) {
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
        if (i9 == 2 || i9 == 3 || i9 == 5 || i9 == 6 || i9 == 8 || i9 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i9 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i9 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 2 && i9 != 3 && i9 != 5 && i9 != 6 && i9 != 8 && i9 != 10 && i9 != 13 && i9 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: B0 */
    public MemberScope3 mo5796B0() {
        MemberScope3 memberScope3Mo1815n0 = mo1815n0(DescriptorUtils2.m26267o(DescriptorUtils.m25312g(this.f5827i)));
        if (memberScope3Mo1815n0 == null) {
            m6809y0(12);
        }
        return memberScope3Mo1815n0;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return this.f5827i.mo1786C0();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: D */
    public MemberScope3 mo5797D(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m6809y0(10);
        }
        MemberScope3 memberScope3Mo3391E = mo3391E(typeSubstitution3, DescriptorUtils2.m26267o(DescriptorUtils.m25312g(this)));
        if (memberScope3Mo3391E == null) {
            m6809y0(11);
        }
        return memberScope3Mo3391E;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo1787D0() {
        List<ReceiverParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6809y0(17);
        }
        return listEmptyList;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: E */
    public MemberScope3 mo3391E(TypeSubstitution3 typeSubstitution3, KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution3 == null) {
            m6809y0(5);
        }
        if (kotlinTypeRefiner == null) {
            m6809y0(6);
        }
        MemberScope3 memberScope3Mo3391E = this.f5827i.mo3391E(typeSubstitution3, kotlinTypeRefiner);
        if (!this.f5828j.m2773k()) {
            return new SubstitutingScope(memberScope3Mo3391E, m6810H0());
        }
        if (memberScope3Mo3391E == null) {
            m6809y0(7);
        }
        return memberScope3Mo3391E;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo1788E0() {
        return this.f5827i.mo1788E0();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public ReceiverParameterDescriptor mo5798F0() {
        throw new UnsupportedOperationException();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: G */
    public boolean mo1789G() {
        return this.f5827i.mo1789G();
    }

    /* JADX INFO: renamed from: H0 */
    public final TypeSubstitutor m6810H0() {
        if (this.f5829k == null) {
            if (this.f5828j.m2773k()) {
                this.f5829k = this.f5828j;
            } else {
                List<TypeParameterDescriptor> parameters = this.f5827i.mo1811h().getParameters();
                this.f5830l = new ArrayList(parameters.size());
                this.f5829k = DescriptorSubstitutor.m2794b(parameters, this.f5828j.m2772j(), this, this.f5830l);
                this.f5831m = _Collections.m21919i0(this.f5830l, new a());
            }
        }
        return this.f5829k;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return this.f5827i.mo1790I();
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1933c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6809y0(23);
        }
        return typeSubstitutor.m2773k() ? this : new LazySubstitutingClassDescriptor(this, TypeSubstitutor.m2768h(typeSubstitutor.m2772j(), m6810H0().m2772j()));
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        return this.f5827i.mo1791J();
    }

    /* JADX INFO: renamed from: J0 */
    public final KotlinType4 m6812J0(KotlinType4 kotlinType4) {
        return (kotlinType4 == null || this.f5828j.m2773k()) ? kotlinType4 : (KotlinType4) m6810H0().m2776p(kotlinType4, Variance.INVARIANT);
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo5828j(this, d9);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor mo1792O() {
        return this.f5827i.mo1792O();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: P */
    public MemberScope3 mo1793P() {
        MemberScope3 memberScope3Mo1793P = this.f5827i.mo1793P();
        if (memberScope3Mo1793P == null) {
            m6809y0(15);
        }
        return memberScope3Mo1793P;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: R */
    public ClassDescriptor mo1795R() {
        return this.f5827i.mo1795R();
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        DeclarationDescriptor declarationDescriptorMo1806b = this.f5827i.mo1806b();
        if (declarationDescriptorMo1806b == null) {
            m6809y0(22);
        }
        return declarationDescriptorMo1806b;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo1810g() {
        Collection<ClassConstructorDescriptor> collectionMo1810g = this.f5827i.mo1810g();
        ArrayList arrayList = new ArrayList(collectionMo1810g.size());
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionMo1810g) {
            arrayList.add(((ClassConstructorDescriptor) classConstructorDescriptor.mo3396s().mo3405g(classConstructorDescriptor.mo3423a()).mo3403e(classConstructorDescriptor.mo1813k()).mo3401c(classConstructorDescriptor.getVisibility()).mo3416r(classConstructorDescriptor.mo3439j()).mo3410l(false).build()).mo1933c(m6810H0()));
        }
        return arrayList;
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations = this.f5827i.getAnnotations();
        if (annotations == null) {
            m6809y0(19);
        }
        return annotations;
    }

    @Override // p160R6.Named2
    public Name2 getName() {
        Name2 name = this.f5827i.getName();
        if (name == null) {
            m6809y0(20);
        }
        return name;
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = SourceElement.f5097a;
        if (sourceElement == null) {
            m6809y0(29);
        }
        return sourceElement;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 visibility = this.f5827i.getVisibility();
        if (visibility == null) {
            m6809y0(27);
        }
        return visibility;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        TypeConstructor typeConstructorMo1811h = this.f5827i.mo1811h();
        if (this.f5828j.m2773k()) {
            if (typeConstructorMo1811h == null) {
                m6809y0(0);
            }
            return typeConstructorMo1811h;
        }
        if (this.f5832n == null) {
            TypeSubstitutor typeSubstitutorM6810H0 = m6810H0();
            Collection<KotlinType2> collectionMo2520o = typeConstructorMo1811h.mo2520o();
            ArrayList arrayList = new ArrayList(collectionMo2520o.size());
            Iterator<KotlinType2> it = collectionMo2520o.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorM6810H0.m2776p(it.next(), Variance.INVARIANT));
            }
            this.f5832n = new ClassTypeConstructorImpl(this, this.f5830l, arrayList, LockBasedStorageManager.f1949e);
        }
        TypeConstructor typeConstructor = this.f5832n;
        if (typeConstructor == null) {
            m6809y0(1);
        }
        return typeConstructor;
    }

    @Override // p160R6.MemberDescriptor
    public boolean isExternal() {
        return this.f5827i.isExternal();
    }

    @Override // p160R6.ClassDescriptor
    public boolean isInline() {
        return this.f5827i.isInline();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo1812j() {
        ClassKind classKindMo1812j = this.f5827i.mo1812j();
        if (classKindMo1812j == null) {
            m6809y0(25);
        }
        return classKindMo1812j;
    }

    @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        Modality modalityMo1813k = this.f5827i.mo1813k();
        if (modalityMo1813k == null) {
            m6809y0(26);
        }
        return modalityMo1813k;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<ClassDescriptor> mo1814l() {
        Collection<ClassDescriptor> collectionMo1814l = this.f5827i.mo1814l();
        if (collectionMo1814l == null) {
            m6809y0(31);
        }
        return collectionMo1814l;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: n0 */
    public MemberScope3 mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m6809y0(13);
        }
        MemberScope3 memberScope3Mo1815n0 = this.f5827i.mo1815n0(kotlinTypeRefiner);
        if (!this.f5828j.m2773k()) {
            return new SubstitutingScope(memberScope3Mo1815n0, m6810H0());
        }
        if (memberScope3Mo1815n0 == null) {
            m6809y0(14);
        }
        return memberScope3Mo1815n0;
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo1936r() {
        KotlinType4 kotlinType4M2535k = KotlinTypeFactory.m2535k(TypeAttributeTranslator2.f2324a.mo2625a(getAnnotations(), null, null), mo1811h(), TypeUtils.m2802g(mo1811h().getParameters()), false, mo5796B0());
        if (kotlinType4M2535k == null) {
            m6809y0(16);
        }
        return kotlinType4M2535k;
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        m6810H0();
        List<TypeParameterDescriptor> list = this.f5831m;
        if (list == null) {
            m6809y0(30);
        }
        return list;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: v */
    public boolean mo1817v() {
        return this.f5827i.mo1817v();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: w0 */
    public MemberScope3 mo5799w0() {
        MemberScope3 memberScope3Mo5799w0 = this.f5827i.mo5799w0();
        if (memberScope3Mo5799w0 == null) {
            m6809y0(28);
        }
        return memberScope3Mo5799w0;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: x0 */
    public ValueClassRepresentation<KotlinType4> mo1818x0() {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo1818x0 = this.f5827i.mo1818x0();
        if (valueClassRepresentationMo1818x0 == null) {
            return null;
        }
        return valueClassRepresentationMo1818x0.m5808c(new b());
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: z */
    public boolean mo1819z() {
        return this.f5827i.mo1819z();
    }

    @Override // p187U6.ModuleAwareClassDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo3423a() {
        ClassDescriptor classDescriptorMo3423a = this.f5827i.mo3423a();
        if (classDescriptorMo3423a == null) {
            m6809y0(21);
        }
        return classDescriptorMo3423a;
    }
}
