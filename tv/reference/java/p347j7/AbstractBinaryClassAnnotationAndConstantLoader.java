package p347j7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p044E7.AnnotatedCallableKind;
import p044E7.AnnotationAndConstantLoader;
import p044E7.ProtoContainer;
import p071H7.StorageManager;
import p071H7.storage3;
import p080I7.KotlinType2;
import p124N6.SpecialJvmAnnotations;
import p133O6.UnsignedType3;
import p160R6.SourceElement;
import p367l7.C6540n;
import p387n7.Flags2;
import p407p7.JvmProtoBufUtil;
import p417q7.ClassId;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p477w7.C7394q;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> extends AbstractBinaryClassAnnotationLoader<A, AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>> implements AnnotationAndConstantLoader<A, C> {

    /* JADX INFO: renamed from: c */
    public final storage3<KotlinJvmBinaryClass, AbstractBinaryClassAnnotationLoader3<A, C>> f16311c;

    /* JADX INFO: renamed from: j7.a$a */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class a extends Lambda implements Function2<AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>, MemberSignature, C> {

        /* JADX INFO: renamed from: e */
        public static final a f16312e = new a();

        public a() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C mo26418invoke(AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C> loadConstantFromProperty, MemberSignature it) {
            Intrinsics.m19859f(loadConstantFromProperty, "$this$loadConstantFromProperty");
            Intrinsics.m19859f(it, "it");
            return loadConstantFromProperty.m18924b().get(it);
        }
    }

    /* JADX INFO: renamed from: j7.a$b */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class b implements KotlinJvmBinaryClass.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractBinaryClassAnnotationAndConstantLoader<A, C> f16313a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ HashMap<MemberSignature, List<A>> f16314b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ KotlinJvmBinaryClass f16315c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ HashMap<MemberSignature, C> f16316d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HashMap<MemberSignature, C> f16317e;

        /* JADX INFO: renamed from: j7.a$b$a */
        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public final class a extends j7.a$b.b implements KotlinJvmBinaryClass.e {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ b f16318d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, MemberSignature signature) {
                super(bVar, signature);
                Intrinsics.m19859f(signature, "signature");
                this.f16318d = bVar;
            }

            @Override // p347j7.KotlinJvmBinaryClass.e
            /* JADX INFO: renamed from: b */
            public KotlinJvmBinaryClass.a mo18901b(int i9, ClassId classId, SourceElement source) {
                Intrinsics.m19859f(classId, "classId");
                Intrinsics.m19859f(source, "source");
                MemberSignature memberSignatureM19023e = MemberSignature.f16400b.m19023e(m18902d(), i9);
                List<A> arrayList = this.f16318d.f16314b.get(memberSignatureM19023e);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f16318d.f16314b.put(memberSignatureM19023e, arrayList);
                }
                return this.f16318d.f16313a.m18918y(classId, source, arrayList);
            }
        }

        /* JADX INFO: renamed from: j7.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public class C7809b implements KotlinJvmBinaryClass.c {

            /* JADX INFO: renamed from: a */
            public final MemberSignature f16319a;

            /* JADX INFO: renamed from: b */
            public final ArrayList<A> f16320b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ b f16321c;

            public C7809b(b bVar, MemberSignature signature) {
                Intrinsics.m19859f(signature, "signature");
                this.f16321c = bVar;
                this.f16319a = signature;
                this.f16320b = new ArrayList<>();
            }

            @Override // p347j7.KotlinJvmBinaryClass.c
            /* JADX INFO: renamed from: a */
            public void mo4663a() {
                if (!this.f16320b.isEmpty()) {
                    this.f16321c.f16314b.put(this.f16319a, this.f16320b);
                }
            }

            @Override // p347j7.KotlinJvmBinaryClass.c
            /* JADX INFO: renamed from: c */
            public KotlinJvmBinaryClass.a mo4664c(ClassId classId, SourceElement source) {
                Intrinsics.m19859f(classId, "classId");
                Intrinsics.m19859f(source, "source");
                return this.f16321c.f16313a.m18918y(classId, source, this.f16320b);
            }

            /* JADX INFO: renamed from: d */
            public final MemberSignature m18902d() {
                return this.f16319a;
            }
        }

        public b(AbstractBinaryClassAnnotationAndConstantLoader<A, C> abstractBinaryClassAnnotationAndConstantLoader, HashMap<MemberSignature, List<A>> map, KotlinJvmBinaryClass kotlinJvmBinaryClass, HashMap<MemberSignature, C> map2, HashMap<MemberSignature, C> map3) {
            this.f16313a = abstractBinaryClassAnnotationAndConstantLoader;
            this.f16314b = map;
            this.f16315c = kotlinJvmBinaryClass;
            this.f16316d = map2;
            this.f16317e = map3;
        }

        @Override // p347j7.KotlinJvmBinaryClass.d
        /* JADX INFO: renamed from: a */
        public KotlinJvmBinaryClass.c mo18899a(Name2 name, String desc, Object obj) {
            C cMo18894F;
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(desc, "desc");
            MemberSignature.a aVar = MemberSignature.f16400b;
            String strM23597e = name.m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            MemberSignature memberSignatureM19019a = aVar.m19019a(strM23597e, desc);
            if (obj != null && (cMo18894F = this.f16313a.mo18894F(desc, obj)) != null) {
                this.f16317e.put(memberSignatureM19019a, cMo18894F);
            }
            return new C7809b(this, memberSignatureM19019a);
        }

        @Override // p347j7.KotlinJvmBinaryClass.d
        /* JADX INFO: renamed from: b */
        public KotlinJvmBinaryClass.e mo18900b(Name2 name, String desc) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(desc, "desc");
            MemberSignature.a aVar = MemberSignature.f16400b;
            String strM23597e = name.m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            return new a(this, aVar.m19022d(strM23597e, desc));
        }
    }

    /* JADX INFO: renamed from: j7.a$c */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class c extends Lambda implements Function2<AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>, MemberSignature, C> {

        /* JADX INFO: renamed from: e */
        public static final c f16322e = new c();

        public c() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C mo26418invoke(AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C> loadConstantFromProperty, MemberSignature it) {
            Intrinsics.m19859f(loadConstantFromProperty, "$this$loadConstantFromProperty");
            Intrinsics.m19859f(it, "it");
            return loadConstantFromProperty.m18925c().get(it);
        }
    }

    /* JADX INFO: renamed from: j7.a$d */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class d extends Lambda implements Function1<KotlinJvmBinaryClass, AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractBinaryClassAnnotationAndConstantLoader<A, C> f16323e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractBinaryClassAnnotationAndConstantLoader<A, C> abstractBinaryClassAnnotationAndConstantLoader) {
            super(1);
            this.f16323e = abstractBinaryClassAnnotationAndConstantLoader;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractBinaryClassAnnotationLoader3<A, C> invoke(KotlinJvmBinaryClass kotlinClass) {
            Intrinsics.m19859f(kotlinClass, "kotlinClass");
            return this.f16323e.m18893E(kotlinClass);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBinaryClassAnnotationAndConstantLoader(StorageManager storageManager, KotlinClassFinder kotlinClassFinder) {
        super(kotlinClassFinder);
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
        this.f16311c = storageManager.mo2308g(new d(this));
    }

    @Override // p347j7.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public AbstractBinaryClassAnnotationLoader3<A, C> mo18897p(KotlinJvmBinaryClass binaryClass) {
        Intrinsics.m19859f(binaryClass, "binaryClass");
        return this.f16311c.invoke(binaryClass);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m18892D(ClassId annotationClassId, Map<Name2, ? extends AbstractC7384g<?>> arguments) {
        Intrinsics.m19859f(annotationClassId, "annotationClassId");
        Intrinsics.m19859f(arguments, "arguments");
        if (!Intrinsics.m19854a(annotationClassId, SpecialJvmAnnotations.f3882a.m4660a())) {
            return false;
        }
        AbstractC7384g<?> abstractC7384g = arguments.get(Name2.m23594j("value"));
        C7394q c7394q = abstractC7384g instanceof C7394q ? (C7394q) abstractC7384g : null;
        if (c7394q == null) {
            return false;
        }
        C7394q.b bVarMo25656b = c7394q.mo25656b();
        C7394q.b.C7906b c7906b = bVarMo25656b instanceof C7394q.b.C7906b ? (C7394q.b.C7906b) bVarMo25656b : null;
        if (c7906b == null) {
            return false;
        }
        return m18915v(c7906b.m25688b());
    }

    /* JADX INFO: renamed from: E */
    public final AbstractBinaryClassAnnotationLoader3<A, C> m18893E(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        kotlinJvmBinaryClass.mo7374a(new b(this, map, kotlinJvmBinaryClass, map3, map2), m18911q(kotlinJvmBinaryClass));
        return new AbstractBinaryClassAnnotationLoader3<>(map, map2, map3);
    }

    /* JADX INFO: renamed from: F */
    public abstract C mo18894F(String str, Object obj);

    /* JADX INFO: renamed from: G */
    public final C m18895G(ProtoContainer protoContainer, C6540n c6540n, AnnotatedCallableKind annotatedCallableKind, KotlinType2 kotlinType2, Function2<? super AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>, ? super MemberSignature, ? extends C> function2) {
        C cMo26418invoke;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM18910o = m18910o(protoContainer, AbstractBinaryClassAnnotationLoader.f16324b.m18921a(protoContainer, true, true, Flags2.f18837B.mo22372d(c6540n.m20671b0()), JvmProtoBufUtil.m23222f(c6540n), m18914u(), mo18913t()));
        if (kotlinJvmBinaryClassM18910o == null) {
            return null;
        }
        MemberSignature memberSignatureM18912r = m18912r(c6540n, protoContainer.m1194b(), protoContainer.m1196d(), annotatedCallableKind, kotlinJvmBinaryClassM18910o.mo7375b().m19764d().m22366d(DeserializedDescriptorResolver.f16360b.m18974a()));
        if (memberSignatureM18912r == null || (cMo26418invoke = function2.mo26418invoke(this.f16311c.invoke(kotlinJvmBinaryClassM18910o), memberSignatureM18912r)) == null) {
            return null;
        }
        return UnsignedType3.m4971d(kotlinType2) ? mo18896H(cMo26418invoke) : cMo26418invoke;
    }

    /* JADX INFO: renamed from: H */
    public abstract C mo18896H(C c9);

    @Override // p044E7.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: b */
    public C mo1246b(ProtoContainer container, C6540n proto, KotlinType2 expectedType) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(expectedType, "expectedType");
        return m18895G(container, proto, AnnotatedCallableKind.PROPERTY_GETTER, expectedType, a.f16312e);
    }

    @Override // p044E7.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: j */
    public C mo1247j(ProtoContainer container, C6540n proto, KotlinType2 expectedType) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(expectedType, "expectedType");
        return m18895G(container, proto, AnnotatedCallableKind.PROPERTY, expectedType, c.f16322e);
    }
}
