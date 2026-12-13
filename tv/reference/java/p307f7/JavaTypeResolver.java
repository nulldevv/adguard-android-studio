package p307f7;

import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.SpecialTypes;
import p080I7.TypeAttributes2;
import p080I7.TypeAttributes3;
import p080I7.TypeConstructor;
import p080I7.TypeParameterUpperBoundEraser;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.TypeUsage;
import p080I7.TypeUtils;
import p080I7.Variance;
import p098K7.ErrorType;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p133O6.PrimitiveType;
import p151Q6.JavaToKotlinClassMapper;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p169S6.Annotations5;
import p242a7.utils5;
import p287d7.LazyJavaAnnotations;
import p287d7.context6;
import p287d7.resolvers2;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5532i;
import p327h7.InterfaceC5548y;
import p327h7.javaTypes;
import p327h7.javaTypes2;
import p327h7.javaTypes3;
import p327h7.javaTypes4;
import p327h7.javaTypes5;
import p327h7.javaTypes6;
import p386n6.CollectionsJVM;
import p386n6.IndexedValue;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f7.d, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeResolver {

    /* JADX INFO: renamed from: a */
    public final context6 f13236a;

    /* JADX INFO: renamed from: b */
    public final resolvers2 f13237b;

    /* JADX INFO: renamed from: c */
    public final RawProjectionComputer f13238c;

    /* JADX INFO: renamed from: d */
    public final TypeParameterUpperBoundEraser f13239d;

    /* JADX INFO: renamed from: f7.d$a */
    /* JADX INFO: compiled from: JavaTypeResolver.kt */
    public static final class a extends Lambda implements InterfaceC0107a<KotlinType2> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TypeParameterDescriptor f13241i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ JavaTypeAttributes f13242j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TypeConstructor f13243k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ javaTypes4 f13244l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TypeParameterDescriptor typeParameterDescriptor, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor, javaTypes4 javatypes4) {
            super(0);
            this.f13241i = typeParameterDescriptor;
            this.f13242j = javaTypeAttributes;
            this.f13243k = typeConstructor;
            this.f13244l = javatypes4;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = JavaTypeResolver.this.f13239d;
            TypeParameterDescriptor typeParameterDescriptor = this.f13241i;
            JavaTypeAttributes javaTypeAttributes = this.f13242j;
            ClassifierDescriptor classifierDescriptorMo1837q = this.f13243k.mo1839w();
            return typeParameterUpperBoundEraser.m2731c(typeParameterDescriptor, javaTypeAttributes.m14940k(classifierDescriptorMo1837q != null ? classifierDescriptorMo1837q.mo1936r() : null).m14939j(this.f13244l.mo7780z()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeResolver(context6 c9, resolvers2 typeParameterResolver) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(typeParameterResolver, "typeParameterResolver");
        this.f13236a = c9;
        this.f13237b = typeParameterResolver;
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f13238c = rawProjectionComputer;
        this.f13239d = new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ KotlinType2 m14946l(JavaTypeResolver javaTypeResolver, javaTypes3 javatypes3, JavaTypeAttributes javaTypeAttributes, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return javaTypeResolver.m14957k(javatypes3, javaTypeAttributes, z9);
    }

    /* JADX INFO: renamed from: n */
    public static final ErrorType m14947n(javaTypes4 javatypes4) {
        return ErrorUtils.m3455d(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, javatypes4.mo7779r());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14948b(javaTypes4 javatypes4, ClassDescriptor classDescriptor) {
        Variance varianceMo5795m;
        if (!javaTypes.m15376a((javaTypes6) _Collections.m21936z0(javatypes4.mo7777F()))) {
            return false;
        }
        List<TypeParameterDescriptor> parameters = JavaToKotlinClassMapper.f4901a.m5550b(classDescriptor).mo1811h().getParameters();
        Intrinsics.m19858e(parameters, "getParameters(...)");
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) _Collections.m21936z0(parameters);
        return (typeParameterDescriptor == null || (varianceMo5795m = typeParameterDescriptor.mo5795m()) == null || varianceMo5795m == Variance.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX INFO: renamed from: c */
    public final List<TypeProjection> m14949c(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor) {
        boolean z9 = true;
        if (!javatypes4.mo7780z()) {
            if (javatypes4.mo7777F().isEmpty()) {
                List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
                Intrinsics.m19858e(parameters, "getParameters(...)");
                if (!(!parameters.isEmpty())) {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
        }
        List<TypeParameterDescriptor> parameters2 = typeConstructor.getParameters();
        Intrinsics.m19858e(parameters2, "getParameters(...)");
        if (z9) {
            return m14950d(javatypes4, parameters2, typeConstructor, javaTypeAttributes);
        }
        if (parameters2.size() != javatypes4.mo7777F().size()) {
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters2, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : parameters2) {
                ErrorTypeKind errorTypeKind = ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
                String strM23597e = typeParameterDescriptor.getName().m23597e();
                Intrinsics.m19858e(strM23597e, "asString(...)");
                arrayList.add(new TypeProjectionImpl(ErrorUtils.m3455d(errorTypeKind, strM23597e)));
            }
            return _Collections.m21902Z0(arrayList);
        }
        Iterable<IndexedValue> iterableM21916g1 = _Collections.m21916g1(javatypes4.mo7777F());
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(iterableM21916g1, 10));
        for (IndexedValue indexedValue : iterableM21916g1) {
            int index = indexedValue.getIndex();
            javaTypes6 javatypes6 = (javaTypes6) indexedValue.m21956b();
            parameters2.size();
            TypeParameterDescriptor typeParameterDescriptor2 = parameters2.get(index);
            JavaTypeAttributes javaTypeAttributesM14944b = JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 7, null);
            Intrinsics.m19856c(typeParameterDescriptor2);
            arrayList2.add(m14960p(javatypes6, javaTypeAttributesM14944b, typeParameterDescriptor2));
        }
        return _Collections.m21902Z0(arrayList2);
    }

    /* JADX INFO: renamed from: d */
    public final List<TypeProjection> m14950d(javaTypes4 javatypes4, List<? extends TypeParameterDescriptor> list, TypeConstructor typeConstructor, JavaTypeAttributes javaTypeAttributes) {
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            arrayList.add(TypeUtils2.m4676l(typeParameterDescriptor, null, javaTypeAttributes.mo2835c()) ? TypeUtils.m2815t(typeParameterDescriptor, javaTypeAttributes) : this.f13238c.mo2832a(typeParameterDescriptor, javaTypeAttributes.m14939j(javatypes4.mo7780z()), this.f13239d, new SpecialTypes(this.f13236a.m14416e(), new a(typeParameterDescriptor, javaTypeAttributes, typeConstructor, javatypes4))));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m14951e(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes, KotlinType4 kotlinType4) {
        TypeAttributes2 typeAttributes2M2644b;
        if (kotlinType4 == null || (typeAttributes2M2644b = kotlinType4.mo2484I0()) == null) {
            typeAttributes2M2644b = TypeAttributes3.m2644b(new LazyJavaAnnotations(this.f13236a, javatypes4, false, 4, null));
        }
        TypeAttributes2 typeAttributes2 = typeAttributes2M2644b;
        TypeConstructor typeConstructorM14952f = m14952f(javatypes4, javaTypeAttributes);
        if (typeConstructorM14952f == null) {
            return null;
        }
        boolean zM14955i = m14955i(javaTypeAttributes);
        return (Intrinsics.m19854a(kotlinType4 != null ? kotlinType4.mo2485J0() : null, typeConstructorM14952f) && !javatypes4.mo7780z() && zM14955i) ? kotlinType4.mo2493N0(true) : KotlinTypeFactory.m2534j(typeAttributes2, typeConstructorM14952f, m14949c(javatypes4, javaTypeAttributes, typeConstructorM14952f), zM14955i, null, 16, null);
    }

    /* JADX INFO: renamed from: f */
    public final TypeConstructor m14952f(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes) {
        TypeConstructor typeConstructorMo1811h;
        InterfaceC5532i interfaceC5532iMo7778e = javatypes4.mo7778e();
        if (interfaceC5532iMo7778e == null) {
            return m14953g(javatypes4);
        }
        if (!(interfaceC5532iMo7778e instanceof InterfaceC5530g)) {
            if (interfaceC5532iMo7778e instanceof InterfaceC5548y) {
                TypeParameterDescriptor typeParameterDescriptorMo14423a = this.f13237b.mo14423a((InterfaceC5548y) interfaceC5532iMo7778e);
                if (typeParameterDescriptorMo14423a != null) {
                    return typeParameterDescriptorMo14423a.mo1811h();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + interfaceC5532iMo7778e);
        }
        InterfaceC5530g interfaceC5530g = (InterfaceC5530g) interfaceC5532iMo7778e;
        FqName fqNameMo7758d = interfaceC5530g.mo7758d();
        if (fqNameMo7758d != null) {
            ClassDescriptor classDescriptorM14956j = m14956j(javatypes4, javaTypeAttributes, fqNameMo7758d);
            if (classDescriptorM14956j == null) {
                classDescriptorM14956j = this.f13236a.m14412a().m14389n().mo14425a(interfaceC5530g);
            }
            return (classDescriptorM14956j == null || (typeConstructorMo1811h = classDescriptorM14956j.mo1811h()) == null) ? m14953g(javatypes4) : typeConstructorMo1811h;
        }
        throw new AssertionError("Class type should have a FQ name: " + interfaceC5532iMo7778e);
    }

    /* JADX INFO: renamed from: g */
    public final TypeConstructor m14953g(javaTypes4 javatypes4) {
        ClassId classIdM23550m = ClassId.m23550m(new FqName(javatypes4.mo7776A()));
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        TypeConstructor typeConstructorMo1811h = this.f13236a.m14412a().m14377b().m18963d().m1299r().m5759d(classIdM23550m, CollectionsJVM.m22317e(0)).mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        return typeConstructorMo1811h;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14954h(Variance variance, TypeParameterDescriptor typeParameterDescriptor) {
        return (typeParameterDescriptor.mo5795m() == Variance.INVARIANT || variance == typeParameterDescriptor.mo5795m()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m14955i(JavaTypeAttributes javaTypeAttributes) {
        return (javaTypeAttributes.m14936g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.m14937h() || javaTypeAttributes.mo2834b() == TypeUsage.SUPERTYPE) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public final ClassDescriptor m14956j(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes, FqName fqName) {
        if (javaTypeAttributes.m14937h() && Intrinsics.m19854a(fqName, JavaTypeResolver2.f13245a)) {
            return this.f13236a.m14412a().m14391p().m4953c();
        }
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f4901a;
        ClassDescriptor classDescriptorM5548f = JavaToKotlinClassMapper.m5548f(javaToKotlinClassMapper, fqName, this.f13236a.m14415d().mo3424n(), null, 4, null);
        if (classDescriptorM5548f == null) {
            return null;
        }
        return (javaToKotlinClassMapper.m5552d(classDescriptorM5548f) && (javaTypeAttributes.m14936g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.mo2834b() == TypeUsage.SUPERTYPE || m14948b(javatypes4, classDescriptorM5548f))) ? javaToKotlinClassMapper.m5550b(classDescriptorM5548f) : classDescriptorM5548f;
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType2 m14957k(javaTypes3 arrayType, JavaTypeAttributes attr, boolean z9) {
        Intrinsics.m19859f(arrayType, "arrayType");
        Intrinsics.m19859f(attr, "attr");
        javaTypes6 javatypes6Mo7740q = arrayType.mo7740q();
        javaTypes5 javatypes5 = javatypes6Mo7740q instanceof javaTypes5 ? (javaTypes5) javatypes6Mo7740q : null;
        PrimitiveType type = javatypes5 != null ? javatypes5.getType() : null;
        LazyJavaAnnotations lazyJavaAnnotations = new LazyJavaAnnotations(this.f13236a, arrayType, true);
        if (type != null) {
            KotlinType4 kotlinType4M4913O = this.f13236a.m14415d().mo3424n().m4913O(type);
            Intrinsics.m19856c(kotlinType4M4913O);
            KotlinType2 kotlinType2M4688x = TypeUtils2.m4688x(kotlinType4M4913O, new Annotations5(kotlinType4M4913O.getAnnotations(), lazyJavaAnnotations));
            Intrinsics.m19857d(kotlinType2M4688x, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            KotlinType4 kotlinType4 = (KotlinType4) kotlinType2M4688x;
            return attr.m14937h() ? kotlinType4 : KotlinTypeFactory.m2529d(kotlinType4, kotlinType4.mo2493N0(true));
        }
        KotlinType2 kotlinType2M14959o = m14959o(javatypes6Mo7740q, JavaTypeAttributes2.m14944b(TypeUsage.COMMON, attr.m14937h(), false, null, 6, null));
        if (attr.m14937h()) {
            KotlinType4 kotlinType4M4930m = this.f13236a.m14415d().mo3424n().m4930m(z9 ? Variance.OUT_VARIANCE : Variance.INVARIANT, kotlinType2M14959o, lazyJavaAnnotations);
            Intrinsics.m19858e(kotlinType4M4930m, "getArrayType(...)");
            return kotlinType4M4930m;
        }
        KotlinType4 kotlinType4M4930m2 = this.f13236a.m14415d().mo3424n().m4930m(Variance.INVARIANT, kotlinType2M14959o, lazyJavaAnnotations);
        Intrinsics.m19858e(kotlinType4M4930m2, "getArrayType(...)");
        return KotlinTypeFactory.m2529d(kotlinType4M4930m2, this.f13236a.m14415d().mo3424n().m4930m(Variance.OUT_VARIANCE, kotlinType2M14959o, lazyJavaAnnotations).mo2493N0(true));
    }

    /* JADX INFO: renamed from: m */
    public final KotlinType2 m14958m(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes) {
        boolean z9 = (javaTypeAttributes.m14937h() || javaTypeAttributes.mo2834b() == TypeUsage.SUPERTYPE) ? false : true;
        boolean zMo7780z = javatypes4.mo7780z();
        if (!zMo7780z && !z9) {
            KotlinType4 kotlinType4M14951e = m14951e(javatypes4, javaTypeAttributes, null);
            return kotlinType4M14951e != null ? kotlinType4M14951e : m14947n(javatypes4);
        }
        KotlinType4 kotlinType4M14951e2 = m14951e(javatypes4, javaTypeAttributes.m14941l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (kotlinType4M14951e2 == null) {
            return m14947n(javatypes4);
        }
        KotlinType4 kotlinType4M14951e3 = m14951e(javatypes4, javaTypeAttributes.m14941l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), kotlinType4M14951e2);
        if (kotlinType4M14951e3 == null) {
            return m14947n(javatypes4);
        }
        return zMo7780z ? new RawType2(kotlinType4M14951e2, kotlinType4M14951e3) : KotlinTypeFactory.m2529d(kotlinType4M14951e2, kotlinType4M14951e3);
    }

    /* JADX INFO: renamed from: o */
    public final KotlinType2 m14959o(javaTypes6 javatypes6, JavaTypeAttributes attr) {
        KotlinType2 kotlinType2M14959o;
        Intrinsics.m19859f(attr, "attr");
        if (javatypes6 instanceof javaTypes5) {
            PrimitiveType type = ((javaTypes5) javatypes6).getType();
            KotlinType4 kotlinType4M4915R = type != null ? this.f13236a.m14415d().mo3424n().m4915R(type) : this.f13236a.m14415d().mo3424n().m4922Z();
            Intrinsics.m19856c(kotlinType4M4915R);
            return kotlinType4M4915R;
        }
        if (javatypes6 instanceof javaTypes4) {
            return m14958m((javaTypes4) javatypes6, attr);
        }
        if (javatypes6 instanceof javaTypes3) {
            return m14946l(this, (javaTypes3) javatypes6, attr, false, 4, null);
        }
        if (javatypes6 instanceof javaTypes2) {
            javaTypes6 javatypes6Mo7694D = ((javaTypes2) javatypes6).mo7694D();
            if (javatypes6Mo7694D != null && (kotlinType2M14959o = m14959o(javatypes6Mo7694D, attr)) != null) {
                return kotlinType2M14959o;
            }
            KotlinType4 kotlinType4M4942y = this.f13236a.m14415d().mo3424n().m4942y();
            Intrinsics.m19858e(kotlinType4M4942y, "getDefaultBound(...)");
            return kotlinType4M4942y;
        }
        if (javatypes6 == null) {
            KotlinType4 kotlinType4M4942y2 = this.f13236a.m14415d().mo3424n().m4942y();
            Intrinsics.m19858e(kotlinType4M4942y2, "getDefaultBound(...)");
            return kotlinType4M4942y2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + javatypes6);
    }

    /* JADX INFO: renamed from: p */
    public final TypeProjection m14960p(javaTypes6 javatypes6, JavaTypeAttributes javaTypeAttributes, TypeParameterDescriptor typeParameterDescriptor) {
        TypeProjection typeProjectionM2815t;
        if (!(javatypes6 instanceof javaTypes2)) {
            return new TypeProjectionImpl(Variance.INVARIANT, m14959o(javatypes6, javaTypeAttributes));
        }
        javaTypes2 javatypes2 = (javaTypes2) javatypes6;
        javaTypes6 javatypes6Mo7694D = javatypes2.mo7694D();
        Variance variance = javatypes2.mo7695J() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
        if (javatypes6Mo7694D == null || m14954h(variance, typeParameterDescriptor)) {
            typeProjectionM2815t = TypeUtils.m2815t(typeParameterDescriptor, javaTypeAttributes);
        } else {
            AnnotationDescriptor annotationDescriptorM8781a = utils5.m8781a(this.f13236a, javatypes2);
            KotlinType2 kotlinType2M14959o = m14959o(javatypes6Mo7694D, JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 7, null));
            if (annotationDescriptorM8781a != null) {
                kotlinType2M14959o = TypeUtils2.m4688x(kotlinType2M14959o, Annotations3.f5341b.m6143a(_Collections.m21881G0(kotlinType2M14959o.getAnnotations(), annotationDescriptorM8781a)));
            }
            typeProjectionM2815t = TypeUtils2.m4670f(kotlinType2M14959o, variance, typeParameterDescriptor);
        }
        Intrinsics.m19856c(typeProjectionM2815t);
        return typeProjectionM2815t;
    }
}
