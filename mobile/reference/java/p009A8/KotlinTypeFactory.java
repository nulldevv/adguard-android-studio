package p009A8;

import java.util.List;
import p019B8.KotlinTypeRefiner;
import p029C8.ErrorScopeKind;
import p029C8.ErrorUtils;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p128M7.ModuleAwareClassDescriptor2;
import p334f7.Collections4;
import p434o8.IntegerLiteralTypeConstructor;
import p456q8.DescriptorUtils2;
import p477s7.JvmPlatformAnnotations;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A8.H, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory {

    /* JADX INFO: renamed from: a */
    public static final KotlinTypeFactory f287a = new KotlinTypeFactory();

    /* JADX INFO: renamed from: b */
    public static final Function1<KotlinTypeRefiner, KotlinType4> f288b = a.f289e;

    /* JADX INFO: renamed from: A8.H$a */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final a f289e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "<anonymous parameter 0>");
            return null;
        }
    }

    /* JADX INFO: renamed from: A8.H$b */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final KotlinType4 f290a;

        /* JADX INFO: renamed from: b */
        public final TypeConstructor f291b;

        public b(KotlinType4 kotlinType4, TypeConstructor typeConstructor) {
            this.f290a = kotlinType4;
            this.f291b = typeConstructor;
        }

        /* JADX INFO: renamed from: a */
        public final KotlinType4 m310a() {
            return this.f290a;
        }

        /* JADX INFO: renamed from: b */
        public final TypeConstructor m311b() {
            return this.f291b;
        }
    }

    /* JADX INFO: renamed from: A8.H$c */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class c extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeConstructor f292e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<TypeProjection> f293i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TypeAttributes2 f294j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f295k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(TypeConstructor typeConstructor, List<? extends TypeProjection> list, TypeAttributes2 typeAttributes2, boolean z9) {
            super(1);
            this.f292e = typeConstructor;
            this.f293i = list;
            this.f294j = typeAttributes2;
            this.f295k = z9;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner refiner) {
            Intrinsics3.m34267g(refiner, "refiner");
            b bVarM308f = KotlinTypeFactory.f287a.m308f(this.f292e, refiner, this.f293i);
            if (bVarM308f == null) {
                return null;
            }
            KotlinType4 kotlinType4M310a = bVarM308f.m310a();
            if (kotlinType4M310a != null) {
                return kotlinType4M310a;
            }
            TypeAttributes2 typeAttributes2 = this.f294j;
            TypeConstructor typeConstructorM311b = bVarM308f.m311b();
            Intrinsics3.m34264d(typeConstructorM311b);
            return KotlinTypeFactory.m303i(typeAttributes2, typeConstructorM311b, this.f293i, this.f295k, refiner);
        }
    }

    /* JADX INFO: renamed from: A8.H$d */
    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class d extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeConstructor f296e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<TypeProjection> f297i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TypeAttributes2 f298j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f299k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ MemberScope3 f300l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(TypeConstructor typeConstructor, List<? extends TypeProjection> list, TypeAttributes2 typeAttributes2, boolean z9, MemberScope3 memberScope3) {
            super(1);
            this.f296e = typeConstructor;
            this.f297i = list;
            this.f298j = typeAttributes2;
            this.f299k = z9;
            this.f300l = memberScope3;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            b bVarM308f = KotlinTypeFactory.f287a.m308f(this.f296e, kotlinTypeRefiner, this.f297i);
            if (bVarM308f == null) {
                return null;
            }
            KotlinType4 kotlinType4M310a = bVarM308f.m310a();
            if (kotlinType4M310a != null) {
                return kotlinType4M310a;
            }
            TypeAttributes2 typeAttributes2 = this.f298j;
            TypeConstructor typeConstructorM311b = bVarM308f.m311b();
            Intrinsics3.m34264d(typeConstructorM311b);
            return KotlinTypeFactory.m305k(typeAttributes2, typeConstructorM311b, this.f297i, this.f299k, this.f300l);
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m298b(TypeAliasDescriptor typeAliasDescriptor, List<? extends TypeProjection> arguments) {
        Intrinsics3.m34267g(typeAliasDescriptor, "<this>");
        Intrinsics3.m34267g(arguments, "arguments");
        return new TypeAliasExpander(TypeAliasExpansionReportStrategy.a.f332a, false).m362i(TypeAliasExpansion.f325e.m373a(null, typeAliasDescriptor, arguments), TypeAttributes2.f335i.m411i());
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final KotlinType5 m299d(KotlinType4 lowerBound, KotlinType4 upperBound) {
        Intrinsics3.m34267g(lowerBound, "lowerBound");
        Intrinsics3.m34267g(upperBound, "upperBound");
        return Intrinsics3.m34262b(lowerBound, upperBound) ? lowerBound : new flexibleTypes(lowerBound, upperBound);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: e */
    public static final KotlinType4 m300e(TypeAttributes2 attributes, IntegerLiteralTypeConstructor constructor, boolean z9) {
        Intrinsics3.m34267g(attributes, "attributes");
        Intrinsics3.m34267g(constructor, "constructor");
        return m305k(attributes, constructor, Collections4.m28624m(), z9, ErrorUtils.m1468a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: g */
    public static final KotlinType4 m301g(TypeAttributes2 attributes, ClassDescriptor descriptor, List<? extends TypeProjection> arguments) {
        Intrinsics3.m34267g(attributes, "attributes");
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(arguments, "arguments");
        TypeConstructor typeConstructorMo4437h = descriptor.mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        return m304j(attributes, typeConstructorMo4437h, arguments, false, null, 16, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: h */
    public static final KotlinType4 m302h(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9) {
        Intrinsics3.m34267g(attributes, "attributes");
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(arguments, "arguments");
        return m304j(attributes, constructor, arguments, z9, null, 16, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final KotlinType4 m303i(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(attributes, "attributes");
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z9 || constructor.mo290r() == null) {
            return m306l(attributes, constructor, arguments, z9, f287a.m307c(constructor, arguments, kotlinTypeRefiner), new c(constructor, arguments, attributes, z9));
        }
        ClassifierDescriptor classifierDescriptorMo290r = constructor.mo290r();
        Intrinsics3.m34264d(classifierDescriptorMo290r);
        KotlinType4 kotlinType4Mo6912r = classifierDescriptorMo290r.mo6912r();
        Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ KotlinType4 m304j(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List list, boolean z9, KotlinTypeRefiner kotlinTypeRefiner, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            kotlinTypeRefiner = null;
        }
        return m303i(typeAttributes2, typeConstructor, list, z9, kotlinTypeRefiner);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: k */
    public static final KotlinType4 m305k(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, MemberScope3 memberScope) {
        Intrinsics3.m34267g(attributes, "attributes");
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(arguments, "arguments");
        Intrinsics3.m34267g(memberScope, "memberScope");
        KotlinTypeFactory4 kotlinTypeFactory4 = new KotlinTypeFactory4(constructor, arguments, z9, memberScope, new d(constructor, arguments, attributes, z9, memberScope));
        return attributes.isEmpty() ? kotlinTypeFactory4 : new KotlinTypeFactory5(kotlinTypeFactory4, attributes);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: l */
    public static final KotlinType4 m306l(TypeAttributes2 attributes, TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, MemberScope3 memberScope, Function1<? super KotlinTypeRefiner, ? extends KotlinType4> refinedTypeFactory) {
        Intrinsics3.m34267g(attributes, "attributes");
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(arguments, "arguments");
        Intrinsics3.m34267g(memberScope, "memberScope");
        Intrinsics3.m34267g(refinedTypeFactory, "refinedTypeFactory");
        KotlinTypeFactory4 kotlinTypeFactory4 = new KotlinTypeFactory4(constructor, arguments, z9, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? kotlinTypeFactory4 : new KotlinTypeFactory5(kotlinTypeFactory4, attributes);
    }

    /* JADX INFO: renamed from: c */
    public final MemberScope3 m307c(TypeConstructor typeConstructor, List<? extends TypeProjection> list, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassifierDescriptor classifierDescriptorMo290r = typeConstructor.mo290r();
        if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
            return ((TypeParameterDescriptor) classifierDescriptorMo290r).mo6912r().mo259p();
        }
        if (classifierDescriptorMo290r instanceof ClassDescriptor) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = DescriptorUtils2.m37642o(DescriptorUtils2.m37643p(classifierDescriptorMo290r));
            }
            return list.isEmpty() ? ModuleAwareClassDescriptor2.m8126b((ClassDescriptor) classifierDescriptorMo290r, kotlinTypeRefiner) : ModuleAwareClassDescriptor2.m8125a((ClassDescriptor) classifierDescriptorMo290r, TypeSubstitution2.f383c.m491b(typeConstructor, list), kotlinTypeRefiner);
        }
        if (classifierDescriptorMo290r instanceof TypeAliasDescriptor) {
            ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE;
            String string = ((TypeAliasDescriptor) classifierDescriptorMo290r).getName().toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return ErrorUtils.m1468a(errorScopeKind, true, string);
        }
        if (typeConstructor instanceof IntersectionTypeConstructor) {
            return ((IntersectionTypeConstructor) typeConstructor).m281c();
        }
        throw new IllegalStateException("Unsupported classifier: " + classifierDescriptorMo290r + " for constructor: " + typeConstructor);
    }

    /* JADX INFO: renamed from: f */
    public final b m308f(TypeConstructor typeConstructor, KotlinTypeRefiner kotlinTypeRefiner, List<? extends TypeProjection> list) {
        ClassifierDescriptor classifierDescriptorMo868f;
        ClassifierDescriptor classifierDescriptorMo290r = typeConstructor.mo290r();
        if (classifierDescriptorMo290r == null || (classifierDescriptorMo868f = kotlinTypeRefiner.mo868f(classifierDescriptorMo290r)) == null) {
            return null;
        }
        if (classifierDescriptorMo868f instanceof TypeAliasDescriptor) {
            return new b(m298b((TypeAliasDescriptor) classifierDescriptorMo868f, list), null);
        }
        TypeConstructor typeConstructorMo289q = classifierDescriptorMo868f.mo4437h().mo289q(kotlinTypeRefiner);
        Intrinsics3.m34266f(typeConstructorMo289q, "refine(...)");
        return new b(null, typeConstructorMo289q);
    }
}
