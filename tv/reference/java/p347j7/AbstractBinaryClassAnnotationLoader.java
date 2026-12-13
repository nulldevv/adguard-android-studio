package p347j7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p044E7.AnnotatedCallableKind;
import p044E7.AnnotationLoader;
import p044E7.ProtoContainer;
import p124N6.SpecialJvmAnnotations;
import p160R6.SourceElement;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p347j7.AbstractBinaryClassAnnotationLoader.a;
import p367l7.C6528b;
import p367l7.C6529c;
import p367l7.C6530d;
import p367l7.C6533g;
import p367l7.C6535i;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6545s;
import p367l7.C6547u;
import p386n6.Collections5;
import p386n6.Iterables2;
import p387n7.Flags2;
import p387n7.NameResolver;
import p387n7.ProtoBufUtil;
import p387n7.TypeTable;
import p387n7.protoTypeTableUtil;
import p397o7.JvmProtoBuf;
import p407p7.ClassMapperLite;
import p407p7.JvmMemberSignature;
import p407p7.JvmMetadataVersion;
import p407p7.JvmProtoBufUtil;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p437s7.GeneratedMessageLite2;
import p437s7.MessageLite2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p507z7.JvmClassName;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends a<? extends A>> implements AnnotationLoader<A> {

    /* JADX INFO: renamed from: b */
    public static final b f16324b = new b(null);

    /* JADX INFO: renamed from: a */
    public final KotlinClassFinder f16325a;

    /* JADX INFO: renamed from: j7.b$a */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static abstract class a<A> {
        /* JADX INFO: renamed from: a */
        public abstract Map<MemberSignature, List<A>> mo18920a();
    }

    /* JADX INFO: renamed from: j7.b$b */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinJvmBinaryClass m18921a(ProtoContainer container, boolean z9, boolean z10, Boolean bool, boolean z11, KotlinClassFinder kotlinClassFinder, JvmMetadataVersion jvmMetadataVersion) {
            ProtoContainer.a aVarM1200h;
            Intrinsics.m19859f(container, "container");
            Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.m19859f(jvmMetadataVersion, "jvmMetadataVersion");
            if (z9) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
                }
                if (container instanceof ProtoContainer.a) {
                    ProtoContainer.a aVar = (ProtoContainer.a) container;
                    if (aVar.m1199g() == C6529c.c.INTERFACE) {
                        ClassId classIdM23553d = aVar.m1197e().m23553d(Name2.m23594j("DefaultImpls"));
                        Intrinsics.m19858e(classIdM23553d, "createNestedClassId(...)");
                        return KotlinClassFinder2.m19016b(kotlinClassFinder, classIdM23553d, jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof ProtoContainer.b)) {
                    SourceElement sourceElementM1195c = container.m1195c();
                    JvmPackagePartSource jvmPackagePartSource = sourceElementM1195c instanceof JvmPackagePartSource ? (JvmPackagePartSource) sourceElementM1195c : null;
                    JvmClassName jvmClassNameM18978f = jvmPackagePartSource != null ? jvmPackagePartSource.m18978f() : null;
                    if (jvmClassNameM18978f != null) {
                        String strM26405f = jvmClassNameM18978f.m26405f();
                        Intrinsics.m19858e(strM26405f, "getInternalName(...)");
                        ClassId classIdM23550m = ClassId.m23550m(new FqName(StringsJVM.m7127D(strM26405f, JsonPointer.SEPARATOR, CoreConstants.DOT, false, 4, null)));
                        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
                        return KotlinClassFinder2.m19016b(kotlinClassFinder, classIdM23550m, jvmMetadataVersion);
                    }
                }
            }
            if (z10 && (container instanceof ProtoContainer.a)) {
                ProtoContainer.a aVar2 = (ProtoContainer.a) container;
                if (aVar2.m1199g() == C6529c.c.COMPANION_OBJECT && (aVarM1200h = aVar2.m1200h()) != null && (aVarM1200h.m1199g() == C6529c.c.CLASS || aVarM1200h.m1199g() == C6529c.c.ENUM_CLASS || (z11 && (aVarM1200h.m1199g() == C6529c.c.INTERFACE || aVarM1200h.m1199g() == C6529c.c.ANNOTATION_CLASS)))) {
                    SourceElement sourceElementM1195c2 = aVarM1200h.m1195c();
                    KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementM1195c2 instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementM1195c2 : null;
                    if (kotlinJvmBinarySourceElement != null) {
                        return kotlinJvmBinarySourceElement.m19017d();
                    }
                    return null;
                }
            }
            if (!(container instanceof ProtoContainer.b) || !(container.m1195c() instanceof JvmPackagePartSource)) {
                return null;
            }
            SourceElement sourceElementM1195c3 = container.m1195c();
            Intrinsics.m19857d(sourceElementM1195c3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            JvmPackagePartSource jvmPackagePartSource2 = (JvmPackagePartSource) sourceElementM1195c3;
            KotlinJvmBinaryClass kotlinJvmBinaryClassM18979g = jvmPackagePartSource2.m18979g();
            return kotlinJvmBinaryClassM18979g == null ? KotlinClassFinder2.m19016b(kotlinClassFinder, jvmPackagePartSource2.m18976d(), jvmMetadataVersion) : kotlinJvmBinaryClassM18979g;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: j7.b$c */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public enum c {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    }

    /* JADX INFO: renamed from: j7.b$d */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16326a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16326a = iArr;
        }
    }

    public AbstractBinaryClassAnnotationLoader(KotlinClassFinder kotlinClassFinder) {
        Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
        this.f16325a = kotlinClassFinder;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ List m18905n(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, ProtoContainer protoContainer, MemberSignature memberSignature, boolean z9, boolean z10, Boolean bool, boolean z11, int i9, Object obj) {
        if (obj == null) {
            return abstractBinaryClassAnnotationLoader.m18909m(protoContainer, memberSignature, (i9 & 4) != 0 ? false : z9, (i9 & 8) != 0 ? false : z10, (i9 & 16) != 0 ? null : bool, (i9 & 32) != 0 ? false : z11);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ MemberSignature m18906s(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, MessageLite2 messageLite2, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind annotatedCallableKind, boolean z9, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i9 & 16) != 0) {
            z9 = false;
        }
        return abstractBinaryClassAnnotationLoader.m18912r(messageLite2, nameResolver, typeTable, annotatedCallableKind, z9);
    }

    /* JADX INFO: renamed from: A */
    public final KotlinJvmBinaryClass m18907A(ProtoContainer.a aVar) {
        SourceElement sourceElementM1195c = aVar.m1195c();
        KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementM1195c instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementM1195c : null;
        if (kotlinJvmBinarySourceElement != null) {
            return kotlinJvmBinarySourceElement.m19017d();
        }
        return null;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: a */
    public List<A> mo1248a(ProtoContainer container, C6540n proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        return m18919z(container, proto, c.BACKING_FIELD);
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: c */
    public List<A> mo1249c(ProtoContainer.a container) {
        Intrinsics.m19859f(container, "container");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM18907A = m18907A(container);
        if (kotlinJvmBinaryClassM18907A != null) {
            ArrayList arrayList = new ArrayList(1);
            kotlinJvmBinaryClassM18907A.mo7376c(new e(this, arrayList), m18911q(kotlinJvmBinaryClassM18907A));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.mo1193a()).toString());
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: d */
    public List<A> mo1250d(C6545s proto, NameResolver nameResolver) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Object objM24135u = proto.m24135u(JvmProtoBuf.f19181h);
        Intrinsics.m19858e(objM24135u, "getExtension(...)");
        Iterable<C6528b> iterable = (Iterable) objM24135u;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterable, 10));
        for (C6528b c6528b : iterable) {
            Intrinsics.m19856c(c6528b);
            arrayList.add(mo18917x(c6528b, nameResolver));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: e */
    public List<A> mo1251e(ProtoContainer container, C6533g proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        MemberSignature.a aVar = MemberSignature.f16400b;
        String string = container.m1194b().getString(proto.m20413F());
        String strM23552c = ((ProtoContainer.a) container).m1197e().m23552c();
        Intrinsics.m19858e(strM23552c, "asString(...)");
        return m18905n(this, container, aVar.m19019a(string, ClassMapperLite.m23205b(strM23552c)), false, false, null, false, 60, null);
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: f */
    public List<A> mo1252f(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return m18919z(container, (C6540n) proto, c.PROPERTY);
        }
        MemberSignature memberSignatureM18906s = m18906s(this, proto, container.m1194b(), container.m1196d(), kind, false, 16, null);
        return memberSignatureM18906s == null ? Collections5.m22325m() : m18905n(this, container, memberSignatureM18906s, false, false, null, false, 60, null);
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: g */
    public List<A> mo1253g(ProtoContainer container, MessageLite2 callableProto, AnnotatedCallableKind kind, int i9, C6547u proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(callableProto, "callableProto");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(proto, "proto");
        MemberSignature memberSignatureM18906s = m18906s(this, callableProto, container.m1194b(), container.m1196d(), kind, false, 16, null);
        if (memberSignatureM18906s == null) {
            return Collections5.m22325m();
        }
        return m18905n(this, container, MemberSignature.f16400b.m19023e(memberSignatureM18906s, i9 + m18908l(container, callableProto)), false, false, null, false, 60, null);
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: h */
    public List<A> mo1254h(C6543q proto, NameResolver nameResolver) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Object objM24135u = proto.m24135u(JvmProtoBuf.f19179f);
        Intrinsics.m19858e(objM24135u, "getExtension(...)");
        Iterable<C6528b> iterable = (Iterable) objM24135u;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterable, 10));
        for (C6528b c6528b : iterable) {
            Intrinsics.m19856c(c6528b);
            arrayList.add(mo18917x(c6528b, nameResolver));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: i */
    public List<A> mo1255i(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(kind, "kind");
        MemberSignature memberSignatureM18906s = m18906s(this, proto, container.m1194b(), container.m1196d(), kind, false, 16, null);
        return memberSignatureM18906s != null ? m18905n(this, container, MemberSignature.f16400b.m19023e(memberSignatureM18906s, 0), false, false, null, false, 60, null) : Collections5.m22325m();
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: k */
    public List<A> mo1256k(ProtoContainer container, C6540n proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        return m18919z(container, proto, c.DELEGATE_FIELD);
    }

    /* JADX INFO: renamed from: l */
    public final int m18908l(ProtoContainer protoContainer, MessageLite2 messageLite2) {
        if (messageLite2 instanceof C6535i) {
            if (!protoTypeTableUtil.m22394g((C6535i) messageLite2)) {
                return 0;
            }
        } else if (messageLite2 instanceof C6540n) {
            if (!protoTypeTableUtil.m22395h((C6540n) messageLite2)) {
                return 0;
            }
        } else {
            if (!(messageLite2 instanceof C6530d)) {
                throw new UnsupportedOperationException("Unsupported message: " + messageLite2.getClass());
            }
            Intrinsics.m19857d(protoContainer, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            ProtoContainer.a aVar = (ProtoContainer.a) protoContainer;
            if (aVar.m1199g() == C6529c.c.ENUM_CLASS) {
                return 2;
            }
            if (!aVar.m1201i()) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: m */
    public final List<A> m18909m(ProtoContainer protoContainer, MemberSignature memberSignature, boolean z9, boolean z10, Boolean bool, boolean z11) {
        List<A> list;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM18910o = m18910o(protoContainer, f16324b.m18921a(protoContainer, z9, z10, bool, z11, this.f16325a, mo18913t()));
        return (kotlinJvmBinaryClassM18910o == null || (list = mo18897p(kotlinJvmBinaryClassM18910o).mo18920a().get(memberSignature)) == null) ? Collections5.m22325m() : list;
    }

    /* JADX INFO: renamed from: o */
    public final KotlinJvmBinaryClass m18910o(ProtoContainer container, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        Intrinsics.m19859f(container, "container");
        if (kotlinJvmBinaryClass != null) {
            return kotlinJvmBinaryClass;
        }
        if (container instanceof ProtoContainer.a) {
            return m18907A((ProtoContainer.a) container);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public abstract S mo18897p(KotlinJvmBinaryClass kotlinJvmBinaryClass);

    /* JADX INFO: renamed from: q */
    public byte[] m18911q(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.m19859f(kotlinClass, "kotlinClass");
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final MemberSignature m18912r(MessageLite2 proto, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind kind, boolean z9) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(kind, "kind");
        if (proto instanceof C6530d) {
            MemberSignature.a aVar = MemberSignature.f16400b;
            JvmMemberSignature.b bVarM23229b = JvmProtoBufUtil.f19526a.m23229b((C6530d) proto, nameResolver, typeTable);
            if (bVarM23229b == null) {
                return null;
            }
            return aVar.m19020b(bVarM23229b);
        }
        if (proto instanceof C6535i) {
            MemberSignature.a aVar2 = MemberSignature.f16400b;
            JvmMemberSignature.b bVarM23231e = JvmProtoBufUtil.f19526a.m23231e((C6535i) proto, nameResolver, typeTable);
            if (bVarM23231e == null) {
                return null;
            }
            return aVar2.m19020b(bVarM23231e);
        }
        if (!(proto instanceof C6540n)) {
            return null;
        }
        GeneratedMessageLite2.f<C6540n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f19177d;
        Intrinsics.m19858e(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m22386a((GeneratedMessageLite2.d) proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        int i9 = d.f16326a[kind.ordinal()];
        if (i9 == 1) {
            if (!dVar.m22801G()) {
                return null;
            }
            MemberSignature.a aVar3 = MemberSignature.f16400b;
            JvmProtoBuf.c cVarM22796B = dVar.m22796B();
            Intrinsics.m19858e(cVarM22796B, "getGetter(...)");
            return aVar3.m19021c(nameResolver, cVarM22796B);
        }
        if (i9 != 2) {
            if (i9 != 3) {
                return null;
            }
            return AbstractBinaryClassAnnotationLoader2.m18922a((C6540n) proto, nameResolver, typeTable, true, true, z9);
        }
        if (!dVar.m22802H()) {
            return null;
        }
        MemberSignature.a aVar4 = MemberSignature.f16400b;
        JvmProtoBuf.c cVarM22797C = dVar.m22797C();
        Intrinsics.m19858e(cVarM22797C, "getSetter(...)");
        return aVar4.m19021c(nameResolver, cVarM22797C);
    }

    /* JADX INFO: renamed from: t */
    public abstract JvmMetadataVersion mo18913t();

    /* JADX INFO: renamed from: u */
    public final KotlinClassFinder m18914u() {
        return this.f16325a;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m18915v(ClassId classId) {
        KotlinJvmBinaryClass kotlinJvmBinaryClassM19016b;
        Intrinsics.m19859f(classId, "classId");
        return classId.m23554g() != null && Intrinsics.m19854a(classId.m23557j().m23597e(), "Container") && (kotlinJvmBinaryClassM19016b = KotlinClassFinder2.m19016b(this.f16325a, classId, mo18913t())) != null && SpecialJvmAnnotations.f3882a.m4662c(kotlinJvmBinaryClassM19016b);
    }

    /* JADX INFO: renamed from: w */
    public abstract KotlinJvmBinaryClass.a mo18916w(ClassId classId, SourceElement sourceElement, List<A> list);

    /* JADX INFO: renamed from: x */
    public abstract A mo18917x(C6528b c6528b, NameResolver nameResolver);

    /* JADX INFO: renamed from: y */
    public final KotlinJvmBinaryClass.a m18918y(ClassId annotationClassId, SourceElement source, List<A> result) {
        Intrinsics.m19859f(annotationClassId, "annotationClassId");
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(result, "result");
        if (SpecialJvmAnnotations.f3882a.m4661b().contains(annotationClassId)) {
            return null;
        }
        return mo18916w(annotationClassId, source, result);
    }

    /* JADX INFO: renamed from: z */
    public final List<A> m18919z(ProtoContainer protoContainer, C6540n c6540n, c cVar) {
        Boolean boolMo22372d = Flags2.f18837B.mo22372d(c6540n.m20671b0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        boolMo22372d.booleanValue();
        boolean zM23222f = JvmProtoBufUtil.m23222f(c6540n);
        if (cVar == c.PROPERTY) {
            MemberSignature memberSignatureM18923b = AbstractBinaryClassAnnotationLoader2.m18923b(c6540n, protoContainer.m1194b(), protoContainer.m1196d(), false, true, false, 40, null);
            return memberSignatureM18923b == null ? Collections5.m22325m() : m18905n(this, protoContainer, memberSignatureM18923b, true, false, boolMo22372d, zM23222f, 8, null);
        }
        MemberSignature memberSignatureM18923b2 = AbstractBinaryClassAnnotationLoader2.m18923b(c6540n, protoContainer.m1194b(), protoContainer.m1196d(), true, false, false, 48, null);
        if (memberSignatureM18923b2 == null) {
            return Collections5.m22325m();
        }
        return Strings2.m7164P(memberSignatureM18923b2.m19018a(), "$delegate", false, 2, null) != (cVar == c.DELEGATE_FIELD) ? Collections5.m22325m() : m18909m(protoContainer, memberSignatureM18923b2, true, true, boolMo22372d, zM23222f);
    }

    /* JADX INFO: renamed from: j7.b$e */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class e implements KotlinJvmBinaryClass.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractBinaryClassAnnotationLoader<A, S> f16327a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList<A> f16328b;

        public e(AbstractBinaryClassAnnotationLoader<A, S> abstractBinaryClassAnnotationLoader, ArrayList<A> arrayList) {
            this.f16327a = abstractBinaryClassAnnotationLoader;
            this.f16328b = arrayList;
        }

        @Override // p347j7.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo4664c(ClassId classId, SourceElement source) {
            Intrinsics.m19859f(classId, "classId");
            Intrinsics.m19859f(source, "source");
            return this.f16327a.m18918y(classId, source, this.f16328b);
        }

        @Override // p347j7.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: a */
        public void mo4663a() {
        }
    }
}
