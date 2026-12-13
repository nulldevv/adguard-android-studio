package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p016B6.InterfaceC0107a;
import p017B7.LazyScopeAdapter;
import p017B7.MemberScope3;
import p017B7.TypeIntersectionScope;
import p071H7.StorageManager;
import p071H7.storage5;
import p080I7.AbstractTypeConstructor;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.Variance;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.SourceElement;
import p160R6.SupertypeLoopChecker;
import p160R6.TypeParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;
import p457u7.DescriptorEquivalenceForOverrides;
import p497y7.DescriptorUtils2;

/* JADX INFO: renamed from: U6.e, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTypeParameterDescriptor extends DeclarationDescriptorNonRootImpl implements TypeParameterDescriptor {

    /* JADX INFO: renamed from: l */
    public final Variance f5717l;

    /* JADX INFO: renamed from: m */
    public final boolean f5718m;

    /* JADX INFO: renamed from: n */
    public final int f5719n;

    /* JADX INFO: renamed from: o */
    public final storage5<TypeConstructor> f5720o;

    /* JADX INFO: renamed from: p */
    public final storage5<KotlinType4> f5721p;

    /* JADX INFO: renamed from: q */
    public final StorageManager f5722q;

    /* JADX INFO: renamed from: U6.e$a */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class a implements InterfaceC0107a<TypeConstructor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageManager f5723e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SupertypeLoopChecker f5724i;

        public a(StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
            this.f5723e = storageManager;
            this.f5724i = supertypeLoopChecker;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TypeConstructor invoke() {
            return new c(AbstractTypeParameterDescriptor.this, this.f5723e, this.f5724i);
        }
    }

    /* JADX INFO: renamed from: U6.e$b */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class b implements InterfaceC0107a<KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Name2 f5726e;

        /* JADX INFO: renamed from: U6.e$b$a */
        /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
        public class a implements InterfaceC0107a<MemberScope3> {
            public a() {
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MemberScope3 invoke() {
                return TypeIntersectionScope.m448j("Scope for type parameter " + b.this.f5726e.m23597e(), AbstractTypeParameterDescriptor.this.getUpperBounds());
            }
        }

        public b(Name2 name2) {
            this.f5726e = name2;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KotlinType4 invoke() {
            return KotlinTypeFactory.m2535k(TypeAttributes2.f2252i.m2640i(), AbstractTypeParameterDescriptor.this.mo1811h(), Collections.emptyList(), false, new LazyScopeAdapter(new a()));
        }
    }

    /* JADX INFO: renamed from: U6.e$c */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class c extends AbstractTypeConstructor {

        /* JADX INFO: renamed from: d */
        public final SupertypeLoopChecker f5729d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractTypeParameterDescriptor f5730e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractTypeParameterDescriptor abstractTypeParameterDescriptor, StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
            super(storageManager);
            if (storageManager == null) {
                m6715v(0);
            }
            this.f5730e = abstractTypeParameterDescriptor;
            this.f5729d = supertypeLoopChecker;
        }

        /* JADX INFO: renamed from: v */
        private static /* synthetic */ void m6715v(int i9) {
            String str = (i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5 || i9 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5 || i9 == 8) ? 2 : 3];
            switch (i9) {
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
            if (i9 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i9 == 2) {
                objArr[1] = "getParameters";
            } else if (i9 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i9 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i9 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i9 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i9) {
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
            if (i9 != 1 && i9 != 2 && i9 != 3 && i9 != 4 && i9 != 5 && i9 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p080I7.ClassifierBasedTypeConstructor
        /* JADX INFO: renamed from: e */
        public boolean mo2614e(ClassifierDescriptor classifierDescriptor) {
            if (classifierDescriptor == null) {
                m6715v(9);
            }
            return (classifierDescriptor instanceof TypeParameterDescriptor) && DescriptorEquivalenceForOverrides.f21014a.m25268h(this.f5730e, (TypeParameterDescriptor) classifierDescriptor, true);
        }

        @Override // p080I7.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m6715v(2);
            }
            return listEmptyList;
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo1835h() {
            List<KotlinType2> listMo1939I0 = this.f5730e.mo1939I0();
            if (listMo1939I0 == null) {
                m6715v(1);
            }
            return listMo1939I0;
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: i */
        public KotlinType2 mo2615i() {
            return ErrorUtils.m3455d(ErrorTypeKind.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo1836l() {
            SupertypeLoopChecker supertypeLoopChecker = this.f5729d;
            if (supertypeLoopChecker == null) {
                m6715v(5);
            }
            return supertypeLoopChecker;
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: n */
        public KotlinBuiltIns mo2519n() {
            KotlinBuiltIns kotlinBuiltInsM26262j = DescriptorUtils2.m26262j(this.f5730e);
            if (kotlinBuiltInsM26262j == null) {
                m6715v(4);
            }
            return kotlinBuiltInsM26262j;
        }

        @Override // p080I7.ClassifierBasedTypeConstructor, p080I7.TypeConstructor
        /* JADX INFO: renamed from: q */
        public ClassifierDescriptor mo1837q() {
            AbstractTypeParameterDescriptor abstractTypeParameterDescriptor = this.f5730e;
            if (abstractTypeParameterDescriptor == null) {
                m6715v(3);
            }
            return abstractTypeParameterDescriptor;
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: r */
        public boolean mo1838r() {
            return true;
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: s */
        public List<KotlinType2> mo2675s(List<KotlinType2> list) {
            if (list == null) {
                m6715v(7);
            }
            List<KotlinType2> listMo6711G0 = this.f5730e.mo6711G0(list);
            if (listMo6711G0 == null) {
                m6715v(8);
            }
            return listMo6711G0;
        }

        public String toString() {
            return this.f5730e.getName().toString();
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: u */
        public void mo2677u(KotlinType2 kotlinType2) {
            if (kotlinType2 == null) {
                m6715v(6);
            }
            this.f5730e.mo1938H0(kotlinType2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTypeParameterDescriptor(StorageManager storageManager, DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, Variance variance, boolean z9, int i9, SourceElement sourceElement, SupertypeLoopChecker supertypeLoopChecker) {
        super(declarationDescriptor, annotations3, name2, sourceElement);
        if (storageManager == null) {
            m6710E(0);
        }
        if (declarationDescriptor == null) {
            m6710E(1);
        }
        if (annotations3 == null) {
            m6710E(2);
        }
        if (name2 == null) {
            m6710E(3);
        }
        if (variance == null) {
            m6710E(4);
        }
        if (sourceElement == null) {
            m6710E(5);
        }
        if (supertypeLoopChecker == null) {
            m6710E(6);
        }
        this.f5717l = variance;
        this.f5718m = z9;
        this.f5719n = i9;
        this.f5720o = storageManager.mo2302a(new a(storageManager, supertypeLoopChecker));
        this.f5721p = storageManager.mo2302a(new b(name2));
        this.f5722q = storageManager;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6710E(int i9) {
        String str;
        int i10;
        switch (i9) {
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
        switch (i9) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo5791B() {
        return this.f5718m;
    }

    /* JADX INFO: renamed from: G0 */
    public List<KotlinType2> mo6711G0(List<KotlinType2> list) {
        if (list == null) {
            m6710E(12);
        }
        if (list == null) {
            m6710E(13);
        }
        return list;
    }

    /* JADX INFO: renamed from: H0 */
    public abstract void mo1938H0(KotlinType2 kotlinType2);

    /* JADX INFO: renamed from: I0 */
    public abstract List<KotlinType2> mo1939I0();

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo5824d(this, d9);
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: e0 */
    public StorageManager mo5792e0() {
        StorageManager storageManager = this.f5722q;
        if (storageManager == null) {
            m6710E(14);
        }
        return storageManager;
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: f */
    public int mo5793f() {
        return this.f5719n;
    }

    @Override // p160R6.TypeParameterDescriptor
    public List<KotlinType2> getUpperBounds() {
        List<KotlinType2> listMo2520o = ((c) mo1811h()).mo2520o();
        if (listMo2520o == null) {
            m6710E(8);
        }
        return listMo2520o;
    }

    @Override // p160R6.TypeParameterDescriptor, p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public final TypeConstructor mo1811h() {
        TypeConstructor typeConstructorInvoke = this.f5720o.invoke();
        if (typeConstructorInvoke == null) {
            m6710E(9);
        }
        return typeConstructorInvoke;
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: j0 */
    public boolean mo5794j0() {
        return false;
    }

    @Override // p160R6.TypeParameterDescriptor
    /* JADX INFO: renamed from: m */
    public Variance mo5795m() {
        Variance variance = this.f5717l;
        if (variance == null) {
            m6710E(7);
        }
        return variance;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo1936r() {
        KotlinType4 kotlinType4Invoke = this.f5721p.invoke();
        if (kotlinType4Invoke == null) {
            m6710E(10);
        }
        return kotlinType4Invoke;
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo3423a() {
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) super.mo3423a();
        if (typeParameterDescriptor == null) {
            m6710E(11);
        }
        return typeParameterDescriptor;
    }
}
