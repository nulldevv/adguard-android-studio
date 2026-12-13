package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p009A8.AbstractClassTypeConstructor;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeProjectionImpl;
import p009A8.TypeUsage;
import p009A8.Variance;
import p019B8.KotlinTypeRefiner;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p088I7.mappingUtil;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.NotFoundClasses;
import p098J7.ScopesHolderForClass;
import p098J7.SupertypeLoopChecker;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueClassRepresentation;
import p098J7.Visibility2;
import p098J7.typeParameterUtils3;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p109K8.collections;
import p128M7.ClassDescriptorBase;
import p178R7.LookupLocation3;
import p188S7.FakePureImplementationsProvider;
import p188S7.JavaDescriptorVisibilities;
import p188S7.JvmAnnotationNames;
import p188S7.utils5;
import p198T7.JavaResolverCache;
import p208U7.JavaClassDescriptor;
import p218V7.LazyJavaAnnotations2;
import p218V7.context;
import p218V7.context4;
import p238X7.JavaTypeAttributes;
import p238X7.JavaTypeAttributes2;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2699y;
import p258Z7.javaTypes4;
import p258Z7.javaTypes6;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.PrimitiveIterators;
import p334f7.Sets2;
import p334f7._Collections;
import p367i7.Comparisons;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNamesUtil;
import p434o8.C9889v;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.InnerClassesScopeWrapper;
import p489t8.MemberScope3;
import p522w8.ErrorReporter;
import p552z7.PrimitiveRanges2;
import p553z8.storage5;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W7.f, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor {

    /* JADX INFO: renamed from: F */
    public static final a f11853F = new a(null);

    /* JADX INFO: renamed from: G */
    public static final Set<String> f11854G = Sets2.m28326i("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");

    /* JADX INFO: renamed from: A */
    public final ScopesHolderForClass<LazyJavaClassMemberScope> f11855A;

    /* JADX INFO: renamed from: B */
    public final InnerClassesScopeWrapper f11856B;

    /* JADX INFO: renamed from: C */
    public final LazyJavaStaticClassScope f11857C;

    /* JADX INFO: renamed from: D */
    public final Annotations3 f11858D;

    /* JADX INFO: renamed from: E */
    public final storage5<List<TypeParameterDescriptor>> f11859E;

    /* JADX INFO: renamed from: p */
    public final context4 f11860p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC2681g f11861q;

    /* JADX INFO: renamed from: r */
    public final ClassDescriptor f11862r;

    /* JADX INFO: renamed from: s */
    public final context4 f11863s;

    /* JADX INFO: renamed from: t */
    public final Lazy5 f11864t;

    /* JADX INFO: renamed from: u */
    public final ClassKind f11865u;

    /* JADX INFO: renamed from: v */
    public final Modality f11866v;

    /* JADX INFO: renamed from: w */
    public final Visibility2 f11867w;

    /* JADX INFO: renamed from: x */
    public final boolean f11868x;

    /* JADX INFO: renamed from: y */
    public final b f11869y;

    /* JADX INFO: renamed from: z */
    public final LazyJavaClassMemberScope f11870z;

    /* JADX INFO: renamed from: W7.f$a */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: W7.f$b */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public final class b extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d */
        public final storage5<List<TypeParameterDescriptor>> f11871d;

        /* JADX INFO: renamed from: W7.f$b$a */
        /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends TypeParameterDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LazyJavaClassDescriptor f11873e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
                super(0);
                this.f11873e = lazyJavaClassDescriptor;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends TypeParameterDescriptor> invoke() {
                return typeParameterUtils3.m6925d(this.f11873e);
            }
        }

        public b() {
            super(LazyJavaClassDescriptor.this.f11863s.m12756e());
            this.f11871d = LazyJavaClassDescriptor.this.f11863s.m12756e().mo40849f(new a(LazyJavaClassDescriptor.this));
        }

        @Override // p009A8.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return this.f11871d.invoke();
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo444h() {
            Collection<javaTypes4> collectionMo9774p = LazyJavaClassDescriptor.this.m13165M0().mo9774p();
            ArrayList arrayList = new ArrayList(collectionMo9774p.size());
            ArrayList<javaTypes6> arrayList2 = new ArrayList(0);
            KotlinType2 kotlinType2M13170x = m13170x();
            Iterator<javaTypes4> it = collectionMo9774p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                javaTypes4 next = it.next();
                KotlinType2 kotlinType2M14512h = LazyJavaClassDescriptor.this.f11863s.m12752a().m12733r().m14512h(LazyJavaClassDescriptor.this.f11863s.m12758g().m13600o(next, JavaTypeAttributes2.m13585b(TypeUsage.SUPERTYPE, false, false, null, 7, null)), LazyJavaClassDescriptor.this.f11863s);
                if (kotlinType2M14512h.mo253J0().mo290r() instanceof NotFoundClasses.b) {
                    arrayList2.add(next);
                }
                if (!Intrinsics3.m34262b(kotlinType2M14512h.mo253J0(), kotlinType2M13170x != null ? kotlinType2M13170x.mo253J0() : null) && !KotlinBuiltIns.m3931b0(kotlinType2M14512h)) {
                    arrayList.add(kotlinType2M14512h);
                }
            }
            ClassDescriptor classDescriptor = LazyJavaClassDescriptor.this.f11862r;
            collections.m7228a(arrayList, classDescriptor != null ? mappingUtil.m6476a(classDescriptor, LazyJavaClassDescriptor.this).m517c().m549p(classDescriptor.mo6912r(), Variance.INVARIANT) : null);
            collections.m7228a(arrayList, kotlinType2M13170x);
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM12718c = LazyJavaClassDescriptor.this.f11863s.m12752a().m12718c();
                ClassDescriptor classDescriptorMo290r = mo290r();
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
                for (javaTypes6 javatypes6 : arrayList2) {
                    Intrinsics3.m34265e(javatypes6, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((javaTypes4) javatypes6).mo9790r());
                }
                errorReporterM12718c.mo9318a(classDescriptorMo290r, arrayList3);
            }
            return arrayList.isEmpty() ^ true ? _Collections.m28194Z0(arrayList) : CollectionsJVM.m28616e(LazyJavaClassDescriptor.this.f11863s.m12755d().mo1431o().m3985i());
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo446l() {
            return LazyJavaClassDescriptor.this.f11863s.m12752a().m12737v();
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: s */
        public boolean mo291s() {
            return true;
        }

        public String toString() {
            String strM29900d = LazyJavaClassDescriptor.this.getName().m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            return strM29900d;
        }

        @Override // p009A8.AbstractClassTypeConstructor, p009A8.ClassifierBasedTypeConstructor, p009A8.TypeConstructor
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor mo290r() {
            return LazyJavaClassDescriptor.this;
        }

        /* JADX INFO: renamed from: x */
        public final KotlinType2 m13170x() {
            FqName fqNameM10980b;
            ArrayList arrayList;
            FqName fqNameM13171y = m13171y();
            if (fqNameM13171y == null || fqNameM13171y.m29867d() || !fqNameM13171y.m29872i(StandardNames.f2751x)) {
                fqNameM13171y = null;
            }
            if (fqNameM13171y == null) {
                fqNameM10980b = FakePureImplementationsProvider.f9505a.m10980b(DescriptorUtils2.m37639l(LazyJavaClassDescriptor.this));
                if (fqNameM10980b == null) {
                    return null;
                }
            } else {
                fqNameM10980b = fqNameM13171y;
            }
            ClassDescriptor classDescriptorM37650w = DescriptorUtils2.m37650w(LazyJavaClassDescriptor.this.f11863s.m12755d(), fqNameM10980b, LookupLocation3.FROM_JAVA_LOADER);
            if (classDescriptorM37650w == null) {
                return null;
            }
            int size = classDescriptorM37650w.mo4437h().getParameters().size();
            List<TypeParameterDescriptor> parameters = LazyJavaClassDescriptor.this.mo4437h().getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            int size2 = parameters.size();
            if (size2 == size) {
                arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) it.next()).mo6912r()));
                }
            } else {
                if (size2 != 1 || size <= 1 || fqNameM13171y != null) {
                    return null;
                }
                TypeProjectionImpl typeProjectionImpl = new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) _Collections.m28179M0(parameters)).mo6912r());
                PrimitiveRanges2 primitiveRanges2 = new PrimitiveRanges2(1, size);
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(primitiveRanges2, 10));
                Iterator<Integer> it2 = primitiveRanges2.iterator();
                while (it2.hasNext()) {
                    ((PrimitiveIterators) it2).nextInt();
                    arrayList2.add(typeProjectionImpl);
                }
                arrayList = arrayList2;
            }
            return KotlinTypeFactory.m301g(TypeAttributes2.f335i.m411i(), classDescriptorM37650w, arrayList);
        }

        /* JADX INFO: renamed from: y */
        public final FqName m13171y() {
            String strMo36799b;
            Annotations3 annotations = LazyJavaClassDescriptor.this.getAnnotations();
            FqName PURELY_IMPLEMENTS_ANNOTATION = JvmAnnotationNames.f9423r;
            Intrinsics3.m34266f(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            AnnotationDescriptor annotationDescriptorMo7216f = annotations.mo7216f(PURELY_IMPLEMENTS_ANNOTATION);
            if (annotationDescriptorMo7216f == null) {
                return null;
            }
            Object objM28180N0 = _Collections.m28180N0(annotationDescriptorMo7216f.mo7208a().values());
            C9889v c9889v = objM28180N0 instanceof C9889v ? (C9889v) objM28180N0 : null;
            if (c9889v == null || (strMo36799b = c9889v.mo36799b()) == null || !FqNamesUtil.m29892e(strMo36799b)) {
                return null;
            }
            return new FqName(strMo36799b);
        }
    }

    /* JADX INFO: renamed from: W7.f$c */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class c extends Lambda implements InterfaceC10177a<List<? extends TypeParameterDescriptor>> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends TypeParameterDescriptor> invoke() {
            List<InterfaceC2699y> typeParameters = LazyJavaClassDescriptor.this.m13165M0().getTypeParameters();
            LazyJavaClassDescriptor lazyJavaClassDescriptor = LazyJavaClassDescriptor.this;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(typeParameters, 10));
            for (InterfaceC2699y interfaceC2699y : typeParameters) {
                TypeParameterDescriptor typeParameterDescriptorMo12763a = lazyJavaClassDescriptor.f11863s.m12757f().mo12763a(interfaceC2699y);
                if (typeParameterDescriptorMo12763a == null) {
                    throw new AssertionError("Parameter " + interfaceC2699y + " surely belongs to class " + lazyJavaClassDescriptor.m13165M0() + ", so it must be resolved");
                }
                arrayList.add(typeParameterDescriptorMo12763a);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: W7.f$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(DescriptorUtils2.m37639l((ClassDescriptor) t10).m29865b(), DescriptorUtils2.m37639l((ClassDescriptor) t11).m29865b());
        }
    }

    /* JADX INFO: renamed from: W7.f$e */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class e extends Lambda implements InterfaceC10177a<List<? extends InterfaceC2675a>> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends InterfaceC2675a> invoke() {
            ClassId classIdM37638k = DescriptorUtils2.m37638k(LazyJavaClassDescriptor.this);
            if (classIdM37638k != null) {
                return LazyJavaClassDescriptor.this.m13167O0().m12752a().m12721f().mo11004a(classIdM37638k);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: W7.f$f */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class f extends Lambda implements Function1<KotlinTypeRefiner, LazyJavaClassMemberScope> {
        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyJavaClassMemberScope invoke(KotlinTypeRefiner it) {
            Intrinsics3.m34267g(it, "it");
            context4 context4Var = LazyJavaClassDescriptor.this.f11863s;
            LazyJavaClassDescriptor lazyJavaClassDescriptor = LazyJavaClassDescriptor.this;
            return new LazyJavaClassMemberScope(context4Var, lazyJavaClassDescriptor, lazyJavaClassDescriptor.m13165M0(), LazyJavaClassDescriptor.this.f11862r != null, LazyJavaClassDescriptor.this.f11870z);
        }
    }

    public /* synthetic */ LazyJavaClassDescriptor(context4 context4Var, DeclarationDescriptor declarationDescriptor, InterfaceC2681g interfaceC2681g, ClassDescriptor classDescriptor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context4Var, declarationDescriptor, interfaceC2681g, (i10 & 8) != 0 ? null : classDescriptor);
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
        return this.f11868x;
    }

    /* JADX INFO: renamed from: K0 */
    public final LazyJavaClassDescriptor m13163K0(JavaResolverCache javaResolverCache, ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(javaResolverCache, "javaResolverCache");
        context4 context4Var = this.f11863s;
        context4 context4VarM12713i = context.m12713i(context4Var, context4Var.m12752a().m12739x(javaResolverCache));
        DeclarationDescriptor declarationDescriptorMo1427b = mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        return new LazyJavaClassDescriptor(context4VarM12713i, declarationDescriptorMo1427b, this.f11861q, classDescriptor);
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public List<ClassConstructorDescriptor> mo4436g() {
        return this.f11870z.m13232x0().invoke();
    }

    /* JADX INFO: renamed from: M0 */
    public final InterfaceC2681g m13165M0() {
        return this.f11861q;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: N */
    public ClassConstructorDescriptor mo4424N() {
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final List<InterfaceC2675a> m13166N0() {
        return (List) this.f11864t.getValue();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public MemberScope3 mo4426O() {
        return this.f11857C;
    }

    /* JADX INFO: renamed from: O0 */
    public final context4 m13167O0() {
        return this.f11860p;
    }

    @Override // p128M7.AbstractClassDescriptor, p098J7.ClassDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo6917x0() {
        MemberScope3 memberScope3Mo6917x0 = super.mo6917x0();
        Intrinsics3.m34265e(memberScope3Mo6917x0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope) memberScope3Mo6917x0;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: Q */
    public ClassDescriptor mo4429Q() {
        return null;
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (LazyJavaClassMemberScope) this.f11855A.m6900c(kotlinTypeRefiner);
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        return this.f11858D;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        if (!Intrinsics3.m34262b(this.f11867w, DescriptorVisibilities.f5885a) || this.f11861q.mo9772m() != null) {
            return utils5.m10913d(this.f11867w);
        }
        DescriptorVisibility2 descriptorVisibility2 = JavaDescriptorVisibilities.f9515a;
        Intrinsics3.m34264d(descriptorVisibility2);
        return descriptorVisibility2;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        return this.f11869y;
    }

    @Override // p098J7.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo4438j() {
        return this.f11865u;
    }

    @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        return this.f11866v;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: m */
    public Collection<ClassDescriptor> mo4439m() {
        if (this.f11866v != Modality.SEALED) {
            return Collections4.m28624m();
        }
        JavaTypeAttributes javaTypeAttributesM13585b = JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 7, null);
        Collection<javaTypes4> collectionMo9759N = this.f11861q.mo9759N();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo9759N.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo290r = this.f11863s.m12758g().m13600o((javaTypes4) it.next(), javaTypeAttributesM13585b).mo253J0().mo290r();
            ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
            if (classDescriptor != null) {
                arrayList.add(classDescriptor);
            }
        }
        return _Collections.m28185S0(arrayList, new d());
    }

    @Override // p128M7.AbstractClassDescriptor, p098J7.ClassDescriptor
    /* JADX INFO: renamed from: s0 */
    public MemberScope3 mo6915s0() {
        return this.f11856B;
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        return this.f11859E.invoke();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: t0 */
    public ValueClassRepresentation<KotlinType4> mo4441t0() {
        return null;
    }

    public String toString() {
        return "Lazy Java class " + DescriptorUtils2.m37640m(this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassDescriptor(context4 outerContext, DeclarationDescriptor containingDeclaration, InterfaceC2681g jClass, ClassDescriptor classDescriptor) {
        Modality modalityM6862a;
        super(outerContext.m12756e(), containingDeclaration, jClass.getName(), outerContext.m12752a().m12735t().mo9324a(jClass), false);
        Intrinsics3.m34267g(outerContext, "outerContext");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(jClass, "jClass");
        this.f11860p = outerContext;
        this.f11861q = jClass;
        this.f11862r = classDescriptor;
        context4 context4VarM12708d = context.m12708d(outerContext, this, jClass, 0, 4, null);
        this.f11863s = context4VarM12708d;
        context4VarM12708d.m12752a().m12723h().mo11655c(jClass, this);
        jClass.mo9756I();
        this.f11864t = LazyJVM.m27662b(new e());
        this.f11865u = jClass.mo9775t() ? ClassKind.ANNOTATION_CLASS : jClass.mo9755H() ? ClassKind.INTERFACE : jClass.mo9753C() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        if (jClass.mo9775t() || jClass.mo9753C()) {
            modalityM6862a = Modality.FINAL;
        } else {
            modalityM6862a = Modality.Companion.m6862a(jClass.mo9768c(), jClass.mo9768c() || jClass.isAbstract() || jClass.mo9755H(), !jClass.isFinal());
        }
        this.f11866v = modalityM6862a;
        this.f11867w = jClass.getVisibility();
        this.f11868x = (jClass.mo9772m() == null || jClass.mo9771l()) ? false : true;
        this.f11869y = new b();
        LazyJavaClassMemberScope lazyJavaClassMemberScope = new LazyJavaClassMemberScope(context4VarM12708d, this, jClass, classDescriptor != null, null, 16, null);
        this.f11870z = lazyJavaClassMemberScope;
        this.f11855A = ScopesHolderForClass.f5851e.m6902a(this, context4VarM12708d.m12756e(), context4VarM12708d.m12752a().m12726k().mo890d(), new f());
        this.f11856B = new InnerClassesScopeWrapper(lazyJavaClassMemberScope);
        this.f11857C = new LazyJavaStaticClassScope(context4VarM12708d, jClass, this);
        this.f11858D = LazyJavaAnnotations2.m12747a(context4VarM12708d, jClass);
        this.f11859E = context4VarM12708d.m12756e().mo40849f(new c());
    }
}
