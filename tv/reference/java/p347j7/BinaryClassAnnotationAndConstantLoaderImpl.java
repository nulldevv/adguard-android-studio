package p347j7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p044E7.AnnotationDeserializer;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p160R6.ClassDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.SourceElement;
import p160R6.ValueParameterDescriptor;
import p160R6.findClassInModule;
import p169S6.AnnotationDescriptor;
import p169S6.AnnotationDescriptorImpl;
import p170S7.collections;
import p197V7.Strings2;
import p256b7.DescriptorResolverUtils;
import p367l7.C6528b;
import p386n6._Collections;
import p387n7.NameResolver;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p477w7.AbstractC7388k;
import p477w7.C7376A;
import p477w7.C7378a;
import p477w7.C7381d;
import p477w7.C7387j;
import p477w7.C7390m;
import p477w7.C7394q;
import p477w7.C7395r;
import p477w7.C7398u;
import p477w7.C7401x;
import p477w7.C7402y;
import p477w7.C7403z;
import p477w7.ClassLiteralValue;
import p477w7.ConstantValueFactory;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.e, reason: use source file name */
/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BinaryClassAnnotationAndConstantLoaderImpl extends AbstractBinaryClassAnnotationAndConstantLoader<AnnotationDescriptor, AbstractC7384g<?>> {

    /* JADX INFO: renamed from: d */
    public final ModuleDescriptor f16332d;

    /* JADX INFO: renamed from: e */
    public final NotFoundClasses f16333e;

    /* JADX INFO: renamed from: f */
    public final AnnotationDeserializer f16334f;

    /* JADX INFO: renamed from: g */
    public JvmMetadataVersion f16335g;

    /* JADX INFO: renamed from: j7.e$a */
    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    public abstract class a implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: j7.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class C7810a implements KotlinJvmBinaryClass.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ KotlinJvmBinaryClass.a f16337a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ KotlinJvmBinaryClass.a f16338b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ a f16339c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Name2 f16340d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ArrayList<AnnotationDescriptor> f16341e;

            public C7810a(KotlinJvmBinaryClass.a aVar, a aVar2, Name2 name2, ArrayList<AnnotationDescriptor> arrayList) {
                this.f16338b = aVar;
                this.f16339c = aVar2;
                this.f16340d = name2;
                this.f16341e = arrayList;
                this.f16337a = aVar;
            }

            @Override // p347j7.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: a */
            public void mo18940a() {
                this.f16338b.mo18940a();
                this.f16339c.mo18939h(this.f16340d, new C7378a((AnnotationDescriptor) _Collections.m21887M0(this.f16341e)));
            }

            @Override // p347j7.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: b */
            public KotlinJvmBinaryClass.b mo18933b(Name2 name2) {
                return this.f16337a.mo18933b(name2);
            }

            @Override // p347j7.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: c */
            public void mo18934c(Name2 name2, Object obj) {
                this.f16337a.mo18934c(name2, obj);
            }

            @Override // p347j7.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: d */
            public KotlinJvmBinaryClass.a mo18935d(Name2 name2, ClassId classId) {
                Intrinsics.m19859f(classId, "classId");
                return this.f16337a.mo18935d(name2, classId);
            }

            @Override // p347j7.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: e */
            public void mo18936e(Name2 name2, ClassId enumClassId, Name2 enumEntryName) {
                Intrinsics.m19859f(enumClassId, "enumClassId");
                Intrinsics.m19859f(enumEntryName, "enumEntryName");
                this.f16337a.mo18936e(name2, enumClassId, enumEntryName);
            }

            @Override // p347j7.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: f */
            public void mo18937f(Name2 name2, ClassLiteralValue value) {
                Intrinsics.m19859f(value, "value");
                this.f16337a.mo18937f(name2, value);
            }
        }

        /* JADX INFO: renamed from: j7.e$a$b */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class b implements KotlinJvmBinaryClass.b {

            /* JADX INFO: renamed from: a */
            public final ArrayList<AbstractC7384g<?>> f16342a = new ArrayList<>();

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BinaryClassAnnotationAndConstantLoaderImpl f16343b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Name2 f16344c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a f16345d;

            /* JADX INFO: renamed from: j7.e$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
            public static final class C7811a implements KotlinJvmBinaryClass.a {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ KotlinJvmBinaryClass.a f16346a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ KotlinJvmBinaryClass.a f16347b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ b f16348c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ ArrayList<AnnotationDescriptor> f16349d;

                public C7811a(KotlinJvmBinaryClass.a aVar, b bVar, ArrayList<AnnotationDescriptor> arrayList) {
                    this.f16347b = aVar;
                    this.f16348c = bVar;
                    this.f16349d = arrayList;
                    this.f16346a = aVar;
                }

                @Override // p347j7.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: a */
                public void mo18940a() {
                    this.f16347b.mo18940a();
                    this.f16348c.f16342a.add(new C7378a((AnnotationDescriptor) _Collections.m21887M0(this.f16349d)));
                }

                @Override // p347j7.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: b */
                public KotlinJvmBinaryClass.b mo18933b(Name2 name2) {
                    return this.f16346a.mo18933b(name2);
                }

                @Override // p347j7.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: c */
                public void mo18934c(Name2 name2, Object obj) {
                    this.f16346a.mo18934c(name2, obj);
                }

                @Override // p347j7.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: d */
                public KotlinJvmBinaryClass.a mo18935d(Name2 name2, ClassId classId) {
                    Intrinsics.m19859f(classId, "classId");
                    return this.f16346a.mo18935d(name2, classId);
                }

                @Override // p347j7.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: e */
                public void mo18936e(Name2 name2, ClassId enumClassId, Name2 enumEntryName) {
                    Intrinsics.m19859f(enumClassId, "enumClassId");
                    Intrinsics.m19859f(enumEntryName, "enumEntryName");
                    this.f16346a.mo18936e(name2, enumClassId, enumEntryName);
                }

                @Override // p347j7.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: f */
                public void mo18937f(Name2 name2, ClassLiteralValue value) {
                    Intrinsics.m19859f(value, "value");
                    this.f16346a.mo18937f(name2, value);
                }
            }

            public b(BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl, Name2 name2, a aVar) {
                this.f16343b = binaryClassAnnotationAndConstantLoaderImpl;
                this.f16344c = name2;
                this.f16345d = aVar;
            }

            @Override // p347j7.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: a */
            public void mo18942a() {
                this.f16345d.mo18938g(this.f16344c, this.f16342a);
            }

            @Override // p347j7.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: b */
            public void mo18943b(Object obj) {
                this.f16342a.add(this.f16343b.m18927J(this.f16344c, obj));
            }

            @Override // p347j7.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: c */
            public void mo18944c(ClassId enumClassId, Name2 enumEntryName) {
                Intrinsics.m19859f(enumClassId, "enumClassId");
                Intrinsics.m19859f(enumEntryName, "enumEntryName");
                this.f16342a.add(new C7387j(enumClassId, enumEntryName));
            }

            @Override // p347j7.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: d */
            public KotlinJvmBinaryClass.a mo18945d(ClassId classId) {
                Intrinsics.m19859f(classId, "classId");
                ArrayList arrayList = new ArrayList();
                BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = this.f16343b;
                SourceElement NO_SOURCE = SourceElement.f5097a;
                Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
                KotlinJvmBinaryClass.a aVarMo18916w = binaryClassAnnotationAndConstantLoaderImpl.mo18916w(classId, NO_SOURCE, arrayList);
                Intrinsics.m19856c(aVarMo18916w);
                return new C7811a(aVarMo18916w, this, arrayList);
            }

            @Override // p347j7.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: e */
            public void mo18946e(ClassLiteralValue value) {
                Intrinsics.m19859f(value, "value");
                this.f16342a.add(new C7394q(value));
            }
        }

        public a() {
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public KotlinJvmBinaryClass.b mo18933b(Name2 name2) {
            return new b(BinaryClassAnnotationAndConstantLoaderImpl.this, name2, this);
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public void mo18934c(Name2 name2, Object obj) {
            mo18939h(name2, BinaryClassAnnotationAndConstantLoaderImpl.this.m18927J(name2, obj));
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public KotlinJvmBinaryClass.a mo18935d(Name2 name2, ClassId classId) {
            Intrinsics.m19859f(classId, "classId");
            ArrayList arrayList = new ArrayList();
            BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = BinaryClassAnnotationAndConstantLoaderImpl.this;
            SourceElement NO_SOURCE = SourceElement.f5097a;
            Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
            KotlinJvmBinaryClass.a aVarMo18916w = binaryClassAnnotationAndConstantLoaderImpl.mo18916w(classId, NO_SOURCE, arrayList);
            Intrinsics.m19856c(aVarMo18916w);
            return new C7810a(aVarMo18916w, this, name2, arrayList);
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public void mo18936e(Name2 name2, ClassId enumClassId, Name2 enumEntryName) {
            Intrinsics.m19859f(enumClassId, "enumClassId");
            Intrinsics.m19859f(enumEntryName, "enumEntryName");
            mo18939h(name2, new C7387j(enumClassId, enumEntryName));
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo18937f(Name2 name2, ClassLiteralValue value) {
            Intrinsics.m19859f(value, "value");
            mo18939h(name2, new C7394q(value));
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo18938g(Name2 name2, ArrayList<AbstractC7384g<?>> arrayList);

        /* JADX INFO: renamed from: h */
        public abstract void mo18939h(Name2 name2, AbstractC7384g<?> abstractC7384g);
    }

    /* JADX INFO: renamed from: j7.e$b */
    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    public static final class b extends a {

        /* JADX INFO: renamed from: b */
        public final HashMap<Name2, AbstractC7384g<?>> f16350b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ClassDescriptor f16352d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ClassId f16353e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ List<AnnotationDescriptor> f16354f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ SourceElement f16355g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ClassDescriptor classDescriptor, ClassId classId, List<AnnotationDescriptor> list, SourceElement sourceElement) {
            super();
            this.f16352d = classDescriptor;
            this.f16353e = classId;
            this.f16354f = list;
            this.f16355g = sourceElement;
            this.f16350b = new HashMap<>();
        }

        @Override // p347j7.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo18940a() {
            if (BinaryClassAnnotationAndConstantLoaderImpl.this.m18892D(this.f16353e, this.f16350b) || BinaryClassAnnotationAndConstantLoaderImpl.this.m18915v(this.f16353e)) {
                return;
            }
            this.f16354f.add(new AnnotationDescriptorImpl(this.f16352d.mo1936r(), this.f16350b, this.f16355g));
        }

        @Override // p347j7.BinaryClassAnnotationAndConstantLoaderImpl.a
        /* JADX INFO: renamed from: g */
        public void mo18938g(Name2 name2, ArrayList<AbstractC7384g<?>> elements) {
            Intrinsics.m19859f(elements, "elements");
            if (name2 == null) {
                return;
            }
            ValueParameterDescriptor valueParameterDescriptorM10029b = DescriptorResolverUtils.m10029b(name2, this.f16352d);
            if (valueParameterDescriptorM10029b != null) {
                HashMap<Name2, AbstractC7384g<?>> map = this.f16350b;
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f21294a;
                List<? extends AbstractC7384g<?>> listM6156c = collections.m6156c(elements);
                KotlinType2 type = valueParameterDescriptorM10029b.getType();
                Intrinsics.m19858e(type, "getType(...)");
                map.put(name2, constantValueFactory.m25658a(listM6156c, type));
                return;
            }
            if (BinaryClassAnnotationAndConstantLoaderImpl.this.m18915v(this.f16353e) && Intrinsics.m19854a(name2.m23597e(), "value")) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    if (obj instanceof C7378a) {
                        arrayList.add(obj);
                    }
                }
                List<AnnotationDescriptor> list = this.f16354f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add(((C7378a) it.next()).mo25656b());
                }
            }
        }

        @Override // p347j7.BinaryClassAnnotationAndConstantLoaderImpl.a
        /* JADX INFO: renamed from: h */
        public void mo18939h(Name2 name2, AbstractC7384g<?> value) {
            Intrinsics.m19859f(value, "value");
            if (name2 != null) {
                this.f16350b.put(name2, value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinaryClassAnnotationAndConstantLoaderImpl(ModuleDescriptor module, NotFoundClasses notFoundClasses, StorageManager storageManager, KotlinClassFinder kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
        this.f16332d = module;
        this.f16333e = notFoundClasses;
        this.f16334f = new AnnotationDeserializer(module, notFoundClasses);
        this.f16335g = JvmMetadataVersion.f19513i;
    }

    /* JADX INFO: renamed from: J */
    public final AbstractC7384g<?> m18927J(Name2 name2, Object obj) {
        AbstractC7384g<?> abstractC7384gM25660c = ConstantValueFactory.f21294a.m25660c(obj, this.f16332d);
        if (abstractC7384gM25660c != null) {
            return abstractC7384gM25660c;
        }
        return AbstractC7388k.f21298b.m25665a("Unsupported annotation argument: " + name2);
    }

    @Override // p347j7.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public AnnotationDescriptor mo18917x(C6528b proto, NameResolver nameResolver) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        return this.f16334f.m1259a(proto, nameResolver);
    }

    @Override // p347j7.AbstractBinaryClassAnnotationAndConstantLoader
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public AbstractC7384g<?> mo18894F(String desc, Object initializer) {
        Intrinsics.m19859f(desc, "desc");
        Intrinsics.m19859f(initializer, "initializer");
        if (Strings2.m7164P("ZBCS", desc, false, 2, null)) {
            int iIntValue = ((Integer) initializer).intValue();
            int iHashCode = desc.hashCode();
            if (iHashCode == 66) {
                if (desc.equals("B")) {
                    initializer = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 67) {
                if (desc.equals("C")) {
                    initializer = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 83) {
                if (desc.equals("S")) {
                    initializer = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 90 && desc.equals("Z")) {
                initializer = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(desc);
        }
        return ConstantValueFactory.f21294a.m25660c(initializer, this.f16332d);
    }

    /* JADX INFO: renamed from: M */
    public final ClassDescriptor m18930M(ClassId classId) {
        return findClassInModule.m5868c(this.f16332d, classId, this.f16333e);
    }

    /* JADX INFO: renamed from: N */
    public void m18931N(JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m19859f(jvmMetadataVersion, "<set-?>");
        this.f16335g = jvmMetadataVersion;
    }

    @Override // p347j7.AbstractBinaryClassAnnotationAndConstantLoader
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public AbstractC7384g<?> mo18896H(AbstractC7384g<?> constant) {
        AbstractC7384g<?> c7403z;
        Intrinsics.m19859f(constant, "constant");
        if (constant instanceof C7381d) {
            c7403z = new C7401x(((C7381d) constant).mo25656b().byteValue());
        } else if (constant instanceof C7398u) {
            c7403z = new C7376A(((C7398u) constant).mo25656b().shortValue());
        } else if (constant instanceof C7390m) {
            c7403z = new C7402y(((C7390m) constant).mo25656b().intValue());
        } else {
            if (!(constant instanceof C7395r)) {
                return constant;
            }
            c7403z = new C7403z(((C7395r) constant).mo25656b().longValue());
        }
        return c7403z;
    }

    @Override // p347j7.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: t */
    public JvmMetadataVersion mo18913t() {
        return this.f16335g;
    }

    @Override // p347j7.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: w */
    public KotlinJvmBinaryClass.a mo18916w(ClassId annotationClassId, SourceElement source, List<AnnotationDescriptor> result) {
        Intrinsics.m19859f(annotationClassId, "annotationClassId");
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(result, "result");
        return new b(m18930M(annotationClassId), annotationClassId, result, source);
    }
}
