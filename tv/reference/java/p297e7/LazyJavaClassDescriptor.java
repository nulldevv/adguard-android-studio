package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.InnerClassesScopeWrapper;
import p017B7.MemberScope3;
import p044E7.ErrorReporter;
import p070H6.PrimitiveRanges2;
import p071H7.storage5;
import p080I7.AbstractClassTypeConstructor;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeProjectionImpl;
import p080I7.TypeUsage;
import p080I7.Variance;
import p089J7.KotlinTypeRefiner;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p151Q6.mappingUtil;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.NotFoundClasses;
import p160R6.ScopesHolderForClass;
import p160R6.SupertypeLoopChecker;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueClassRepresentation;
import p160R6.Visibility2;
import p160R6.typeParameterUtils3;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p170S7.collections;
import p187U6.ClassDescriptorBase;
import p232Z6.LookupLocation3;
import p242a7.FakePureImplementationsProvider;
import p242a7.JavaDescriptorVisibilities;
import p242a7.JvmAnnotationNames;
import p242a7.utils5;
import p256b7.JavaResolverCache;
import p266c7.JavaClassDescriptor;
import p287d7.LazyJavaAnnotations2;
import p287d7.context3;
import p287d7.context6;
import p307f7.JavaTypeAttributes;
import p307f7.JavaTypeAttributes2;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5548y;
import p327h7.javaTypes4;
import p327h7.javaTypes6;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.PrimitiveIterators;
import p386n6.Sets2;
import p386n6._Collections;
import p416q6.Comparisons3;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNamesUtil;
import p477w7.C7399v;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e7.f, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor {

    /* JADX INFO: renamed from: F */
    public static final a f12955F = new a(null);

    /* JADX INFO: renamed from: G */
    public static final Set<String> f12956G = Sets2.m22034i("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");

    /* JADX INFO: renamed from: A */
    public final ScopesHolderForClass<LazyJavaClassMemberScope> f12957A;

    /* JADX INFO: renamed from: B */
    public final InnerClassesScopeWrapper f12958B;

    /* JADX INFO: renamed from: C */
    public final LazyJavaStaticClassScope f12959C;

    /* JADX INFO: renamed from: D */
    public final Annotations3 f12960D;

    /* JADX INFO: renamed from: E */
    public final storage5<List<TypeParameterDescriptor>> f12961E;

    /* JADX INFO: renamed from: p */
    public final context6 f12962p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC5530g f12963q;

    /* JADX INFO: renamed from: r */
    public final ClassDescriptor f12964r;

    /* JADX INFO: renamed from: s */
    public final context6 f12965s;

    /* JADX INFO: renamed from: t */
    public final Lazy5 f12966t;

    /* JADX INFO: renamed from: u */
    public final ClassKind f12967u;

    /* JADX INFO: renamed from: v */
    public final Modality f12968v;

    /* JADX INFO: renamed from: w */
    public final Visibility2 f12969w;

    /* JADX INFO: renamed from: x */
    public final boolean f12970x;

    /* JADX INFO: renamed from: y */
    public final b f12971y;

    /* JADX INFO: renamed from: z */
    public final LazyJavaClassMemberScope f12972z;

    /* JADX INFO: renamed from: e7.f$a */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: e7.f$b */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public final class b extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d */
        public final storage5<List<TypeParameterDescriptor>> f12973d;

        /* JADX INFO: renamed from: e7.f$b$a */
        /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends TypeParameterDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LazyJavaClassDescriptor f12975e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
                super(0);
                this.f12975e = lazyJavaClassDescriptor;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends TypeParameterDescriptor> invoke() {
                return typeParameterUtils3.m5804d(this.f12975e);
            }
        }

        public b() {
            super(LazyJavaClassDescriptor.this.f12965s.m14416e());
            this.f12973d = LazyJavaClassDescriptor.this.f12965s.m14416e().mo2302a(new a(LazyJavaClassDescriptor.this));
        }

        @Override // p080I7.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return this.f12973d.invoke();
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo1835h() {
            Collection<javaTypes4> collectionMo7763o = LazyJavaClassDescriptor.this.m14573M0().mo7763o();
            ArrayList arrayList = new ArrayList(collectionMo7763o.size());
            ArrayList<javaTypes6> arrayList2 = new ArrayList(0);
            KotlinType2 kotlinType2M14578x = m14578x();
            Iterator<javaTypes4> it = collectionMo7763o.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                javaTypes4 next = it.next();
                KotlinType2 kotlinType2M15747h = LazyJavaClassDescriptor.this.f12965s.m14412a().m14393r().m15747h(LazyJavaClassDescriptor.this.f12965s.m14418g().m14959o(next, JavaTypeAttributes2.m14944b(TypeUsage.SUPERTYPE, false, false, null, 7, null)), LazyJavaClassDescriptor.this.f12965s);
                if (kotlinType2M15747h.mo2485J0().mo1839w() instanceof NotFoundClasses.b) {
                    arrayList2.add(next);
                }
                if (!Intrinsics.m19854a(kotlinType2M15747h.mo2485J0(), kotlinType2M14578x != null ? kotlinType2M14578x.mo2485J0() : null) && !KotlinBuiltIns.m4872b0(kotlinType2M15747h)) {
                    arrayList.add(kotlinType2M15747h);
                }
            }
            ClassDescriptor classDescriptor = LazyJavaClassDescriptor.this.f12964r;
            collections.m6154a(arrayList, classDescriptor != null ? mappingUtil.m5625a(classDescriptor, LazyJavaClassDescriptor.this).m2744c().m2776p(classDescriptor.mo1936r(), Variance.INVARIANT) : null);
            collections.m6154a(arrayList, kotlinType2M14578x);
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM14378c = LazyJavaClassDescriptor.this.f12965s.m14412a().m14378c();
                ClassDescriptor classDescriptorMo1839w = mo1839w();
                ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayList2, 10));
                for (javaTypes6 javatypes6 : arrayList2) {
                    Intrinsics.m19857d(javatypes6, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((javaTypes4) javatypes6).mo7779r());
                }
                errorReporterM14378c.mo1331a(classDescriptorMo1839w, arrayList3);
            }
            return arrayList.isEmpty() ^ true ? _Collections.m21902Z0(arrayList) : CollectionsJVM.m22317e(LazyJavaClassDescriptor.this.f12965s.m14415d().mo3424n().m4926i());
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo1836l() {
            return LazyJavaClassDescriptor.this.f12965s.m14412a().m14397v();
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: r */
        public boolean mo1838r() {
            return true;
        }

        public String toString() {
            String strM23597e = LazyJavaClassDescriptor.this.getName().m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            return strM23597e;
        }

        @Override // p080I7.AbstractClassTypeConstructor, p080I7.ClassifierBasedTypeConstructor, p080I7.TypeConstructor
        /* JADX INFO: renamed from: w */
        public ClassDescriptor mo1839w() {
            return LazyJavaClassDescriptor.this;
        }

        /* JADX INFO: renamed from: x */
        public final KotlinType2 m14578x() {
            FqName fqNameM8851b;
            ArrayList arrayList;
            FqName fqNameM14579y = m14579y();
            if (fqNameM14579y == null || fqNameM14579y.m23564d() || !fqNameM14579y.m23569i(StandardNames.f4085x)) {
                fqNameM14579y = null;
            }
            if (fqNameM14579y == null) {
                fqNameM8851b = FakePureImplementationsProvider.f7069a.m8851b(DescriptorUtils2.m26264l(LazyJavaClassDescriptor.this));
                if (fqNameM8851b == null) {
                    return null;
                }
            } else {
                fqNameM8851b = fqNameM14579y;
            }
            ClassDescriptor classDescriptorM26275w = DescriptorUtils2.m26275w(LazyJavaClassDescriptor.this.f12965s.m14415d(), fqNameM8851b, LookupLocation3.FROM_JAVA_LOADER);
            if (classDescriptorM26275w == null) {
                return null;
            }
            int size = classDescriptorM26275w.mo1811h().getParameters().size();
            List<TypeParameterDescriptor> parameters = LazyJavaClassDescriptor.this.mo1811h().getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            int size2 = parameters.size();
            if (size2 == size) {
                arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) it.next()).mo1936r()));
                }
            } else {
                if (size2 != 1 || size <= 1 || fqNameM14579y != null) {
                    return null;
                }
                TypeProjectionImpl typeProjectionImpl = new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) _Collections.m21887M0(parameters)).mo1936r());
                PrimitiveRanges2 primitiveRanges2 = new PrimitiveRanges2(1, size);
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(primitiveRanges2, 10));
                Iterator<Integer> it2 = primitiveRanges2.iterator();
                while (it2.hasNext()) {
                    ((PrimitiveIterators) it2).nextInt();
                    arrayList2.add(typeProjectionImpl);
                }
                arrayList = arrayList2;
            }
            return KotlinTypeFactory.m2531g(TypeAttributes2.f2252i.m2640i(), classDescriptorM26275w, arrayList);
        }

        /* JADX INFO: renamed from: y */
        public final FqName m14579y() {
            String strMo25656b;
            Annotations3 annotations = LazyJavaClassDescriptor.this.getAnnotations();
            FqName PURELY_IMPLEMENTS_ANNOTATION = JvmAnnotationNames.f6987r;
            Intrinsics.m19858e(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            AnnotationDescriptor annotationDescriptorMo1766f = annotations.mo1766f(PURELY_IMPLEMENTS_ANNOTATION);
            if (annotationDescriptorMo1766f == null) {
                return null;
            }
            Object objM21888N0 = _Collections.m21888N0(annotationDescriptorMo1766f.mo6136a().values());
            C7399v c7399v = objM21888N0 instanceof C7399v ? (C7399v) objM21888N0 : null;
            if (c7399v == null || (strMo25656b = c7399v.mo25656b()) == null || !FqNamesUtil.m23589e(strMo25656b)) {
                return null;
            }
            return new FqName(strMo25656b);
        }
    }

    /* JADX INFO: renamed from: e7.f$c */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class c extends Lambda implements InterfaceC0107a<List<? extends TypeParameterDescriptor>> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends TypeParameterDescriptor> invoke() {
            List<InterfaceC5548y> typeParameters = LazyJavaClassDescriptor.this.m14573M0().getTypeParameters();
            LazyJavaClassDescriptor lazyJavaClassDescriptor = LazyJavaClassDescriptor.this;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(typeParameters, 10));
            for (InterfaceC5548y interfaceC5548y : typeParameters) {
                TypeParameterDescriptor typeParameterDescriptorMo14423a = lazyJavaClassDescriptor.f12965s.m14417f().mo14423a(interfaceC5548y);
                if (typeParameterDescriptorMo14423a == null) {
                    throw new AssertionError("Parameter " + interfaceC5548y + " surely belongs to class " + lazyJavaClassDescriptor.m14573M0() + ", so it must be resolved");
                }
                arrayList.add(typeParameterDescriptorMo14423a);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: e7.f$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(DescriptorUtils2.m26264l((ClassDescriptor) t9).m23562b(), DescriptorUtils2.m26264l((ClassDescriptor) t10).m23562b());
        }
    }

    /* JADX INFO: renamed from: e7.f$e */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class e extends Lambda implements InterfaceC0107a<List<? extends InterfaceC5524a>> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends InterfaceC5524a> invoke() {
            ClassId classIdM26263k = DescriptorUtils2.m26263k(LazyJavaClassDescriptor.this);
            if (classIdM26263k != null) {
                return LazyJavaClassDescriptor.this.m14575O0().m14412a().m14381f().mo8875a(classIdM26263k);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: e7.f$f */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class f extends Lambda implements Function1<KotlinTypeRefiner, LazyJavaClassMemberScope> {
        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyJavaClassMemberScope invoke(KotlinTypeRefiner it) {
            Intrinsics.m19859f(it, "it");
            context6 context6Var = LazyJavaClassDescriptor.this.f12965s;
            LazyJavaClassDescriptor lazyJavaClassDescriptor = LazyJavaClassDescriptor.this;
            return new LazyJavaClassMemberScope(context6Var, lazyJavaClassDescriptor, lazyJavaClassDescriptor.m14573M0(), LazyJavaClassDescriptor.this.f12964r != null, LazyJavaClassDescriptor.this.f12972z);
        }
    }

    public /* synthetic */ LazyJavaClassDescriptor(context6 context6Var, DeclarationDescriptor declarationDescriptor, InterfaceC5530g interfaceC5530g, ClassDescriptor classDescriptor, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context6Var, declarationDescriptor, interfaceC5530g, (i9 & 8) != 0 ? null : classDescriptor);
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

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return false;
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        return this.f12970x;
    }

    /* JADX INFO: renamed from: K0 */
    public final LazyJavaClassDescriptor m14571K0(JavaResolverCache javaResolverCache, ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(javaResolverCache, "javaResolverCache");
        context6 context6Var = this.f12965s;
        context6 context6VarM14373i = context3.m14373i(context6Var, context6Var.m14412a().m14399x(javaResolverCache));
        DeclarationDescriptor declarationDescriptorMo1806b = mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        return new LazyJavaClassDescriptor(context6VarM14373i, declarationDescriptorMo1806b, this.f12963q, classDescriptor);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public List<ClassConstructorDescriptor> mo1810g() {
        return this.f12972z.m14640x0().invoke();
    }

    /* JADX INFO: renamed from: M0 */
    public final InterfaceC5530g m14573M0() {
        return this.f12963q;
    }

    /* JADX INFO: renamed from: N0 */
    public final List<InterfaceC5524a> m14574N0() {
        return (List) this.f12966t.getValue();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor mo1792O() {
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final context6 m14575O0() {
        return this.f12962p;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: P */
    public MemberScope3 mo1793P() {
        return this.f12959C;
    }

    @Override // p187U6.AbstractClassDescriptor, p160R6.ClassDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo5796B0() {
        MemberScope3 memberScope3Mo5796B0 = super.mo5796B0();
        Intrinsics.m19857d(memberScope3Mo5796B0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope) memberScope3Mo5796B0;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (LazyJavaClassMemberScope) this.f12957A.m5784c(kotlinTypeRefiner);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: R */
    public ClassDescriptor mo1795R() {
        return null;
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        return this.f12960D;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        if (!Intrinsics.m19854a(this.f12969w, DescriptorVisibilities.f5122a) || this.f12963q.mo7761m() != null) {
            return utils5.m8784d(this.f12969w);
        }
        DescriptorVisibility2 descriptorVisibility2 = JavaDescriptorVisibilities.f7079a;
        Intrinsics.m19856c(descriptorVisibility2);
        return descriptorVisibility2;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        return this.f12971y;
    }

    @Override // p160R6.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo1812j() {
        return this.f12967u;
    }

    @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        return this.f12968v;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<ClassDescriptor> mo1814l() {
        if (this.f12968v != Modality.SEALED) {
            return Collections5.m22325m();
        }
        JavaTypeAttributes javaTypeAttributesM14944b = JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 7, null);
        Collection<javaTypes4> collectionMo7748N = this.f12963q.mo7748N();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo7748N.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo1839w = this.f12965s.m14418g().m14959o((javaTypes4) it.next(), javaTypeAttributesM14944b).mo2485J0().mo1839w();
            ClassDescriptor classDescriptor = classifierDescriptorMo1839w instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1839w : null;
            if (classDescriptor != null) {
                arrayList.add(classDescriptor);
            }
        }
        return _Collections.m21893S0(arrayList, new d());
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        return this.f12961E.invoke();
    }

    public String toString() {
        return "Lazy Java class " + DescriptorUtils2.m26265m(this);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: v */
    public boolean mo1817v() {
        return false;
    }

    @Override // p187U6.AbstractClassDescriptor, p160R6.ClassDescriptor
    /* JADX INFO: renamed from: w0 */
    public MemberScope3 mo5799w0() {
        return this.f12958B;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassDescriptor(context6 outerContext, DeclarationDescriptor containingDeclaration, InterfaceC5530g jClass, ClassDescriptor classDescriptor) {
        Modality modalityM5750a;
        super(outerContext.m14416e(), containingDeclaration, jClass.getName(), outerContext.m14412a().m14395t().mo7390a(jClass), false);
        Intrinsics.m19859f(outerContext, "outerContext");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(jClass, "jClass");
        this.f12962p = outerContext;
        this.f12963q = jClass;
        this.f12964r = classDescriptor;
        context6 context6VarM14368d = context3.m14368d(outerContext, this, jClass, 0, 4, null);
        this.f12965s = context6VarM14368d;
        context6VarM14368d.m14412a().m14383h().mo10056e(jClass, this);
        jClass.mo7745I();
        this.f12966t = LazyJVM.m21605a(new e());
        this.f12967u = jClass.mo7764t() ? ClassKind.ANNOTATION_CLASS : jClass.mo7744H() ? ClassKind.INTERFACE : jClass.mo7742C() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        if (jClass.mo7764t() || jClass.mo7742C()) {
            modalityM5750a = Modality.FINAL;
        } else {
            modalityM5750a = Modality.Companion.m5750a(jClass.mo7757c(), jClass.mo7757c() || jClass.isAbstract() || jClass.mo7744H(), !jClass.isFinal());
        }
        this.f12968v = modalityM5750a;
        this.f12969w = jClass.getVisibility();
        this.f12970x = (jClass.mo7761m() == null || jClass.mo7760l()) ? false : true;
        this.f12971y = new b();
        LazyJavaClassMemberScope lazyJavaClassMemberScope = new LazyJavaClassMemberScope(context6VarM14368d, this, jClass, classDescriptor != null, null, 16, null);
        this.f12972z = lazyJavaClassMemberScope;
        this.f12957A = ScopesHolderForClass.f5088e.m5786a(this, context6VarM14368d.m14416e(), context6VarM14368d.m14412a().m14386k().mo3076d(), new f());
        this.f12958B = new InnerClassesScopeWrapper(lazyJavaClassMemberScope);
        this.f12959C = new LazyJavaStaticClassScope(context6VarM14368d, jClass, this);
        this.f12960D = LazyJavaAnnotations2.m14407a(context6VarM14368d, jClass);
        this.f12961E = context6VarM14368d.m14416e().mo2302a(new c());
    }
}
