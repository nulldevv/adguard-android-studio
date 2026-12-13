package p284b8;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p058F7.SpecialJvmAnnotations;
import p098J7.SourceElement;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p284b8.AbstractBinaryClassAnnotationLoader.a;
import p313d8.C7958b;
import p313d8.C7959c;
import p313d8.C7960d;
import p313d8.C7963g;
import p313d8.C7965i;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7975s;
import p313d8.C7977u;
import p334f7.Collections4;
import p334f7.Iterables2;
import p335f8.Flags2;
import p335f8.NameResolver;
import p335f8.ProtoBufUtil;
import p335f8.TypeTable;
import p335f8.protoTypeTableUtil;
import p346g8.JvmProtoBuf;
import p357h8.ClassMapperLite;
import p357h8.JvmMemberSignature;
import p357h8.JvmMetadataVersion;
import p357h8.JvmProtoBufUtil;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p390k8.GeneratedMessageLite2;
import p390k8.MessageLite2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p467r8.JvmClassName;
import p522w8.AnnotatedCallableKind;
import p522w8.AnnotationLoader;
import p522w8.ProtoContainer;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends a<? extends A>> implements AnnotationLoader<A> {

    /* JADX INFO: renamed from: b */
    public static final b f14359b = new b(null);

    /* JADX INFO: renamed from: a */
    public final KotlinClassFinder f14360a;

    /* JADX INFO: renamed from: b8.b$a */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static abstract class a<A> {
        /* JADX INFO: renamed from: a */
        public abstract Map<MemberSignature, List<A>> mo15760a();
    }

    /* JADX INFO: renamed from: b8.b$b */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinJvmBinaryClass m15761a(ProtoContainer container, boolean z9, boolean z10, Boolean bool, boolean z11, KotlinClassFinder kotlinClassFinder, JvmMetadataVersion jvmMetadataVersion) {
            ProtoContainer.a aVarM39581h;
            Intrinsics3.m34267g(container, "container");
            Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics3.m34267g(jvmMetadataVersion, "jvmMetadataVersion");
            if (z9) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
                }
                if (container instanceof ProtoContainer.a) {
                    ProtoContainer.a aVar = (ProtoContainer.a) container;
                    if (aVar.m39580g() == C7959c.c.INTERFACE) {
                        ClassId classIdM29856d = aVar.m39578e().m29856d(Name2.m29897j("DefaultImpls"));
                        Intrinsics3.m34266f(classIdM29856d, "createNestedClassId(...)");
                        return KotlinClassFinder2.m15859b(kotlinClassFinder, classIdM29856d, jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof ProtoContainer.b)) {
                    SourceElement sourceElementM39576c = container.m39576c();
                    JvmPackagePartSource jvmPackagePartSource = sourceElementM39576c instanceof JvmPackagePartSource ? (JvmPackagePartSource) sourceElementM39576c : null;
                    JvmClassName jvmClassNameM15821f = jvmPackagePartSource != null ? jvmPackagePartSource.m15821f() : null;
                    if (jvmClassNameM15821f != null) {
                        String strM37800f = jvmClassNameM15821f.m37800f();
                        Intrinsics3.m34266f(strM37800f, "getInternalName(...)");
                        ClassId classIdM29853m = ClassId.m29853m(new FqName(StringsJVM.m8981D(strM37800f, JsonPointer.SEPARATOR, CoreConstants.DOT, false, 4, null)));
                        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
                        return KotlinClassFinder2.m15859b(kotlinClassFinder, classIdM29853m, jvmMetadataVersion);
                    }
                }
            }
            if (z10 && (container instanceof ProtoContainer.a)) {
                ProtoContainer.a aVar2 = (ProtoContainer.a) container;
                if (aVar2.m39580g() == C7959c.c.COMPANION_OBJECT && (aVarM39581h = aVar2.m39581h()) != null && (aVarM39581h.m39580g() == C7959c.c.CLASS || aVarM39581h.m39580g() == C7959c.c.ENUM_CLASS || (z11 && (aVarM39581h.m39580g() == C7959c.c.INTERFACE || aVarM39581h.m39580g() == C7959c.c.ANNOTATION_CLASS)))) {
                    SourceElement sourceElementM39576c2 = aVarM39581h.m39576c();
                    KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementM39576c2 instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementM39576c2 : null;
                    if (kotlinJvmBinarySourceElement != null) {
                        return kotlinJvmBinarySourceElement.m15860d();
                    }
                    return null;
                }
            }
            if (!(container instanceof ProtoContainer.b) || !(container.m39576c() instanceof JvmPackagePartSource)) {
                return null;
            }
            SourceElement sourceElementM39576c3 = container.m39576c();
            Intrinsics3.m34265e(sourceElementM39576c3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            JvmPackagePartSource jvmPackagePartSource2 = (JvmPackagePartSource) sourceElementM39576c3;
            KotlinJvmBinaryClass kotlinJvmBinaryClassM15822g = jvmPackagePartSource2.m15822g();
            return kotlinJvmBinaryClassM15822g == null ? KotlinClassFinder2.m15859b(kotlinClassFinder, jvmPackagePartSource2.m15819d(), jvmMetadataVersion) : kotlinJvmBinaryClassM15822g;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b8.b$c */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public enum c {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    }

    /* JADX INFO: renamed from: b8.b$d */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14361a;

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
            f14361a = iArr;
        }
    }

    public AbstractBinaryClassAnnotationLoader(KotlinClassFinder kotlinClassFinder) {
        Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
        this.f14360a = kotlinClassFinder;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ List m15736n(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, ProtoContainer protoContainer, MemberSignature memberSignature, boolean z9, boolean z10, Boolean bool, boolean z11, int i10, Object obj) {
        if (obj == null) {
            return abstractBinaryClassAnnotationLoader.m15749m(protoContainer, memberSignature, (i10 & 4) != 0 ? false : z9, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? false : z11);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ MemberSignature m15737s(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, MessageLite2 messageLite2, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind annotatedCallableKind, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i10 & 16) != 0) {
            z9 = false;
        }
        return abstractBinaryClassAnnotationLoader.m15752r(messageLite2, nameResolver, typeTable, annotatedCallableKind, z9);
    }

    /* JADX INFO: renamed from: A */
    public final KotlinJvmBinaryClass m15738A(ProtoContainer.a aVar) {
        SourceElement sourceElementM39576c = aVar.m39576c();
        KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementM39576c instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementM39576c : null;
        if (kotlinJvmBinarySourceElement != null) {
            return kotlinJvmBinarySourceElement.m15860d();
        }
        return null;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: b */
    public List<A> mo15739b(ProtoContainer container, C7963g proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        MemberSignature.a aVar = MemberSignature.f14435b;
        String string = container.m39575b().getString(proto.m26800F());
        String strM29855c = ((ProtoContainer.a) container).m39578e().m29855c();
        Intrinsics3.m34266f(strM29855c, "asString(...)");
        return m15736n(this, container, aVar.m15862a(string, ClassMapperLite.m29605b(strM29855c)), false, false, null, false, 60, null);
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: d */
    public List<A> mo15740d(ProtoContainer.a container) {
        Intrinsics3.m34267g(container, "container");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM15738A = m15738A(container);
        if (kotlinJvmBinaryClassM15738A != null) {
            ArrayList arrayList = new ArrayList(1);
            kotlinJvmBinaryClassM15738A.mo9307c(new e(this, arrayList), m15751q(kotlinJvmBinaryClassM15738A));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.mo39574a()).toString());
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: e */
    public List<A> mo15741e(ProtoContainer container, MessageLite2 callableProto, AnnotatedCallableKind kind, int i10, C7977u proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(callableProto, "callableProto");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(proto, "proto");
        MemberSignature memberSignatureM15737s = m15737s(this, callableProto, container.m39575b(), container.m39577d(), kind, false, 16, null);
        if (memberSignatureM15737s == null) {
            return Collections4.m28624m();
        }
        return m15736n(this, container, MemberSignature.f14435b.m15866e(memberSignatureM15737s, i10 + m15748l(container, callableProto)), false, false, null, false, 60, null);
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: f */
    public List<A> mo15742f(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return m15759z(container, (C7970n) proto, c.PROPERTY);
        }
        MemberSignature memberSignatureM15737s = m15737s(this, proto, container.m39575b(), container.m39577d(), kind, false, 16, null);
        return memberSignatureM15737s == null ? Collections4.m28624m() : m15736n(this, container, memberSignatureM15737s, false, false, null, false, 60, null);
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: g */
    public List<A> mo15743g(C7973q proto, NameResolver nameResolver) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Object objM34075u = proto.m34075u(JvmProtoBuf.f32437f);
        Intrinsics3.m34266f(objM34075u, "getExtension(...)");
        Iterable<C7958b> iterable = (Iterable) objM34075u;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterable, 10));
        for (C7958b c7958b : iterable) {
            Intrinsics3.m34264d(c7958b);
            arrayList.add(mo15757x(c7958b, nameResolver));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: h */
    public List<A> mo15744h(ProtoContainer container, C7970n proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        return m15759z(container, proto, c.DELEGATE_FIELD);
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: i */
    public List<A> mo15745i(ProtoContainer container, C7970n proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        return m15759z(container, proto, c.BACKING_FIELD);
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: j */
    public List<A> mo15746j(C7975s proto, NameResolver nameResolver) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Object objM34075u = proto.m34075u(JvmProtoBuf.f32439h);
        Intrinsics3.m34266f(objM34075u, "getExtension(...)");
        Iterable<C7958b> iterable = (Iterable) objM34075u;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterable, 10));
        for (C7958b c7958b : iterable) {
            Intrinsics3.m34264d(c7958b);
            arrayList.add(mo15757x(c7958b, nameResolver));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: k */
    public List<A> mo15747k(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(kind, "kind");
        MemberSignature memberSignatureM15737s = m15737s(this, proto, container.m39575b(), container.m39577d(), kind, false, 16, null);
        return memberSignatureM15737s != null ? m15736n(this, container, MemberSignature.f14435b.m15866e(memberSignatureM15737s, 0), false, false, null, false, 60, null) : Collections4.m28624m();
    }

    /* JADX INFO: renamed from: l */
    public final int m15748l(ProtoContainer protoContainer, MessageLite2 messageLite2) {
        if (messageLite2 instanceof C7965i) {
            if (!protoTypeTableUtil.m28693g((C7965i) messageLite2)) {
                return 0;
            }
        } else if (messageLite2 instanceof C7970n) {
            if (!protoTypeTableUtil.m28694h((C7970n) messageLite2)) {
                return 0;
            }
        } else {
            if (!(messageLite2 instanceof C7960d)) {
                throw new UnsupportedOperationException("Unsupported message: " + messageLite2.getClass());
            }
            Intrinsics3.m34265e(protoContainer, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            ProtoContainer.a aVar = (ProtoContainer.a) protoContainer;
            if (aVar.m39580g() == C7959c.c.ENUM_CLASS) {
                return 2;
            }
            if (!aVar.m39582i()) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: m */
    public final List<A> m15749m(ProtoContainer protoContainer, MemberSignature memberSignature, boolean z9, boolean z10, Boolean bool, boolean z11) {
        List<A> list;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM15750o = m15750o(protoContainer, f14359b.m15761a(protoContainer, z9, z10, bool, z11, this.f14360a, mo15753t()));
        return (kotlinJvmBinaryClassM15750o == null || (list = mo15728p(kotlinJvmBinaryClassM15750o).mo15760a().get(memberSignature)) == null) ? Collections4.m28624m() : list;
    }

    /* JADX INFO: renamed from: o */
    public final KotlinJvmBinaryClass m15750o(ProtoContainer container, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        Intrinsics3.m34267g(container, "container");
        if (kotlinJvmBinaryClass != null) {
            return kotlinJvmBinaryClass;
        }
        if (container instanceof ProtoContainer.a) {
            return m15738A((ProtoContainer.a) container);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public abstract S mo15728p(KotlinJvmBinaryClass kotlinJvmBinaryClass);

    /* JADX INFO: renamed from: q */
    public byte[] m15751q(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics3.m34267g(kotlinClass, "kotlinClass");
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final MemberSignature m15752r(MessageLite2 proto, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind kind, boolean z9) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(kind, "kind");
        if (proto instanceof C7960d) {
            MemberSignature.a aVar = MemberSignature.f14435b;
            JvmMemberSignature.b bVarM29629b = JvmProtoBufUtil.f32855a.m29629b((C7960d) proto, nameResolver, typeTable);
            if (bVarM29629b == null) {
                return null;
            }
            return aVar.m15863b(bVarM29629b);
        }
        if (proto instanceof C7965i) {
            MemberSignature.a aVar2 = MemberSignature.f14435b;
            JvmMemberSignature.b bVarM29631e = JvmProtoBufUtil.f32855a.m29631e((C7965i) proto, nameResolver, typeTable);
            if (bVarM29631e == null) {
                return null;
            }
            return aVar2.m15863b(bVarM29631e);
        }
        if (!(proto instanceof C7970n)) {
            return null;
        }
        GeneratedMessageLite2.f<C7970n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32435d;
        Intrinsics3.m34266f(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m28685a((GeneratedMessageLite2.d) proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        int i10 = d.f14361a[kind.ordinal()];
        if (i10 == 1) {
            if (!dVar.m29257G()) {
                return null;
            }
            MemberSignature.a aVar3 = MemberSignature.f14435b;
            JvmProtoBuf.c cVarM29252B = dVar.m29252B();
            Intrinsics3.m34266f(cVarM29252B, "getGetter(...)");
            return aVar3.m15864c(nameResolver, cVarM29252B);
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            return AbstractBinaryClassAnnotationLoader2.m15762a((C7970n) proto, nameResolver, typeTable, true, true, z9);
        }
        if (!dVar.m29258H()) {
            return null;
        }
        MemberSignature.a aVar4 = MemberSignature.f14435b;
        JvmProtoBuf.c cVarM29253C = dVar.m29253C();
        Intrinsics3.m34266f(cVarM29253C, "getSetter(...)");
        return aVar4.m15864c(nameResolver, cVarM29253C);
    }

    /* JADX INFO: renamed from: t */
    public abstract JvmMetadataVersion mo15753t();

    /* JADX INFO: renamed from: u */
    public final KotlinClassFinder m15754u() {
        return this.f14360a;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m15755v(ClassId classId) {
        KotlinJvmBinaryClass kotlinJvmBinaryClassM15859b;
        Intrinsics3.m34267g(classId, "classId");
        return classId.m29857g() != null && Intrinsics3.m34262b(classId.m29860j().m29900d(), "Container") && (kotlinJvmBinaryClassM15859b = KotlinClassFinder2.m15859b(this.f14360a, classId, mo15753t())) != null && SpecialJvmAnnotations.f2142a.m3291c(kotlinJvmBinaryClassM15859b);
    }

    /* JADX INFO: renamed from: w */
    public abstract KotlinJvmBinaryClass.a mo15756w(ClassId classId, SourceElement sourceElement, List<A> list);

    /* JADX INFO: renamed from: x */
    public abstract A mo15757x(C7958b c7958b, NameResolver nameResolver);

    /* JADX INFO: renamed from: y */
    public final KotlinJvmBinaryClass.a m15758y(ClassId annotationClassId, SourceElement source, List<A> result) {
        Intrinsics3.m34267g(annotationClassId, "annotationClassId");
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(result, "result");
        if (SpecialJvmAnnotations.f2142a.m3290b().contains(annotationClassId)) {
            return null;
        }
        return mo15756w(annotationClassId, source, result);
    }

    /* JADX INFO: renamed from: z */
    public final List<A> m15759z(ProtoContainer protoContainer, C7970n c7970n, c cVar) {
        Boolean boolMo28671d = Flags2.f31947B.mo28671d(c7970n.m27058b0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        boolMo28671d.booleanValue();
        boolean zM29622f = JvmProtoBufUtil.m29622f(c7970n);
        if (cVar == c.PROPERTY) {
            MemberSignature memberSignatureM15763b = AbstractBinaryClassAnnotationLoader2.m15763b(c7970n, protoContainer.m39575b(), protoContainer.m39577d(), false, true, false, 40, null);
            return memberSignatureM15763b == null ? Collections4.m28624m() : m15736n(this, protoContainer, memberSignatureM15763b, true, false, boolMo28671d, zM29622f, 8, null);
        }
        MemberSignature memberSignatureM15763b2 = AbstractBinaryClassAnnotationLoader2.m15763b(c7970n, protoContainer.m39575b(), protoContainer.m39577d(), true, false, false, 48, null);
        if (memberSignatureM15763b2 == null) {
            return Collections4.m28624m();
        }
        return Strings2.m9018P(memberSignatureM15763b2.m15861a(), "$delegate", false, 2, null) != (cVar == c.DELEGATE_FIELD) ? Collections4.m28624m() : m15749m(protoContainer, memberSignatureM15763b2, true, true, boolMo28671d, zM29622f);
    }

    /* JADX INFO: renamed from: b8.b$e */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class e implements KotlinJvmBinaryClass.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractBinaryClassAnnotationLoader<A, S> f14362a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList<A> f14363b;

        public e(AbstractBinaryClassAnnotationLoader<A, S> abstractBinaryClassAnnotationLoader, ArrayList<A> arrayList) {
            this.f14362a = abstractBinaryClassAnnotationLoader;
            this.f14363b = arrayList;
        }

        @Override // p284b8.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo3293c(ClassId classId, SourceElement source) {
            Intrinsics3.m34267g(classId, "classId");
            Intrinsics3.m34267g(source, "source");
            return this.f14362a.m15758y(classId, source, this.f14363b);
        }

        @Override // p284b8.KotlinJvmBinaryClass.c
        /* JADX INFO: renamed from: a */
        public void mo3292a() {
        }
    }
}
