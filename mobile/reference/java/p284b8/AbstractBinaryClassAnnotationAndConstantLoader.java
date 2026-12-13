package p284b8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p009A8.KotlinType2;
import p058F7.SpecialJvmAnnotations;
import p068G7.UnsignedType3;
import p098J7.SourceElement;
import p313d8.C7970n;
import p335f8.Flags2;
import p357h8.JvmProtoBufUtil;
import p368i8.ClassId;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p434o8.C9884q;
import p522w8.AnnotatedCallableKind;
import p522w8.AnnotationAndConstantLoader;
import p522w8.ProtoContainer;
import p553z8.StorageManager;
import p553z8.storage3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> extends AbstractBinaryClassAnnotationLoader<A, AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>> implements AnnotationAndConstantLoader<A, C> {

    /* JADX INFO: renamed from: c */
    public final storage3<KotlinJvmBinaryClass, AbstractBinaryClassAnnotationLoader3<A, C>> f14346c;

    /* JADX INFO: renamed from: b8.a$a */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class a extends Lambda implements Function2<AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>, MemberSignature, C> {

        /* JADX INFO: renamed from: e */
        public static final a f14347e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C mo40893invoke(AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C> loadConstantFromProperty, MemberSignature it) {
            Intrinsics3.m34267g(loadConstantFromProperty, "$this$loadConstantFromProperty");
            Intrinsics3.m34267g(it, "it");
            return loadConstantFromProperty.m15764b().get(it);
        }
    }

    /* JADX INFO: renamed from: b8.a$b */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class b implements KotlinJvmBinaryClass.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractBinaryClassAnnotationAndConstantLoader<A, C> f14348a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ HashMap<MemberSignature, List<A>> f14349b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ KotlinJvmBinaryClass f14350c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ HashMap<MemberSignature, C> f14351d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HashMap<MemberSignature, C> f14352e;

        /* JADX INFO: renamed from: b8.a$b$a */
        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public final class a extends b8.a$b.b implements KotlinJvmBinaryClass.e {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ b f14353d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, MemberSignature signature) {
                super(bVar, signature);
                Intrinsics3.m34267g(signature, "signature");
                this.f14353d = bVar;
            }

            @Override // p284b8.KotlinJvmBinaryClass.e
            /* JADX INFO: renamed from: b */
            public KotlinJvmBinaryClass.a mo15732b(int i10, ClassId classId, SourceElement source) {
                Intrinsics3.m34267g(classId, "classId");
                Intrinsics3.m34267g(source, "source");
                MemberSignature memberSignatureM15866e = MemberSignature.f14435b.m15866e(m15733d(), i10);
                List<A> arrayList = this.f14353d.f14349b.get(memberSignatureM15866e);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f14353d.f14349b.put(memberSignatureM15866e, arrayList);
                }
                return this.f14353d.f14348a.m15758y(classId, source, arrayList);
            }
        }

        /* JADX INFO: renamed from: b8.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public class C11088b implements KotlinJvmBinaryClass.c {

            /* JADX INFO: renamed from: a */
            public final MemberSignature f14354a;

            /* JADX INFO: renamed from: b */
            public final ArrayList<A> f14355b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ b f14356c;

            public C11088b(b bVar, MemberSignature signature) {
                Intrinsics3.m34267g(signature, "signature");
                this.f14356c = bVar;
                this.f14354a = signature;
                this.f14355b = new ArrayList<>();
            }

            @Override // p284b8.KotlinJvmBinaryClass.c
            /* JADX INFO: renamed from: a */
            public void mo3292a() {
                if (!this.f14355b.isEmpty()) {
                    this.f14356c.f14349b.put(this.f14354a, this.f14355b);
                }
            }

            @Override // p284b8.KotlinJvmBinaryClass.c
            /* JADX INFO: renamed from: c */
            public KotlinJvmBinaryClass.a mo3293c(ClassId classId, SourceElement source) {
                Intrinsics3.m34267g(classId, "classId");
                Intrinsics3.m34267g(source, "source");
                return this.f14356c.f14348a.m15758y(classId, source, this.f14355b);
            }

            /* JADX INFO: renamed from: d */
            public final MemberSignature m15733d() {
                return this.f14354a;
            }
        }

        public b(AbstractBinaryClassAnnotationAndConstantLoader<A, C> abstractBinaryClassAnnotationAndConstantLoader, HashMap<MemberSignature, List<A>> map, KotlinJvmBinaryClass kotlinJvmBinaryClass, HashMap<MemberSignature, C> map2, HashMap<MemberSignature, C> map3) {
            this.f14348a = abstractBinaryClassAnnotationAndConstantLoader;
            this.f14349b = map;
            this.f14350c = kotlinJvmBinaryClass;
            this.f14351d = map2;
            this.f14352e = map3;
        }

        @Override // p284b8.KotlinJvmBinaryClass.d
        /* JADX INFO: renamed from: a */
        public KotlinJvmBinaryClass.c mo15730a(Name2 name, String desc, Object obj) {
            C cMo15723F;
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(desc, "desc");
            MemberSignature.a aVar = MemberSignature.f14435b;
            String strM29900d = name.m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            MemberSignature memberSignatureM15862a = aVar.m15862a(strM29900d, desc);
            if (obj != null && (cMo15723F = this.f14348a.mo15723F(desc, obj)) != null) {
                this.f14352e.put(memberSignatureM15862a, cMo15723F);
            }
            return new C11088b(this, memberSignatureM15862a);
        }

        @Override // p284b8.KotlinJvmBinaryClass.d
        /* JADX INFO: renamed from: b */
        public KotlinJvmBinaryClass.e mo15731b(Name2 name, String desc) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(desc, "desc");
            MemberSignature.a aVar = MemberSignature.f14435b;
            String strM29900d = name.m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            return new a(this, aVar.m15865d(strM29900d, desc));
        }
    }

    /* JADX INFO: renamed from: b8.a$c */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class c extends Lambda implements Function2<AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>, MemberSignature, C> {

        /* JADX INFO: renamed from: e */
        public static final c f14357e = new c();

        public c() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C mo40893invoke(AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C> loadConstantFromProperty, MemberSignature it) {
            Intrinsics3.m34267g(loadConstantFromProperty, "$this$loadConstantFromProperty");
            Intrinsics3.m34267g(it, "it");
            return loadConstantFromProperty.m15765c().get(it);
        }
    }

    /* JADX INFO: renamed from: b8.a$d */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class d extends Lambda implements Function1<KotlinJvmBinaryClass, AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractBinaryClassAnnotationAndConstantLoader<A, C> f14358e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractBinaryClassAnnotationAndConstantLoader<A, C> abstractBinaryClassAnnotationAndConstantLoader) {
            super(1);
            this.f14358e = abstractBinaryClassAnnotationAndConstantLoader;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractBinaryClassAnnotationLoader3<A, C> invoke(KotlinJvmBinaryClass kotlinClass) {
            Intrinsics3.m34267g(kotlinClass, "kotlinClass");
            return this.f14358e.m15722E(kotlinClass);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBinaryClassAnnotationAndConstantLoader(StorageManager storageManager, KotlinClassFinder kotlinClassFinder) {
        super(kotlinClassFinder);
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
        this.f14346c = storageManager.mo40851h(new d(this));
    }

    @Override // p284b8.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public AbstractBinaryClassAnnotationLoader3<A, C> mo15728p(KotlinJvmBinaryClass binaryClass) {
        Intrinsics3.m34267g(binaryClass, "binaryClass");
        return this.f14346c.invoke(binaryClass);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m15721D(ClassId annotationClassId, Map<Name2, ? extends AbstractC9874g<?>> arguments) {
        Intrinsics3.m34267g(annotationClassId, "annotationClassId");
        Intrinsics3.m34267g(arguments, "arguments");
        if (!Intrinsics3.m34262b(annotationClassId, SpecialJvmAnnotations.f2142a.m3289a())) {
            return false;
        }
        AbstractC9874g<?> abstractC9874g = arguments.get(Name2.m29897j("value"));
        C9884q c9884q = abstractC9874g instanceof C9884q ? (C9884q) abstractC9874g : null;
        if (c9884q == null) {
            return false;
        }
        C9884q.b bVarMo36799b = c9884q.mo36799b();
        C9884q.b.C11671b c11671b = bVarMo36799b instanceof C9884q.b.C11671b ? (C9884q.b.C11671b) bVarMo36799b : null;
        if (c11671b == null) {
            return false;
        }
        return m15755v(c11671b.m36831b());
    }

    /* JADX INFO: renamed from: E */
    public final AbstractBinaryClassAnnotationLoader3<A, C> m15722E(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        kotlinJvmBinaryClass.mo9305a(new b(this, map, kotlinJvmBinaryClass, map3, map2), m15751q(kotlinJvmBinaryClass));
        return new AbstractBinaryClassAnnotationLoader3<>(map, map2, map3);
    }

    /* JADX INFO: renamed from: F */
    public abstract C mo15723F(String str, Object obj);

    /* JADX INFO: renamed from: G */
    public final C m15724G(ProtoContainer protoContainer, C7970n c7970n, AnnotatedCallableKind annotatedCallableKind, KotlinType2 kotlinType2, Function2<? super AbstractBinaryClassAnnotationLoader3<? extends A, ? extends C>, ? super MemberSignature, ? extends C> function2) {
        C cMo40893invoke;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM15750o = m15750o(protoContainer, AbstractBinaryClassAnnotationLoader.f14359b.m15761a(protoContainer, true, true, Flags2.f31947B.mo28671d(c7970n.m27058b0()), JvmProtoBufUtil.m29622f(c7970n), m15754u(), mo15753t()));
        if (kotlinJvmBinaryClassM15750o == null) {
            return null;
        }
        MemberSignature memberSignatureM15752r = m15752r(c7970n, protoContainer.m39575b(), protoContainer.m39577d(), annotatedCallableKind, kotlinJvmBinaryClassM15750o.mo9306b().m16394d().m28665d(DeserializedDescriptorResolver.f14395b.m15814a()));
        if (memberSignatureM15752r == null || (cMo40893invoke = function2.mo40893invoke(this.f14346c.invoke(kotlinJvmBinaryClassM15750o), memberSignatureM15752r)) == null) {
            return null;
        }
        return UnsignedType3.m4030d(kotlinType2) ? mo15725H(cMo40893invoke) : cMo40893invoke;
    }

    /* JADX INFO: renamed from: H */
    public abstract C mo15725H(C c10);

    @Override // p522w8.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: a */
    public C mo15726a(ProtoContainer container, C7970n proto, KotlinType2 expectedType) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(expectedType, "expectedType");
        return m15724G(container, proto, AnnotatedCallableKind.PROPERTY, expectedType, c.f14357e);
    }

    @Override // p522w8.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: c */
    public C mo15727c(ProtoContainer container, C7970n proto, KotlinType2 expectedType) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(expectedType, "expectedType");
        return m15724G(container, proto, AnnotatedCallableKind.PROPERTY_GETTER, expectedType, a.f14347e);
    }
}
