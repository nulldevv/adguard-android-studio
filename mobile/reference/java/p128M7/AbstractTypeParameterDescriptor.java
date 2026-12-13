package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p009A8.AbstractTypeConstructor;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.Variance;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.SourceElement;
import p098J7.SupertypeLoopChecker;
import p098J7.TypeParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;
import p412m8.DescriptorEquivalenceForOverrides;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.LazyScopeAdapter;
import p489t8.MemberScope3;
import p489t8.TypeIntersectionScope;
import p553z8.StorageManager;
import p553z8.storage5;

/* JADX INFO: renamed from: M7.e, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTypeParameterDescriptor extends DeclarationDescriptorNonRootImpl implements TypeParameterDescriptor {

    /* JADX INFO: renamed from: l */
    public final Variance f6914l;

    /* JADX INFO: renamed from: m */
    public final boolean f6915m;

    /* JADX INFO: renamed from: n */
    public final int f6916n;

    /* JADX INFO: renamed from: o */
    public final storage5<TypeConstructor> f6917o;

    /* JADX INFO: renamed from: p */
    public final storage5<KotlinType4> f6918p;

    /* JADX INFO: renamed from: q */
    public final StorageManager f6919q;

    /* JADX INFO: renamed from: M7.e$a */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class a implements InterfaceC10177a<TypeConstructor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageManager f6920e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SupertypeLoopChecker f6921i;

        public a(StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
            this.f6920e = storageManager;
            this.f6921i = supertypeLoopChecker;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TypeConstructor invoke() {
            return new c(AbstractTypeParameterDescriptor.this, this.f6920e, this.f6921i);
        }
    }

    /* JADX INFO: renamed from: M7.e$b */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class b implements InterfaceC10177a<KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Name2 f6923e;

        /* JADX INFO: renamed from: M7.e$b$a */
        /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
        public class a implements InterfaceC10177a<MemberScope3> {
            public a() {
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MemberScope3 invoke() {
                return TypeIntersectionScope.m38236j("Scope for type parameter " + b.this.f6923e.m29900d(), AbstractTypeParameterDescriptor.this.getUpperBounds());
            }
        }

        public b(Name2 name2) {
            this.f6923e = name2;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KotlinType4 invoke() {
            return KotlinTypeFactory.m305k(TypeAttributes2.f335i.m411i(), AbstractTypeParameterDescriptor.this.mo4437h(), Collections.emptyList(), false, new LazyScopeAdapter(new a()));
        }
    }

    /* JADX INFO: renamed from: M7.e$c */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class c extends AbstractTypeConstructor {

        /* JADX INFO: renamed from: d */
        public final SupertypeLoopChecker f6926d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractTypeParameterDescriptor f6927e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractTypeParameterDescriptor abstractTypeParameterDescriptor, StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
            super(storageManager);
            if (storageManager == null) {
                m8020v(0);
            }
            this.f6927e = abstractTypeParameterDescriptor;
            this.f6926d = supertypeLoopChecker;
        }

        /* JADX INFO: renamed from: v */
        private static /* synthetic */ void m8020v(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p009A8.ClassifierBasedTypeConstructor
        /* JADX INFO: renamed from: e */
        public boolean mo384e(ClassifierDescriptor classifierDescriptor) {
            if (classifierDescriptor == null) {
                m8020v(9);
            }
            return (classifierDescriptor instanceof TypeParameterDescriptor) && DescriptorEquivalenceForOverrides.f37440a.m35141h(this.f6927e, (TypeParameterDescriptor) classifierDescriptor, true);
        }

        @Override // p009A8.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m8020v(2);
            }
            return listEmptyList;
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo444h() {
            List<KotlinType2> listMo7979I0 = this.f6927e.mo7979I0();
            if (listMo7979I0 == null) {
                m8020v(1);
            }
            return listMo7979I0;
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: i */
        public KotlinType2 mo385i() {
            return ErrorUtils.m1470d(ErrorTypeKind.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo446l() {
            SupertypeLoopChecker supertypeLoopChecker = this.f6926d;
            if (supertypeLoopChecker == null) {
                m8020v(5);
            }
            return supertypeLoopChecker;
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: n */
        public List<KotlinType2> mo448n(List<KotlinType2> list) {
            if (list == null) {
                m8020v(7);
            }
            List<KotlinType2> listMo8016G0 = this.f6927e.mo8016G0(list);
            if (listMo8016G0 == null) {
                m8020v(8);
            }
            return listMo8016G0;
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: o */
        public KotlinBuiltIns mo287o() {
            KotlinBuiltIns kotlinBuiltInsM37637j = DescriptorUtils2.m37637j(this.f6927e);
            if (kotlinBuiltInsM37637j == null) {
                m8020v(4);
            }
            return kotlinBuiltInsM37637j;
        }

        @Override // p009A8.ClassifierBasedTypeConstructor, p009A8.TypeConstructor
        /* JADX INFO: renamed from: r */
        public ClassifierDescriptor mo290r() {
            AbstractTypeParameterDescriptor abstractTypeParameterDescriptor = this.f6927e;
            if (abstractTypeParameterDescriptor == null) {
                m8020v(3);
            }
            return abstractTypeParameterDescriptor;
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: s */
        public boolean mo291s() {
            return true;
        }

        public String toString() {
            return this.f6927e.getName().toString();
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: u */
        public void mo450u(KotlinType2 kotlinType2) {
            if (kotlinType2 == null) {
                m8020v(6);
            }
            this.f6927e.mo7978H0(kotlinType2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTypeParameterDescriptor(StorageManager storageManager, DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, Variance variance, boolean z9, int i10, SourceElement sourceElement, SupertypeLoopChecker supertypeLoopChecker) {
        super(declarationDescriptor, annotations3, name2, sourceElement);
        if (storageManager == null) {
            m8015G(0);
        }
        if (declarationDescriptor == null) {
            m8015G(1);
        }
        if (annotations3 == null) {
            m8015G(2);
        }
        if (name2 == null) {
            m8015G(3);
        }
        if (variance == null) {
            m8015G(4);
        }
        if (sourceElement == null) {
            m8015G(5);
        }
        if (supertypeLoopChecker == null) {
            m8015G(6);
        }
        this.f6914l = variance;
        this.f6915m = z9;
        this.f6916n = i10;
        this.f6917o = storageManager.mo40849f(new a(storageManager, supertypeLoopChecker));
        this.f6918p = storageManager.mo40849f(new b(name2));
        this.f6919q = storageManager;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m8015G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: D */
    public boolean mo6907D() {
        return this.f6915m;
    }

    /* JADX INFO: renamed from: G0 */
    public List<KotlinType2> mo8016G0(List<KotlinType2> list) {
        if (list == null) {
            m8015G(12);
        }
        if (list == null) {
            m8015G(13);
        }
        return list;
    }

    /* JADX INFO: renamed from: H0 */
    public abstract void mo7978H0(KotlinType2 kotlinType2);

    /* JADX INFO: renamed from: I0 */
    public abstract List<KotlinType2> mo7979I0();

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: b0 */
    public StorageManager mo6908b0() {
        StorageManager storageManager = this.f6919q;
        if (storageManager == null) {
            m8015G(14);
        }
        return storageManager;
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: f */
    public int mo6909f() {
        return this.f6916n;
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: g0 */
    public boolean mo6910g0() {
        return false;
    }

    @Override // p098J7.TypeParameterDescriptor
    public List<KotlinType2> getUpperBounds() {
        List<KotlinType2> listMo288p = ((c) mo4437h()).mo288p();
        if (listMo288p == null) {
            m8015G(8);
        }
        return listMo288p;
    }

    @Override // p098J7.TypeParameterDescriptor, p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public final TypeConstructor mo4437h() {
        TypeConstructor typeConstructorInvoke = this.f6917o.invoke();
        if (typeConstructorInvoke == null) {
            m8015G(9);
        }
        return typeConstructorInvoke;
    }

    @Override // p098J7.TypeParameterDescriptor
    /* JADX INFO: renamed from: n */
    public Variance mo6911n() {
        Variance variance = this.f6914l;
        if (variance == null) {
            m8015G(7);
        }
        return variance;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo6945d(this, d10);
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo6912r() {
        KotlinType4 kotlinType4Invoke = this.f6918p.invoke();
        if (kotlinType4Invoke == null) {
            m8015G(10);
        }
        return kotlinType4Invoke;
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo1426a() {
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) super.mo1426a();
        if (typeParameterDescriptor == null) {
            m8015G(11);
        }
        return typeParameterDescriptor;
    }
}
