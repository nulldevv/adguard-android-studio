package p044E7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p062G7.DeserializedAnnotations;
import p062G7.DeserializedTypeParameterDescriptor;
import p079I6.KDeclarationContainer;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.SpecialTypes2;
import p080I7.SpecialTypes4;
import p080I7.StarProjectionImpl;
import p080I7.StarProjectionImpl2;
import p080I7.TypeAttributeTranslator;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.Variance;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p133O6.functionTypes;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.findClassInModule;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p188U7.C1583n;
import p188U7._Sequences;
import p367l7.C6543q;
import p367l7.C6545s;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p387n7.Flags2;
import p387n7.protoTypeTableUtil;
import p417q7.ClassId;
import p417q7.FqName;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E7.E, reason: use source file name */
/* JADX INFO: compiled from: TypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeDeserializer2 {

    /* JADX INFO: renamed from: a */
    public final context2 f1017a;

    /* JADX INFO: renamed from: b */
    public final TypeDeserializer2 f1018b;

    /* JADX INFO: renamed from: c */
    public final String f1019c;

    /* JADX INFO: renamed from: d */
    public final String f1020d;

    /* JADX INFO: renamed from: e */
    public final Function1<Integer, ClassifierDescriptor> f1021e;

    /* JADX INFO: renamed from: f */
    public final Function1<Integer, ClassifierDescriptor> f1022f;

    /* JADX INFO: renamed from: g */
    public final Map<Integer, TypeParameterDescriptor> f1023g;

    /* JADX INFO: renamed from: E7.E$a */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class a extends Lambda implements Function1<Integer, ClassifierDescriptor> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ClassifierDescriptor m1228a(int i9) {
            return TypeDeserializer2.this.m1214d(i9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ClassifierDescriptor invoke(Integer num) {
            return m1228a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: E7.E$b */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C6543q f1026i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6543q c6543q) {
            super(0);
            this.f1026i = c6543q;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends AnnotationDescriptor> invoke() {
            return TypeDeserializer2.this.f1017a.m1313c().m1285d().mo1254h(this.f1026i, TypeDeserializer2.this.f1017a.m1317g());
        }
    }

    /* JADX INFO: renamed from: E7.E$c */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class c extends Lambda implements Function1<Integer, ClassifierDescriptor> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ClassifierDescriptor m1229a(int i9) {
            return TypeDeserializer2.this.m1216f(i9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ClassifierDescriptor invoke(Integer num) {
            return m1229a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: E7.E$d */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public /* synthetic */ class d extends FunctionReference implements Function1<ClassId, ClassId> {

        /* JADX INFO: renamed from: e */
        public static final d f1028e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "getOuterClassId";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(ClassId.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final ClassId invoke(ClassId p9) {
            Intrinsics.m19859f(p9, "p0");
            return p9.m23554g();
        }
    }

    /* JADX INFO: renamed from: E7.E$e */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class e extends Lambda implements Function1<C6543q, C6543q> {
        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6543q invoke(C6543q it) {
            Intrinsics.m19859f(it, "it");
            return protoTypeTableUtil.m22397j(it, TypeDeserializer2.this.f1017a.m1320j());
        }
    }

    /* JADX INFO: renamed from: E7.E$f */
    /* JADX INFO: compiled from: TypeDeserializer.kt */
    public static final class f extends Lambda implements Function1<C6543q, Integer> {

        /* JADX INFO: renamed from: e */
        public static final f f1030e = new f();

        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(C6543q it) {
            Intrinsics.m19859f(it, "it");
            return Integer.valueOf(it.m20816U());
        }
    }

    public TypeDeserializer2(context2 c9, TypeDeserializer2 typeDeserializer2, List<C6545s> typeParameterProtos, String debugName, String containerPresentableName) {
        Map<Integer, TypeParameterDescriptor> linkedHashMap;
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(typeParameterProtos, "typeParameterProtos");
        Intrinsics.m19859f(debugName, "debugName");
        Intrinsics.m19859f(containerPresentableName, "containerPresentableName");
        this.f1017a = c9;
        this.f1018b = typeDeserializer2;
        this.f1019c = debugName;
        this.f1020d = containerPresentableName;
        this.f1021e = c9.m1318h().mo2310i(new a());
        this.f1022f = c9.m1318h().mo2310i(new c());
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = Maps2.m21986h();
        } else {
            linkedHashMap = new LinkedHashMap<>();
            int i9 = 0;
            for (C6545s c6545s : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(c6545s.m20970M()), new DeserializedTypeParameterDescriptor(this.f1017a, c6545s, i9));
                i9++;
            }
        }
        this.f1023g = linkedHashMap;
    }

    /* JADX INFO: renamed from: m */
    public static final List<C6543q.b> m1211m(C6543q c6543q, TypeDeserializer2 typeDeserializer2) {
        List<C6543q.b> listM20817V = c6543q.m20817V();
        Intrinsics.m19858e(listM20817V, "getArgumentList(...)");
        C6543q c6543qM22397j = protoTypeTableUtil.m22397j(c6543q, typeDeserializer2.f1017a.m1320j());
        List<C6543q.b> listM1211m = c6543qM22397j != null ? m1211m(c6543qM22397j, typeDeserializer2) : null;
        if (listM1211m == null) {
            listM1211m = Collections5.m22325m();
        }
        return _Collections.m21882H0(listM20817V, listM1211m);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ KotlinType4 m1212n(TypeDeserializer2 typeDeserializer2, C6543q c6543q, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = true;
        }
        return typeDeserializer2.m1222l(c6543q, z9);
    }

    /* JADX INFO: renamed from: t */
    public static final ClassDescriptor m1213t(TypeDeserializer2 typeDeserializer2, C6543q c6543q, int i9) {
        ClassId classIdM1356a = NameResolverUtil.m1356a(typeDeserializer2.f1017a.m1317g(), i9);
        List<Integer> listM6911F = _Sequences.m6911F(_Sequences.m6927y(C1583n.m6903i(c6543q, typeDeserializer2.new e()), f.f1030e));
        int iM6915m = _Sequences.m6915m(C1583n.m6903i(classIdM1356a, d.f1028e));
        while (listM6911F.size() < iM6915m) {
            listM6911F.add(0);
        }
        return typeDeserializer2.f1017a.m1313c().m1299r().m5759d(classIdM1356a, listM6911F);
    }

    /* JADX INFO: renamed from: d */
    public final ClassifierDescriptor m1214d(int i9) {
        ClassId classIdM1356a = NameResolverUtil.m1356a(this.f1017a.m1317g(), i9);
        return classIdM1356a.m23558k() ? this.f1017a.m1313c().m1283b(classIdM1356a) : findClassInModule.m5867b(this.f1017a.m1313c().m1298q(), classIdM1356a);
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m1215e(int i9) {
        if (NameResolverUtil.m1356a(this.f1017a.m1317g(), i9).m23558k()) {
            return this.f1017a.m1313c().m1296o().mo1336a();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final ClassifierDescriptor m1216f(int i9) {
        ClassId classIdM1356a = NameResolverUtil.m1356a(this.f1017a.m1317g(), i9);
        if (classIdM1356a.m23558k()) {
            return null;
        }
        return findClassInModule.m5869d(this.f1017a.m1313c().m1298q(), classIdM1356a);
    }

    /* JADX INFO: renamed from: g */
    public final KotlinType4 m1217g(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        KotlinBuiltIns kotlinBuiltInsM4673i = TypeUtils2.m4673i(kotlinType2);
        Annotations3 annotations = kotlinType2.getAnnotations();
        KotlinType2 kotlinType2M4850k = functionTypes.m4850k(kotlinType2);
        List<KotlinType2> listM4844e = functionTypes.m4844e(kotlinType2);
        List listM21911e0 = _Collections.m21911e0(functionTypes.m4852m(kotlinType2), 1);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21911e0, 10));
        Iterator it = listM21911e0.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        return functionTypes.m4841b(kotlinBuiltInsM4673i, annotations, kotlinType2M4850k, listM4844e, arrayList, null, kotlinType3, true).mo2493N0(kotlinType2.mo2486K0());
    }

    /* JADX INFO: renamed from: h */
    public final KotlinType4 m1218h(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z9) {
        KotlinType4 kotlinType4M1219i;
        int size;
        int size2 = typeConstructor.getParameters().size() - list.size();
        if (size2 != 0) {
            kotlinType4M1219i = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                TypeConstructor typeConstructorMo1811h = typeConstructor.mo2519n().m4920X(size).mo1811h();
                Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
                kotlinType4M1219i = KotlinTypeFactory.m2534j(typeAttributes2, typeConstructorMo1811h, list, z9, null, 16, null);
            }
        } else {
            kotlinType4M1219i = m1219i(typeAttributes2, typeConstructor, list, z9);
        }
        return kotlinType4M1219i == null ? ErrorUtils.f2803a.m3460f(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, list, typeConstructor, new String[0]) : kotlinType4M1219i;
    }

    /* JADX INFO: renamed from: i */
    public final KotlinType4 m1219i(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z9) {
        KotlinType4 kotlinType4M2534j = KotlinTypeFactory.m2534j(typeAttributes2, typeConstructor, list, z9, null, 16, null);
        if (functionTypes.m4856q(kotlinType4M2534j)) {
            return m1224p(kotlinType4M2534j);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final List<TypeParameterDescriptor> m1220j() {
        return _Collections.m21902Z0(this.f1023g.values());
    }

    /* JADX INFO: renamed from: k */
    public final TypeParameterDescriptor m1221k(int i9) {
        TypeParameterDescriptor typeParameterDescriptor = this.f1023g.get(Integer.valueOf(i9));
        if (typeParameterDescriptor != null) {
            return typeParameterDescriptor;
        }
        TypeDeserializer2 typeDeserializer2 = this.f1018b;
        if (typeDeserializer2 != null) {
            return typeDeserializer2.m1221k(i9);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final KotlinType4 m1222l(C6543q proto, boolean z9) {
        KotlinType4 kotlinType4M2534j;
        KotlinType4 kotlinType4M2572j;
        Intrinsics.m19859f(proto, "proto");
        KotlinType4 kotlinType4M1215e = proto.m20832m0() ? m1215e(proto.m20818X()) : proto.m20840u0() ? m1215e(proto.m20827h0()) : null;
        if (kotlinType4M1215e != null) {
            return kotlinType4M1215e;
        }
        TypeConstructor typeConstructorM1227s = m1227s(proto);
        if (ErrorUtils.m3456m(typeConstructorM1227s.mo1839w())) {
            return ErrorUtils.f2803a.m3458c(ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, typeConstructorM1227s, typeConstructorM1227s.toString());
        }
        DeserializedAnnotations deserializedAnnotations = new DeserializedAnnotations(this.f1017a.m1318h(), new b(proto));
        TypeAttributes2 typeAttributes2M1223o = m1223o(this.f1017a.m1313c().m1303v(), deserializedAnnotations, typeConstructorM1227s, this.f1017a.m1315e());
        List<C6543q.b> listM1211m = m1211m(proto, this);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM1211m, 10));
        int i9 = 0;
        for (Object obj : listM1211m) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            List<TypeParameterDescriptor> parameters = typeConstructorM1227s.getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            arrayList.add(m1226r((TypeParameterDescriptor) _Collections.m21926p0(parameters, i9), (C6543q.b) obj));
            i9 = i10;
        }
        List<? extends TypeProjection> listM21902Z0 = _Collections.m21902Z0(arrayList);
        ClassifierDescriptor classifierDescriptorMo1837q = typeConstructorM1227s.mo1839w();
        if (z9 && (classifierDescriptorMo1837q instanceof TypeAliasDescriptor)) {
            KotlinType4 kotlinType4M2528b = KotlinTypeFactory.m2528b((TypeAliasDescriptor) classifierDescriptorMo1837q, listM21902Z0);
            kotlinType4M2534j = kotlinType4M2528b.mo2493N0(KotlinType3.m2545b(kotlinType4M2528b) || proto.m20824e0()).mo2495P0(m1223o(this.f1017a.m1313c().m1303v(), Annotations3.f5341b.m6143a(_Collections.m21880F0(deserializedAnnotations, kotlinType4M2528b.getAnnotations())), typeConstructorM1227s, this.f1017a.m1315e()));
        } else {
            Boolean boolMo22372d = Flags2.f18852a.mo22372d(proto.m20820a0());
            Intrinsics.m19858e(boolMo22372d, "get(...)");
            if (boolMo22372d.booleanValue()) {
                kotlinType4M2534j = m1218h(typeAttributes2M1223o, typeConstructorM1227s, listM21902Z0, proto.m20824e0());
            } else {
                kotlinType4M2534j = KotlinTypeFactory.m2534j(typeAttributes2M1223o, typeConstructorM1227s, listM21902Z0, proto.m20824e0(), null, 16, null);
                Boolean boolMo22372d2 = Flags2.f18853b.mo22372d(proto.m20820a0());
                Intrinsics.m19858e(boolMo22372d2, "get(...)");
                if (boolMo22372d2.booleanValue()) {
                    SpecialTypes4 specialTypes4M2751c = SpecialTypes4.a.m2751c(SpecialTypes4.f2328k, kotlinType4M2534j, true, false, 4, null);
                    if (specialTypes4M2751c == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + kotlinType4M2534j + CoreConstants.SINGLE_QUOTE_CHAR).toString());
                    }
                    kotlinType4M2534j = specialTypes4M2751c;
                }
            }
        }
        C6543q c6543qM22388a = protoTypeTableUtil.m22388a(proto, this.f1017a.m1320j());
        return (c6543qM22388a == null || (kotlinType4M2572j = SpecialTypes2.m2572j(kotlinType4M2534j, m1222l(c6543qM22388a, false))) == null) ? kotlinType4M2534j : kotlinType4M2572j;
    }

    /* JADX INFO: renamed from: o */
    public final TypeAttributes2 m1223o(List<? extends TypeAttributeTranslator> list, Annotations3 annotations3, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeAttributeTranslator) it.next()).mo2625a(annotations3, typeConstructor, declarationDescriptor));
        }
        return TypeAttributes2.f2252i.m2639h(Iterables2.m22338z(arrayList));
    }

    /* JADX INFO: renamed from: p */
    public final KotlinType4 m1224p(KotlinType2 kotlinType2) {
        KotlinType2 type;
        TypeProjection typeProjection = (TypeProjection) _Collections.m21936z0(functionTypes.m4852m(kotlinType2));
        if (typeProjection == null || (type = typeProjection.getType()) == null) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo1837q = type.mo2485J0().mo1839w();
        FqName fqNameM26264l = classifierDescriptorMo1837q != null ? DescriptorUtils2.m26264l(classifierDescriptorMo1837q) : null;
        if (type.mo2483H0().size() != 1 || (!Intrinsics.m19854a(fqNameM26264l, StandardNames.f4081t) && !Intrinsics.m19854a(fqNameM26264l, TypeDeserializer3.f1031a))) {
            return (KotlinType4) kotlinType2;
        }
        KotlinType2 type2 = ((TypeProjection) _Collections.m21887M0(type.mo2483H0())).getType();
        Intrinsics.m19858e(type2, "getType(...)");
        DeclarationDescriptor declarationDescriptorM1315e = this.f1017a.m1315e();
        CallableDescriptor callableDescriptor = declarationDescriptorM1315e instanceof CallableDescriptor ? (CallableDescriptor) declarationDescriptorM1315e : null;
        return Intrinsics.m19854a(callableDescriptor != null ? DescriptorUtils2.m26260h(callableDescriptor) : null, suspendFunctionTypeUtil.f1015a) ? m1217g(kotlinType2, type2) : m1217g(kotlinType2, type2);
    }

    /* JADX INFO: renamed from: q */
    public final KotlinType2 m1225q(C6543q proto) {
        Intrinsics.m19859f(proto, "proto");
        if (!proto.m20834o0()) {
            return m1222l(proto, true);
        }
        String string = this.f1017a.m1317g().getString(proto.m20821b0());
        KotlinType4 kotlinType4M1212n = m1212n(this, proto, false, 2, null);
        C6543q c6543qM22393f = protoTypeTableUtil.m22393f(proto, this.f1017a.m1320j());
        Intrinsics.m19856c(c6543qM22393f);
        return this.f1017a.m1313c().m1294m().mo1334a(proto, string, kotlinType4M1212n, m1212n(this, c6543qM22393f, false, 2, null));
    }

    /* JADX INFO: renamed from: r */
    public final TypeProjection m1226r(TypeParameterDescriptor typeParameterDescriptor, C6543q.b bVar) {
        if (bVar.m20858x() == C6543q.b.c.STAR) {
            return typeParameterDescriptor == null ? new StarProjectionImpl(this.f1017a.m1313c().m1298q().mo3424n()) : new StarProjectionImpl2(typeParameterDescriptor);
        }
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f1003a;
        C6543q.b.c cVarM20858x = bVar.m20858x();
        Intrinsics.m19858e(cVarM20858x, "getProjection(...)");
        Variance varianceM1204c = protoEnumFlags.m1204c(cVarM20858x);
        C6543q c6543qM22403p = protoTypeTableUtil.m22403p(bVar, this.f1017a.m1320j());
        return c6543qM22403p == null ? new TypeProjectionImpl(ErrorUtils.m3455d(ErrorTypeKind.NO_RECORDED_TYPE, bVar.toString())) : new TypeProjectionImpl(varianceM1204c, m1225q(c6543qM22403p));
    }

    /* JADX INFO: renamed from: s */
    public final TypeConstructor m1227s(C6543q c6543q) {
        ClassifierDescriptor classifierDescriptorInvoke;
        Object next;
        if (c6543q.m20832m0()) {
            classifierDescriptorInvoke = this.f1021e.invoke(Integer.valueOf(c6543q.m20818X()));
            if (classifierDescriptorInvoke == null) {
                classifierDescriptorInvoke = m1213t(this, c6543q, c6543q.m20818X());
            }
        } else if (c6543q.m20841v0()) {
            classifierDescriptorInvoke = m1221k(c6543q.m20828i0());
            if (classifierDescriptorInvoke == null) {
                return ErrorUtils.f2803a.m3459e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(c6543q.m20828i0()), this.f1020d);
            }
        } else if (c6543q.m20842w0()) {
            String string = this.f1017a.m1317g().getString(c6543q.m20829j0());
            Iterator<T> it = m1220j().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m19854a(((TypeParameterDescriptor) next).getName().m23597e(), string));
            classifierDescriptorInvoke = (TypeParameterDescriptor) next;
            if (classifierDescriptorInvoke == null) {
                return ErrorUtils.f2803a.m3459e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, this.f1017a.m1315e().toString());
            }
        } else {
            if (!c6543q.m20840u0()) {
                return ErrorUtils.f2803a.m3459e(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
            }
            classifierDescriptorInvoke = this.f1022f.invoke(Integer.valueOf(c6543q.m20827h0()));
            if (classifierDescriptorInvoke == null) {
                classifierDescriptorInvoke = m1213t(this, c6543q, c6543q.m20827h0());
            }
        }
        TypeConstructor typeConstructorMo1811h = classifierDescriptorInvoke.mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        return typeConstructorMo1811h;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1019c);
        if (this.f1018b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f1018b.f1019c;
        }
        sb.append(str);
        return sb.toString();
    }
}
