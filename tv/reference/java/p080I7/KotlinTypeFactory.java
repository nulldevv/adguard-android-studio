package p080I7;

import java.util.List;
import p007A6.JvmPlatformAnnotations;
import p017B7.MemberScope3;
import p089J7.KotlinTypeRefiner;
import p098K7.ErrorScopeKind;
import p098K7.ErrorUtils;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p187U6.ModuleAwareClassDescriptor2;
import p386n6.Collections5;
import p477w7.IntegerLiteralTypeConstructor;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I7.H, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory {

    /* JADX INFO: renamed from: a */
    public static final KotlinTypeFactory f2204a = new KotlinTypeFactory();

    /* JADX INFO: renamed from: b */
    public static final Function1<KotlinTypeRefiner, KotlinType4> f2205b = a.f2206e;

    /* JADX INFO: renamed from: I7.H$a */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final a f2206e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "<anonymous parameter 0>");
            return null;
        }
    }

    /* JADX INFO: renamed from: I7.H$b */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final KotlinType4 f2207a;

        /* JADX INFO: renamed from: b */
        public final TypeConstructor f2208b;

        public b(KotlinType4 kotlinType4, TypeConstructor typeConstructor) {
            this.f2207a = kotlinType4;
            this.f2208b = typeConstructor;
        }

        /* JADX INFO: renamed from: a */
        public final KotlinType4 m2540a() {
            return this.f2207a;
        }

        /* JADX INFO: renamed from: b */
        public final TypeConstructor m2541b() {
            return this.f2208b;
        }
    }

    /* JADX INFO: renamed from: I7.H$c */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class c extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeConstructor f2209e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<TypeProjection> f2210i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TypeAttributes2 f2211j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f2212k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(TypeConstructor typeConstructor, List<? extends TypeProjection> list, TypeAttributes2 typeAttributes2, boolean z9) {
            super(1);
            this.f2209e = typeConstructor;
            this.f2210i = list;
            this.f2211j = typeAttributes2;
            this.f2212k = z9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner refiner) {
            Intrinsics.m19859f(refiner, "refiner");
            b bVarM2538f = KotlinTypeFactory.f2204a.m2538f(this.f2209e, refiner, this.f2210i);
            if (bVarM2538f == null) {
                return null;
            }
            KotlinType4 kotlinType4M2540a = bVarM2538f.m2540a();
            if (kotlinType4M2540a != null) {
                return kotlinType4M2540a;
            }
            TypeAttributes2 typeAttributes2 = this.f2211j;
            TypeConstructor typeConstructorM2541b = bVarM2538f.m2541b();
            Intrinsics.m19856c(typeConstructorM2541b);
            return KotlinTypeFactory.m2533i(typeAttributes2, typeConstructorM2541b, this.f2210i, this.f2212k, refiner);
        }
    }

    /* JADX INFO: renamed from: I7.H$d */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class d extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeConstructor f2213e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<TypeProjection> f2214i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TypeAttributes2 f2215j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f2216k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ MemberScope3 f2217l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(TypeConstructor typeConstructor, List<? extends TypeProjection> list, TypeAttributes2 typeAttributes2, boolean z9, MemberScope3 memberScope3) {
            super(1);
            this.f2213e = typeConstructor;
            this.f2214i = list;
            this.f2215j = typeAttributes2;
            this.f2216k = z9;
            this.f2217l = memberScope3;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            b bVarM2538f = KotlinTypeFactory.f2204a.m2538f(this.f2213e, kotlinTypeRefiner, this.f2214i);
            if (bVarM2538f == null) {
                return null;
            }
            KotlinType4 kotlinType4M2540a = bVarM2538f.m2540a();
            if (kotlinType4M2540a != null) {
                return kotlinType4M2540a;
            }
            TypeAttributes2 typeAttributes2 = this.f2215j;
            TypeConstructor typeConstructorM2541b = bVarM2538f.m2541b();
            Intrinsics.m19856c(typeConstructorM2541b);
            return KotlinTypeFactory.m2535k(typeAttributes2, typeConstructorM2541b, this.f2214i, this.f2216k, this.f2217l);
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m2528b(TypeAliasDescriptor typeAliasDescriptor, List<? extends TypeProjection> arguments) {
        Intrinsics.m19859f(typeAliasDescriptor, "<this>");
        Intrinsics.m19859f(arguments, "arguments");
        return new TypeAliasExpander(TypeAliasExpansionReportStrategy.a.f2249a, false).m2592i(TypeAliasExpansion.f2242e.m2603a(null, typeAliasDescriptor, arguments), TypeAttributes2.f2252i.m2640i());
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final KotlinType5 m2529d(KotlinType4 lowerBound, KotlinType4 upperBound) {
        Intrinsics.m19859f(lowerBound, "lowerBound");
        Intrinsics.m19859f(upperBound, "upperBound");
        return Intrinsics.m19854a(lowerBound, upperBound) ? lowerBound : new flexibleTypes(lowerBound, upperBound);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: e */
    public static final KotlinType4 m2530e(TypeAttributes2 attributes, IntegerLiteralTypeConstructor constructor, boolean z9) {
        Intrinsics.m19859f(attributes, "attributes");
        Intrinsics.m19859f(constructor, "constructor");
        return m2535k(attributes, constructor, Collections5.m22325m(), z9, ErrorUtils.m3453a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: g */
    public static final KotlinType4 m2531g(TypeAttributes2 attributes, ClassDescriptor descriptor, List<? extends TypeProjection> arguments) {
        Intrinsics.m19859f(attributes, "attributes");
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(arguments, "arguments");
        TypeConstructor typeConstructorMo1811h = descriptor.mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        return m2534j(attributes, typeConstructorMo1811h, arguments, false, null, 16, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: h */
    public static final KotlinType4 m2532h(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9) {
        Intrinsics.m19859f(attributes, "attributes");
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(arguments, "arguments");
        return m2534j(attributes, constructor, arguments, z9, null, 16, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final KotlinType4 m2533i(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(attributes, "attributes");
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z9 || constructor.mo1839w() == null) {
            return m2536l(attributes, constructor, arguments, z9, f2204a.m2537c(constructor, arguments, kotlinTypeRefiner), new c(constructor, arguments, attributes, z9));
        }
        ClassifierDescriptor classifierDescriptorMo1837q = constructor.mo1839w();
        Intrinsics.m19856c(classifierDescriptorMo1837q);
        KotlinType4 kotlinType4Mo1936r = classifierDescriptorMo1837q.mo1936r();
        Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ KotlinType4 m2534j(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List list, boolean z9, KotlinTypeRefiner kotlinTypeRefiner, int i9, Object obj) {
        if ((i9 & 16) != 0) {
            kotlinTypeRefiner = null;
        }
        return m2533i(typeAttributes2, typeConstructor, list, z9, kotlinTypeRefiner);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: k */
    public static final KotlinType4 m2535k(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, MemberScope3 memberScope) {
        Intrinsics.m19859f(attributes, "attributes");
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(arguments, "arguments");
        Intrinsics.m19859f(memberScope, "memberScope");
        KotlinTypeFactory4 kotlinTypeFactory4 = new KotlinTypeFactory4(constructor, arguments, z9, memberScope, new d(constructor, arguments, attributes, z9, memberScope));
        return attributes.isEmpty() ? kotlinTypeFactory4 : new KotlinTypeFactory5(kotlinTypeFactory4, attributes);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: l */
    public static final KotlinType4 m2536l(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, MemberScope3 memberScope, Function1<? super KotlinTypeRefiner, ? extends KotlinType4> refinedTypeFactory) {
        Intrinsics.m19859f(attributes, "attributes");
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(arguments, "arguments");
        Intrinsics.m19859f(memberScope, "memberScope");
        Intrinsics.m19859f(refinedTypeFactory, "refinedTypeFactory");
        KotlinTypeFactory4 kotlinTypeFactory4 = new KotlinTypeFactory4(constructor, arguments, z9, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? kotlinTypeFactory4 : new KotlinTypeFactory5(kotlinTypeFactory4, attributes);
    }

    /* JADX INFO: renamed from: c */
    public final MemberScope3 m2537c(TypeConstructor typeConstructor, List<? extends TypeProjection> list, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassifierDescriptor classifierDescriptorMo1837q = typeConstructor.mo1839w();
        if (classifierDescriptorMo1837q instanceof TypeParameterDescriptor) {
            return ((TypeParameterDescriptor) classifierDescriptorMo1837q).mo1936r().mo2491o();
        }
        if (classifierDescriptorMo1837q instanceof ClassDescriptor) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = DescriptorUtils2.m26267o(DescriptorUtils2.m26268p(classifierDescriptorMo1837q));
            }
            return list.isEmpty() ? ModuleAwareClassDescriptor2.m6818b((ClassDescriptor) classifierDescriptorMo1837q, kotlinTypeRefiner) : ModuleAwareClassDescriptor2.m6817a((ClassDescriptor) classifierDescriptorMo1837q, TypeSubstitution2.f2300c.m2718b(typeConstructor, list), kotlinTypeRefiner);
        }
        if (classifierDescriptorMo1837q instanceof TypeAliasDescriptor) {
            ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE;
            String string = ((TypeAliasDescriptor) classifierDescriptorMo1837q).getName().toString();
            Intrinsics.m19858e(string, "toString(...)");
            return ErrorUtils.m3453a(errorScopeKind, true, string);
        }
        if (typeConstructor instanceof IntersectionTypeConstructor) {
            return ((IntersectionTypeConstructor) typeConstructor).m2513c();
        }
        throw new IllegalStateException("Unsupported classifier: " + classifierDescriptorMo1837q + " for constructor: " + typeConstructor);
    }

    /* JADX INFO: renamed from: f */
    public final b m2538f(TypeConstructor typeConstructor, KotlinTypeRefiner kotlinTypeRefiner, List<? extends TypeProjection> list) {
        ClassifierDescriptor classifierDescriptorMo3054f;
        ClassifierDescriptor classifierDescriptorMo1837q = typeConstructor.mo1839w();
        if (classifierDescriptorMo1837q == null || (classifierDescriptorMo3054f = kotlinTypeRefiner.mo3054f(classifierDescriptorMo1837q)) == null) {
            return null;
        }
        if (classifierDescriptorMo3054f instanceof TypeAliasDescriptor) {
            return new b(m2528b((TypeAliasDescriptor) classifierDescriptorMo3054f, list), null);
        }
        TypeConstructor typeConstructorMo2521p = classifierDescriptorMo3054f.mo1811h().mo2521p(kotlinTypeRefiner);
        Intrinsics.m19858e(typeConstructorMo2521p, "refine(...)");
        return new b(null, typeConstructorMo2521p);
    }
}
