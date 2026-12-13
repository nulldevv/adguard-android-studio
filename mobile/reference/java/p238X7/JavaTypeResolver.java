package p238X7;

import java.util.ArrayList;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.SpecialTypes;
import p009A8.TypeAttributes2;
import p009A8.TypeAttributes3;
import p009A8.TypeConstructor;
import p009A8.TypeParameterUpperBoundEraser;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.TypeUsage;
import p009A8.TypeUtils;
import p009A8.Variance;
import p029C8.ErrorType;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p068G7.PrimitiveType;
import p088I7.JavaToKotlinClassMapper;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p108K7.Annotations5;
import p188S7.utils5;
import p218V7.LazyJavaAnnotations;
import p218V7.context4;
import p218V7.resolvers2;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2683i;
import p258Z7.InterfaceC2699y;
import p258Z7.javaTypes;
import p258Z7.javaTypes2;
import p258Z7.javaTypes3;
import p258Z7.javaTypes4;
import p258Z7.javaTypes5;
import p258Z7.javaTypes6;
import p334f7.CollectionsJVM;
import p334f7.IndexedValue;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X7.d, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeResolver {

    /* JADX INFO: renamed from: a */
    public final context4 f12228a;

    /* JADX INFO: renamed from: b */
    public final resolvers2 f12229b;

    /* JADX INFO: renamed from: c */
    public final RawProjectionComputer f12230c;

    /* JADX INFO: renamed from: d */
    public final TypeParameterUpperBoundEraser f12231d;

    /* JADX INFO: renamed from: X7.d$a */
    /* JADX INFO: compiled from: JavaTypeResolver.kt */
    public static final class a extends Lambda implements InterfaceC10177a<KotlinType2> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TypeParameterDescriptor f12233i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ JavaTypeAttributes f12234j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TypeConstructor f12235k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ javaTypes4 f12236l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TypeParameterDescriptor typeParameterDescriptor, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor, javaTypes4 javatypes4) {
            super(0);
            this.f12233i = typeParameterDescriptor;
            this.f12234j = javaTypeAttributes;
            this.f12235k = typeConstructor;
            this.f12236l = javatypes4;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = JavaTypeResolver.this.f12231d;
            TypeParameterDescriptor typeParameterDescriptor = this.f12233i;
            JavaTypeAttributes javaTypeAttributes = this.f12234j;
            ClassifierDescriptor classifierDescriptorMo290r = this.f12235k.mo290r();
            return typeParameterUpperBoundEraser.m504c(typeParameterDescriptor, javaTypeAttributes.m13581k(classifierDescriptorMo290r != null ? classifierDescriptorMo290r.mo6912r() : null).m13580j(this.f12236l.mo9791z()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeResolver(context4 c10, resolvers2 typeParameterResolver) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(typeParameterResolver, "typeParameterResolver");
        this.f12228a = c10;
        this.f12229b = typeParameterResolver;
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f12230c = rawProjectionComputer;
        this.f12231d = new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ KotlinType2 m13587l(JavaTypeResolver javaTypeResolver, javaTypes3 javatypes3, JavaTypeAttributes javaTypeAttributes, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return javaTypeResolver.m13598k(javatypes3, javaTypeAttributes, z9);
    }

    /* JADX INFO: renamed from: n */
    public static final ErrorType m13588n(javaTypes4 javatypes4) {
        return ErrorUtils.m1470d(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, javatypes4.mo9790r());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13589b(javaTypes4 javatypes4, ClassDescriptor classDescriptor) {
        Variance varianceMo6911n;
        if (!javaTypes.m14096a((javaTypes6) _Collections.m28227y0(javatypes4.mo9788F()))) {
            return false;
        }
        List<TypeParameterDescriptor> parameters = JavaToKotlinClassMapper.f5470a.m6399b(classDescriptor).mo4437h().getParameters();
        Intrinsics3.m34266f(parameters, "getParameters(...)");
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) _Collections.m28227y0(parameters);
        return (typeParameterDescriptor == null || (varianceMo6911n = typeParameterDescriptor.mo6911n()) == null || varianceMo6911n == Variance.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX INFO: renamed from: c */
    public final List<TypeProjection> m13590c(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor) {
        boolean z9 = true;
        if (!javatypes4.mo9791z()) {
            if (javatypes4.mo9788F().isEmpty()) {
                List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
                Intrinsics3.m34266f(parameters, "getParameters(...)");
                if (!(!parameters.isEmpty())) {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
        }
        List<TypeParameterDescriptor> parameters2 = typeConstructor.getParameters();
        Intrinsics3.m34266f(parameters2, "getParameters(...)");
        if (z9) {
            return m13591d(javatypes4, parameters2, typeConstructor, javaTypeAttributes);
        }
        if (parameters2.size() != javatypes4.mo9788F().size()) {
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters2, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : parameters2) {
                ErrorTypeKind errorTypeKind = ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
                String strM29900d = typeParameterDescriptor.getName().m29900d();
                Intrinsics3.m34266f(strM29900d, "asString(...)");
                arrayList.add(new TypeProjectionImpl(ErrorUtils.m1470d(errorTypeKind, strM29900d)));
            }
            return _Collections.m28194Z0(arrayList);
        }
        Iterable<IndexedValue> iterableM28208g1 = _Collections.m28208g1(javatypes4.mo9788F());
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(iterableM28208g1, 10));
        for (IndexedValue indexedValue : iterableM28208g1) {
            int index = indexedValue.getIndex();
            javaTypes6 javatypes6 = (javaTypes6) indexedValue.m28248b();
            parameters2.size();
            TypeParameterDescriptor typeParameterDescriptor2 = parameters2.get(index);
            JavaTypeAttributes javaTypeAttributesM13585b = JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 7, null);
            Intrinsics3.m34264d(typeParameterDescriptor2);
            arrayList2.add(m13601p(javatypes6, javaTypeAttributesM13585b, typeParameterDescriptor2));
        }
        return _Collections.m28194Z0(arrayList2);
    }

    /* JADX INFO: renamed from: d */
    public final List<TypeProjection> m13591d(javaTypes4 javatypes4, List<? extends TypeParameterDescriptor> list, TypeConstructor typeConstructor, JavaTypeAttributes javaTypeAttributes) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            arrayList.add(TypeUtils2.m3305l(typeParameterDescriptor, null, javaTypeAttributes.mo608c()) ? TypeUtils.m588t(typeParameterDescriptor, javaTypeAttributes) : this.f12230c.mo605a(typeParameterDescriptor, javaTypeAttributes.m13580j(javatypes4.mo9791z()), this.f12231d, new SpecialTypes(this.f12228a.m12756e(), new a(typeParameterDescriptor, javaTypeAttributes, typeConstructor, javatypes4))));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m13592e(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes, KotlinType4 kotlinType4) {
        TypeAttributes2 typeAttributes2M415b;
        if (kotlinType4 == null || (typeAttributes2M415b = kotlinType4.mo252I0()) == null) {
            typeAttributes2M415b = TypeAttributes3.m415b(new LazyJavaAnnotations(this.f12228a, javatypes4, false, 4, null));
        }
        TypeAttributes2 typeAttributes2 = typeAttributes2M415b;
        TypeConstructor typeConstructorM13593f = m13593f(javatypes4, javaTypeAttributes);
        if (typeConstructorM13593f == null) {
            return null;
        }
        boolean zM13596i = m13596i(javaTypeAttributes);
        return (Intrinsics3.m34262b(kotlinType4 != null ? kotlinType4.mo253J0() : null, typeConstructorM13593f) && !javatypes4.mo9791z() && zM13596i) ? kotlinType4.mo262N0(true) : KotlinTypeFactory.m304j(typeAttributes2, typeConstructorM13593f, m13590c(javatypes4, javaTypeAttributes, typeConstructorM13593f), zM13596i, null, 16, null);
    }

    /* JADX INFO: renamed from: f */
    public final TypeConstructor m13593f(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes) {
        TypeConstructor typeConstructorMo4437h;
        InterfaceC2683i interfaceC2683iMo9789e = javatypes4.mo9789e();
        if (interfaceC2683iMo9789e == null) {
            return m13594g(javatypes4);
        }
        if (!(interfaceC2683iMo9789e instanceof InterfaceC2681g)) {
            if (interfaceC2683iMo9789e instanceof InterfaceC2699y) {
                TypeParameterDescriptor typeParameterDescriptorMo12763a = this.f12229b.mo12763a((InterfaceC2699y) interfaceC2683iMo9789e);
                if (typeParameterDescriptorMo12763a != null) {
                    return typeParameterDescriptorMo12763a.mo4437h();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + interfaceC2683iMo9789e);
        }
        InterfaceC2681g interfaceC2681g = (InterfaceC2681g) interfaceC2683iMo9789e;
        FqName fqNameMo9769d = interfaceC2681g.mo9769d();
        if (fqNameMo9769d != null) {
            ClassDescriptor classDescriptorM13597j = m13597j(javatypes4, javaTypeAttributes, fqNameMo9769d);
            if (classDescriptorM13597j == null) {
                classDescriptorM13597j = this.f12228a.m12752a().m12729n().mo12765a(interfaceC2681g);
            }
            return (classDescriptorM13597j == null || (typeConstructorMo4437h = classDescriptorM13597j.mo4437h()) == null) ? m13594g(javatypes4) : typeConstructorMo4437h;
        }
        throw new AssertionError("Class type should have a FQ name: " + interfaceC2683iMo9789e);
    }

    /* JADX INFO: renamed from: g */
    public final TypeConstructor m13594g(javaTypes4 javatypes4) {
        ClassId classIdM29853m = ClassId.m29853m(new FqName(javatypes4.mo9787A()));
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        TypeConstructor typeConstructorMo4437h = this.f12228a.m12752a().m12717b().m15803d().m39663r().m6871d(classIdM29853m, CollectionsJVM.m28616e(0)).mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        return typeConstructorMo4437h;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m13595h(Variance variance, TypeParameterDescriptor typeParameterDescriptor) {
        return (typeParameterDescriptor.mo6911n() == Variance.INVARIANT || variance == typeParameterDescriptor.mo6911n()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13596i(JavaTypeAttributes javaTypeAttributes) {
        return (javaTypeAttributes.m13577g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.m13578h() || javaTypeAttributes.mo607b() == TypeUsage.SUPERTYPE) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public final ClassDescriptor m13597j(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes, FqName fqName) {
        if (javaTypeAttributes.m13578h() && Intrinsics3.m34262b(fqName, JavaTypeResolver2.f12237a)) {
            return this.f12228a.m12752a().m12731p().m4012c();
        }
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f5470a;
        ClassDescriptor classDescriptorM6397f = JavaToKotlinClassMapper.m6397f(javaToKotlinClassMapper, fqName, this.f12228a.m12755d().mo1431o(), null, 4, null);
        if (classDescriptorM6397f == null) {
            return null;
        }
        return (javaToKotlinClassMapper.m6401d(classDescriptorM6397f) && (javaTypeAttributes.m13577g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.mo607b() == TypeUsage.SUPERTYPE || m13589b(javatypes4, classDescriptorM6397f))) ? javaToKotlinClassMapper.m6399b(classDescriptorM6397f) : classDescriptorM6397f;
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType2 m13598k(javaTypes3 arrayType, JavaTypeAttributes attr, boolean z9) {
        Intrinsics3.m34267g(arrayType, "arrayType");
        Intrinsics3.m34267g(attr, "attr");
        javaTypes6 javatypes6Mo9751q = arrayType.mo9751q();
        javaTypes5 javatypes5 = javatypes6Mo9751q instanceof javaTypes5 ? (javaTypes5) javatypes6Mo9751q : null;
        PrimitiveType type = javatypes5 != null ? javatypes5.getType() : null;
        LazyJavaAnnotations lazyJavaAnnotations = new LazyJavaAnnotations(this.f12228a, arrayType, true);
        if (type != null) {
            KotlinType4 kotlinType4M3972O = this.f12228a.m12755d().mo1431o().m3972O(type);
            Intrinsics3.m34264d(kotlinType4M3972O);
            KotlinType2 kotlinType2M3317x = TypeUtils2.m3317x(kotlinType4M3972O, new Annotations5(kotlinType4M3972O.getAnnotations(), lazyJavaAnnotations));
            Intrinsics3.m34265e(kotlinType2M3317x, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            KotlinType4 kotlinType4 = (KotlinType4) kotlinType2M3317x;
            return attr.m13578h() ? kotlinType4 : KotlinTypeFactory.m299d(kotlinType4, kotlinType4.mo262N0(true));
        }
        KotlinType2 kotlinType2M13600o = m13600o(javatypes6Mo9751q, JavaTypeAttributes2.m13585b(TypeUsage.COMMON, attr.m13578h(), false, null, 6, null));
        if (attr.m13578h()) {
            KotlinType4 kotlinType4M3989m = this.f12228a.m12755d().mo1431o().m3989m(z9 ? Variance.OUT_VARIANCE : Variance.INVARIANT, kotlinType2M13600o, lazyJavaAnnotations);
            Intrinsics3.m34266f(kotlinType4M3989m, "getArrayType(...)");
            return kotlinType4M3989m;
        }
        KotlinType4 kotlinType4M3989m2 = this.f12228a.m12755d().mo1431o().m3989m(Variance.INVARIANT, kotlinType2M13600o, lazyJavaAnnotations);
        Intrinsics3.m34266f(kotlinType4M3989m2, "getArrayType(...)");
        return KotlinTypeFactory.m299d(kotlinType4M3989m2, this.f12228a.m12755d().mo1431o().m3989m(Variance.OUT_VARIANCE, kotlinType2M13600o, lazyJavaAnnotations).mo262N0(true));
    }

    /* JADX INFO: renamed from: m */
    public final KotlinType2 m13599m(javaTypes4 javatypes4, JavaTypeAttributes javaTypeAttributes) {
        boolean z9 = (javaTypeAttributes.m13578h() || javaTypeAttributes.mo607b() == TypeUsage.SUPERTYPE) ? false : true;
        boolean zMo9791z = javatypes4.mo9791z();
        if (!zMo9791z && !z9) {
            KotlinType4 kotlinType4M13592e = m13592e(javatypes4, javaTypeAttributes, null);
            return kotlinType4M13592e != null ? kotlinType4M13592e : m13588n(javatypes4);
        }
        KotlinType4 kotlinType4M13592e2 = m13592e(javatypes4, javaTypeAttributes.m13582l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (kotlinType4M13592e2 == null) {
            return m13588n(javatypes4);
        }
        KotlinType4 kotlinType4M13592e3 = m13592e(javatypes4, javaTypeAttributes.m13582l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), kotlinType4M13592e2);
        if (kotlinType4M13592e3 == null) {
            return m13588n(javatypes4);
        }
        return zMo9791z ? new RawType2(kotlinType4M13592e2, kotlinType4M13592e3) : KotlinTypeFactory.m299d(kotlinType4M13592e2, kotlinType4M13592e3);
    }

    /* JADX INFO: renamed from: o */
    public final KotlinType2 m13600o(javaTypes6 javatypes6, JavaTypeAttributes attr) {
        KotlinType2 kotlinType2M13600o;
        Intrinsics3.m34267g(attr, "attr");
        if (javatypes6 instanceof javaTypes5) {
            PrimitiveType type = ((javaTypes5) javatypes6).getType();
            KotlinType4 kotlinType4M3974R = type != null ? this.f12228a.m12755d().mo1431o().m3974R(type) : this.f12228a.m12755d().mo1431o().m3981Z();
            Intrinsics3.m34264d(kotlinType4M3974R);
            return kotlinType4M3974R;
        }
        if (javatypes6 instanceof javaTypes4) {
            return m13599m((javaTypes4) javatypes6, attr);
        }
        if (javatypes6 instanceof javaTypes3) {
            return m13587l(this, (javaTypes3) javatypes6, attr, false, 4, null);
        }
        if (javatypes6 instanceof javaTypes2) {
            javaTypes6 javatypes6Mo9705D = ((javaTypes2) javatypes6).mo9705D();
            if (javatypes6Mo9705D != null && (kotlinType2M13600o = m13600o(javatypes6Mo9705D, attr)) != null) {
                return kotlinType2M13600o;
            }
            KotlinType4 kotlinType4M4001y = this.f12228a.m12755d().mo1431o().m4001y();
            Intrinsics3.m34266f(kotlinType4M4001y, "getDefaultBound(...)");
            return kotlinType4M4001y;
        }
        if (javatypes6 == null) {
            KotlinType4 kotlinType4M4001y2 = this.f12228a.m12755d().mo1431o().m4001y();
            Intrinsics3.m34266f(kotlinType4M4001y2, "getDefaultBound(...)");
            return kotlinType4M4001y2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + javatypes6);
    }

    /* JADX INFO: renamed from: p */
    public final TypeProjection m13601p(javaTypes6 javatypes6, JavaTypeAttributes javaTypeAttributes, TypeParameterDescriptor typeParameterDescriptor) {
        TypeProjection typeProjectionM588t;
        if (!(javatypes6 instanceof javaTypes2)) {
            return new TypeProjectionImpl(Variance.INVARIANT, m13600o(javatypes6, javaTypeAttributes));
        }
        javaTypes2 javatypes2 = (javaTypes2) javatypes6;
        javaTypes6 javatypes6Mo9705D = javatypes2.mo9705D();
        Variance variance = javatypes2.mo9706J() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
        if (javatypes6Mo9705D == null || m13595h(variance, typeParameterDescriptor)) {
            typeProjectionM588t = TypeUtils.m588t(typeParameterDescriptor, javaTypeAttributes);
        } else {
            AnnotationDescriptor annotationDescriptorM10910a = utils5.m10910a(this.f12228a, javatypes2);
            KotlinType2 kotlinType2M13600o = m13600o(javatypes6Mo9705D, JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 7, null));
            if (annotationDescriptorM10910a != null) {
                kotlinType2M13600o = TypeUtils2.m3317x(kotlinType2M13600o, Annotations3.f6132a.m7217a(_Collections.m28173G0(kotlinType2M13600o.getAnnotations(), annotationDescriptorM10910a)));
            }
            typeProjectionM588t = TypeUtils2.m3299f(kotlinType2M13600o, variance, typeParameterDescriptor);
        }
        Intrinsics3.m34264d(typeProjectionM588t);
        return typeProjectionM588t;
    }
}
