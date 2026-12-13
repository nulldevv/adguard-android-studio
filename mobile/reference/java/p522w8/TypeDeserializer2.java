package p522w8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p008A7.KDeclarationContainer;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.SpecialTypes2;
import p009A8.SpecialTypes4;
import p009A8.StarProjectionImpl;
import p009A8.StarProjectionImpl2;
import p009A8.TypeAttributeTranslator;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.Variance;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p068G7.functionTypes;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.findClassInModule;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p129M8.C1287n;
import p129M8._Sequences;
import p313d8.C7973q;
import p313d8.C7975s;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p335f8.Flags2;
import p335f8.protoTypeTableUtil;
import p368i8.ClassId;
import p368i8.FqName;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p543y8.DeserializedAnnotations;
import p543y8.DeserializedTypeParameterDescriptor;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w8.E, reason: use source file name */
/* JADX INFO: compiled from: TypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeDeserializer2 {

    /* JADX INFO: renamed from: a */
    public final context6 f41559a;

    /* JADX INFO: renamed from: b */
    public final TypeDeserializer2 f41560b;

    /* JADX INFO: renamed from: c */
    public final String f41561c;

    /* JADX INFO: renamed from: d */
    public final String f41562d;

    /* JADX INFO: renamed from: e */
    public final Function1<Integer, ClassifierDescriptor> f41563e;

    /* JADX INFO: renamed from: f */
    public final Function1<Integer, ClassifierDescriptor> f41564f;

    /* JADX INFO: renamed from: g */
    public final Map<Integer, TypeParameterDescriptor> f41565g;

    /* JADX INFO: renamed from: w8.E$a */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class a extends Lambda implements Function1<Integer, ClassifierDescriptor> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ClassifierDescriptor m39609a(int i10) {
            return TypeDeserializer2.this.m39595d(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ClassifierDescriptor invoke(Integer num) {
            return m39609a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: w8.E$b */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7973q f41568i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C7973q c7973q) {
            super(0);
            this.f41568i = c7973q;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AnnotationDescriptor> invoke() {
            return TypeDeserializer2.this.f41559a.m39677c().m39649d().mo15743g(this.f41568i, TypeDeserializer2.this.f41559a.m39681g());
        }
    }

    /* JADX INFO: renamed from: w8.E$c */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class c extends Lambda implements Function1<Integer, ClassifierDescriptor> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ClassifierDescriptor m39610a(int i10) {
            return TypeDeserializer2.this.m39597f(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ClassifierDescriptor invoke(Integer num) {
            return m39610a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: w8.E$d */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public /* synthetic */ class d extends FunctionReference implements Function1<ClassId, ClassId> {

        /* JADX INFO: renamed from: e */
        public static final d f41570e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ClassId invoke(ClassId p10) {
            Intrinsics3.m34267g(p10, "p0");
            return p10.m29857g();
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "getOuterClassId";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(ClassId.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }
    }

    /* JADX INFO: renamed from: w8.E$e */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class e extends Lambda implements Function1<C7973q, C7973q> {
        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C7973q invoke(C7973q it) {
            Intrinsics3.m34267g(it, "it");
            return protoTypeTableUtil.m28696j(it, TypeDeserializer2.this.f41559a.m39684j());
        }
    }

    /* JADX INFO: renamed from: w8.E$f */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class f extends Lambda implements Function1<C7973q, Integer> {

        /* JADX INFO: renamed from: e */
        public static final f f41572e = new f();

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(C7973q it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(it.m27203U());
        }
    }

    public TypeDeserializer2(context6 c10, TypeDeserializer2 typeDeserializer2, List<C7975s> typeParameterProtos, String debugName, String containerPresentableName) {
        Map<Integer, TypeParameterDescriptor> linkedHashMap;
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(typeParameterProtos, "typeParameterProtos");
        Intrinsics3.m34267g(debugName, "debugName");
        Intrinsics3.m34267g(containerPresentableName, "containerPresentableName");
        this.f41559a = c10;
        this.f41560b = typeDeserializer2;
        this.f41561c = debugName;
        this.f41562d = containerPresentableName;
        this.f41563e = c10.m39682h().mo40852i(new a());
        this.f41564f = c10.m39682h().mo40852i(new c());
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = Maps2.m28278h();
        } else {
            linkedHashMap = new LinkedHashMap<>();
            int i10 = 0;
            for (C7975s c7975s : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(c7975s.m27357M()), new DeserializedTypeParameterDescriptor(this.f41559a, c7975s, i10));
                i10++;
            }
        }
        this.f41565g = linkedHashMap;
    }

    /* JADX INFO: renamed from: m */
    public static final List<C7973q.b> m39592m(C7973q c7973q, TypeDeserializer2 typeDeserializer2) {
        List<C7973q.b> listM27204V = c7973q.m27204V();
        Intrinsics3.m34266f(listM27204V, "getArgumentList(...)");
        C7973q c7973qM28696j = protoTypeTableUtil.m28696j(c7973q, typeDeserializer2.f41559a.m39684j());
        List<C7973q.b> listM39592m = c7973qM28696j != null ? m39592m(c7973qM28696j, typeDeserializer2) : null;
        if (listM39592m == null) {
            listM39592m = Collections4.m28624m();
        }
        return _Collections.m28174H0(listM27204V, listM39592m);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ KotlinType4 m39593n(TypeDeserializer2 typeDeserializer2, C7973q c7973q, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return typeDeserializer2.m39603l(c7973q, z9);
    }

    /* JADX INFO: renamed from: t */
    public static final ClassDescriptor m39594t(TypeDeserializer2 typeDeserializer2, C7973q c7973q, int i10) {
        ClassId classIdM39715a = NameResolverUtil.m39715a(typeDeserializer2.f41559a.m39681g(), i10);
        List<Integer> listM8223G = _Sequences.m8223G(_Sequences.m8239y(C1287n.m8213h(c7973q, typeDeserializer2.new e()), f.f41572e));
        int iM8227m = _Sequences.m8227m(C1287n.m8213h(classIdM39715a, d.f41570e));
        while (listM8223G.size() < iM8227m) {
            listM8223G.add(0);
        }
        return typeDeserializer2.f41559a.m39677c().m39663r().m6871d(classIdM39715a, listM8223G);
    }

    /* JADX INFO: renamed from: d */
    public final ClassifierDescriptor m39595d(int i10) {
        ClassId classIdM39715a = NameResolverUtil.m39715a(this.f41559a.m39681g(), i10);
        return classIdM39715a.m29861k() ? this.f41559a.m39677c().m39647b(classIdM39715a) : findClassInModule.m6988b(this.f41559a.m39677c().m39662q(), classIdM39715a);
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m39596e(int i10) {
        if (NameResolverUtil.m39715a(this.f41559a.m39681g(), i10).m29861k()) {
            return this.f41559a.m39677c().m39660o().mo39695a();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final ClassifierDescriptor m39597f(int i10) {
        ClassId classIdM39715a = NameResolverUtil.m39715a(this.f41559a.m39681g(), i10);
        if (classIdM39715a.m29861k()) {
            return null;
        }
        return findClassInModule.m6990d(this.f41559a.m39677c().m39662q(), classIdM39715a);
    }

    /* JADX INFO: renamed from: g */
    public final KotlinType4 m39598g(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        KotlinBuiltIns kotlinBuiltInsM3302i = TypeUtils2.m3302i(kotlinType2);
        Annotations3 annotations = kotlinType2.getAnnotations();
        KotlinType2 kotlinType2M3909k = functionTypes.m3909k(kotlinType2);
        List<KotlinType2> listM3903e = functionTypes.m3903e(kotlinType2);
        List listM28203e0 = _Collections.m28203e0(functionTypes.m3911m(kotlinType2), 1);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28203e0, 10));
        Iterator it = listM28203e0.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        return functionTypes.m3900b(kotlinBuiltInsM3302i, annotations, kotlinType2M3909k, listM3903e, arrayList, null, kotlinType3, true).mo262N0(kotlinType2.mo254K0());
    }

    /* JADX INFO: renamed from: h */
    public final KotlinType4 m39599h(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z9) {
        KotlinType4 kotlinType4M39600i;
        int size;
        int size2 = typeConstructor.getParameters().size() - list.size();
        if (size2 != 0) {
            kotlinType4M39600i = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                TypeConstructor typeConstructorMo4437h = typeConstructor.mo287o().m3979X(size).mo4437h();
                Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
                kotlinType4M39600i = KotlinTypeFactory.m304j(typeAttributes2, typeConstructorMo4437h, list, z9, null, 16, null);
            }
        } else {
            kotlinType4M39600i = m39600i(typeAttributes2, typeConstructor, list, z9);
        }
        return kotlinType4M39600i == null ? ErrorUtils.f890a.m1475f(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, list, typeConstructor, new String[0]) : kotlinType4M39600i;
    }

    /* JADX INFO: renamed from: i */
    public final KotlinType4 m39600i(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z9) {
        KotlinType4 kotlinType4M304j = KotlinTypeFactory.m304j(typeAttributes2, typeConstructor, list, z9, null, 16, null);
        if (functionTypes.m3915q(kotlinType4M304j)) {
            return m39605p(kotlinType4M304j);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final List<TypeParameterDescriptor> m39601j() {
        return _Collections.m28194Z0(this.f41565g.values());
    }

    /* JADX INFO: renamed from: k */
    public final TypeParameterDescriptor m39602k(int i10) {
        TypeParameterDescriptor typeParameterDescriptor = this.f41565g.get(Integer.valueOf(i10));
        if (typeParameterDescriptor != null) {
            return typeParameterDescriptor;
        }
        TypeDeserializer2 typeDeserializer2 = this.f41560b;
        if (typeDeserializer2 != null) {
            return typeDeserializer2.m39602k(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final KotlinType4 m39603l(C7973q proto, boolean z9) {
        KotlinType4 kotlinType4M304j;
        KotlinType4 kotlinType4M342j;
        Intrinsics3.m34267g(proto, "proto");
        KotlinType4 kotlinType4M39596e = proto.m27219m0() ? m39596e(proto.m27205W()) : proto.m27227u0() ? m39596e(proto.m27214h0()) : null;
        if (kotlinType4M39596e != null) {
            return kotlinType4M39596e;
        }
        TypeConstructor typeConstructorM39608s = m39608s(proto);
        if (ErrorUtils.m1471m(typeConstructorM39608s.mo290r())) {
            return ErrorUtils.f890a.m1473c(ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, typeConstructorM39608s, typeConstructorM39608s.toString());
        }
        DeserializedAnnotations deserializedAnnotations = new DeserializedAnnotations(this.f41559a.m39682h(), new b(proto));
        TypeAttributes2 typeAttributes2M39604o = m39604o(this.f41559a.m39677c().m39667v(), deserializedAnnotations, typeConstructorM39608s, this.f41559a.m39679e());
        List<C7973q.b> listM39592m = m39592m(proto, this);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM39592m, 10));
        int i10 = 0;
        for (Object obj : listM39592m) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            List<TypeParameterDescriptor> parameters = typeConstructorM39608s.getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            arrayList.add(m39607r((TypeParameterDescriptor) _Collections.m28217o0(parameters, i10), (C7973q.b) obj));
            i10 = i11;
        }
        List<? extends TypeProjection> listM28194Z0 = _Collections.m28194Z0(arrayList);
        ClassifierDescriptor classifierDescriptorMo290r = typeConstructorM39608s.mo290r();
        if (z9 && (classifierDescriptorMo290r instanceof TypeAliasDescriptor)) {
            KotlinType4 kotlinType4M298b = KotlinTypeFactory.m298b((TypeAliasDescriptor) classifierDescriptorMo290r, listM28194Z0);
            kotlinType4M304j = kotlinType4M298b.mo262N0(KotlinType3.m315b(kotlinType4M298b) || proto.m27211e0()).mo264P0(m39604o(this.f41559a.m39677c().m39667v(), Annotations3.f6132a.m7217a(_Collections.m28172F0(deserializedAnnotations, kotlinType4M298b.getAnnotations())), typeConstructorM39608s, this.f41559a.m39679e()));
        } else {
            Boolean boolMo28671d = Flags2.f31962a.mo28671d(proto.m27207a0());
            Intrinsics3.m34266f(boolMo28671d, "get(...)");
            if (boolMo28671d.booleanValue()) {
                kotlinType4M304j = m39599h(typeAttributes2M39604o, typeConstructorM39608s, listM28194Z0, proto.m27211e0());
            } else {
                kotlinType4M304j = KotlinTypeFactory.m304j(typeAttributes2M39604o, typeConstructorM39608s, listM28194Z0, proto.m27211e0(), null, 16, null);
                Boolean boolMo28671d2 = Flags2.f31963b.mo28671d(proto.m27207a0());
                Intrinsics3.m34266f(boolMo28671d2, "get(...)");
                if (boolMo28671d2.booleanValue()) {
                    SpecialTypes4 specialTypes4M524c = SpecialTypes4.a.m524c(SpecialTypes4.f411k, kotlinType4M304j, true, false, 4, null);
                    if (specialTypes4M524c == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + kotlinType4M304j + CoreConstants.SINGLE_QUOTE_CHAR).toString());
                    }
                    kotlinType4M304j = specialTypes4M524c;
                }
            }
        }
        C7973q c7973qM28687a = protoTypeTableUtil.m28687a(proto, this.f41559a.m39684j());
        return (c7973qM28687a == null || (kotlinType4M342j = SpecialTypes2.m342j(kotlinType4M304j, m39603l(c7973qM28687a, false))) == null) ? kotlinType4M304j : kotlinType4M342j;
    }

    /* JADX INFO: renamed from: o */
    public final TypeAttributes2 m39604o(List<? extends TypeAttributeTranslator> list, Annotations3 annotations3, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeAttributeTranslator) it.next()).mo396a(annotations3, typeConstructor, declarationDescriptor));
        }
        return TypeAttributes2.f335i.m410h(Iterables2.m28637z(arrayList));
    }

    /* JADX INFO: renamed from: p */
    public final KotlinType4 m39605p(KotlinType2 kotlinType2) {
        KotlinType2 type;
        TypeProjection typeProjection = (TypeProjection) _Collections.m28227y0(functionTypes.m3911m(kotlinType2));
        if (typeProjection == null || (type = typeProjection.getType()) == null) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo290r = type.mo253J0().mo290r();
        FqName fqNameM37639l = classifierDescriptorMo290r != null ? DescriptorUtils2.m37639l(classifierDescriptorMo290r) : null;
        if (type.mo251H0().size() != 1 || (!Intrinsics3.m34262b(fqNameM37639l, StandardNames.f2747t) && !Intrinsics3.m34262b(fqNameM37639l, TypeDeserializer3.f41573a))) {
            return (KotlinType4) kotlinType2;
        }
        KotlinType2 type2 = ((TypeProjection) _Collections.m28179M0(type.mo251H0())).getType();
        Intrinsics3.m34266f(type2, "getType(...)");
        DeclarationDescriptor declarationDescriptorM39679e = this.f41559a.m39679e();
        CallableDescriptor callableDescriptor = declarationDescriptorM39679e instanceof CallableDescriptor ? (CallableDescriptor) declarationDescriptorM39679e : null;
        return Intrinsics3.m34262b(callableDescriptor != null ? DescriptorUtils2.m37635h(callableDescriptor) : null, suspendFunctionTypeUtil.f41557a) ? m39598g(kotlinType2, type2) : m39598g(kotlinType2, type2);
    }

    /* JADX INFO: renamed from: q */
    public final KotlinType2 m39606q(C7973q proto) {
        Intrinsics3.m34267g(proto, "proto");
        if (!proto.m27221o0()) {
            return m39603l(proto, true);
        }
        String string = this.f41559a.m39681g().getString(proto.m27208b0());
        KotlinType4 kotlinType4M39593n = m39593n(this, proto, false, 2, null);
        C7973q c7973qM28692f = protoTypeTableUtil.m28692f(proto, this.f41559a.m39684j());
        Intrinsics3.m34264d(c7973qM28692f);
        return this.f41559a.m39677c().m39658m().mo15817a(proto, string, kotlinType4M39593n, m39593n(this, c7973qM28692f, false, 2, null));
    }

    /* JADX INFO: renamed from: r */
    public final TypeProjection m39607r(TypeParameterDescriptor typeParameterDescriptor, C7973q.b bVar) {
        if (bVar.m27245x() == C7973q.b.c.STAR) {
            return typeParameterDescriptor == null ? new StarProjectionImpl(this.f41559a.m39677c().m39662q().mo1431o()) : new StarProjectionImpl2(typeParameterDescriptor);
        }
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f41545a;
        C7973q.b.c cVarM27245x = bVar.m27245x();
        Intrinsics3.m34266f(cVarM27245x, "getProjection(...)");
        Variance varianceM39585c = protoEnumFlags.m39585c(cVarM27245x);
        C7973q c7973qM28702p = protoTypeTableUtil.m28702p(bVar, this.f41559a.m39684j());
        return c7973qM28702p == null ? new TypeProjectionImpl(ErrorUtils.m1470d(ErrorTypeKind.NO_RECORDED_TYPE, bVar.toString())) : new TypeProjectionImpl(varianceM39585c, m39606q(c7973qM28702p));
    }

    /* JADX INFO: renamed from: s */
    public final TypeConstructor m39608s(C7973q c7973q) {
        ClassifierDescriptor classifierDescriptorInvoke;
        Object next;
        if (c7973q.m27219m0()) {
            classifierDescriptorInvoke = this.f41563e.invoke(Integer.valueOf(c7973q.m27205W()));
            if (classifierDescriptorInvoke == null) {
                classifierDescriptorInvoke = m39594t(this, c7973q, c7973q.m27205W());
            }
        } else if (c7973q.m27228v0()) {
            classifierDescriptorInvoke = m39602k(c7973q.m27215i0());
            if (classifierDescriptorInvoke == null) {
                return ErrorUtils.f890a.m1474e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(c7973q.m27215i0()), this.f41562d);
            }
        } else if (c7973q.m27229w0()) {
            String string = this.f41559a.m39681g().getString(c7973q.m27216j0());
            Iterator<T> it = m39601j().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((TypeParameterDescriptor) next).getName().m29900d(), string));
            classifierDescriptorInvoke = (TypeParameterDescriptor) next;
            if (classifierDescriptorInvoke == null) {
                return ErrorUtils.f890a.m1474e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, this.f41559a.m39679e().toString());
            }
        } else {
            if (!c7973q.m27227u0()) {
                return ErrorUtils.f890a.m1474e(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
            }
            classifierDescriptorInvoke = this.f41564f.invoke(Integer.valueOf(c7973q.m27214h0()));
            if (classifierDescriptorInvoke == null) {
                classifierDescriptorInvoke = m39594t(this, c7973q, c7973q.m27214h0());
            }
        }
        TypeConstructor typeConstructorMo4437h = classifierDescriptorInvoke.mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        return typeConstructorMo4437h;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f41561c);
        if (this.f41560b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f41560b.f41561c;
        }
        sb.append(str);
        return sb.toString();
    }
}
