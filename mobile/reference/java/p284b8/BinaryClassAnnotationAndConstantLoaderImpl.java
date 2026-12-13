package p284b8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.ClassDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.SourceElement;
import p098J7.ValueParameterDescriptor;
import p098J7.findClassInModule;
import p108K7.AnnotationDescriptor;
import p108K7.AnnotationDescriptorImpl;
import p109K8.collections;
import p139N8.Strings2;
import p198T7.DescriptorResolverUtils;
import p313d8.C7958b;
import p334f7._Collections;
import p335f8.NameResolver;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p434o8.AbstractC9878k;
import p434o8.C9866A;
import p434o8.C9868a;
import p434o8.C9871d;
import p434o8.C9877j;
import p434o8.C9880m;
import p434o8.C9884q;
import p434o8.C9885r;
import p434o8.C9888u;
import p434o8.C9891x;
import p434o8.C9892y;
import p434o8.C9893z;
import p434o8.ClassLiteralValue;
import p434o8.ConstantValueFactory;
import p522w8.AnnotationDeserializer;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.e, reason: use source file name */
/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BinaryClassAnnotationAndConstantLoaderImpl extends AbstractBinaryClassAnnotationAndConstantLoader<AnnotationDescriptor, AbstractC9874g<?>> {

    /* JADX INFO: renamed from: d */
    public final ModuleDescriptor f14367d;

    /* JADX INFO: renamed from: e */
    public final NotFoundClasses f14368e;

    /* JADX INFO: renamed from: f */
    public final AnnotationDeserializer f14369f;

    /* JADX INFO: renamed from: g */
    public JvmMetadataVersion f14370g;

    /* JADX INFO: renamed from: b8.e$a */
    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    public abstract class a implements KotlinJvmBinaryClass.a {

        /* JADX INFO: renamed from: b8.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class C11089a implements KotlinJvmBinaryClass.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ KotlinJvmBinaryClass.a f14372a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ KotlinJvmBinaryClass.a f14373b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ a f14374c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Name2 f14375d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ArrayList<AnnotationDescriptor> f14376e;

            public C11089a(KotlinJvmBinaryClass.a aVar, a aVar2, Name2 name2, ArrayList<AnnotationDescriptor> arrayList) {
                this.f14373b = aVar;
                this.f14374c = aVar2;
                this.f14375d = name2;
                this.f14376e = arrayList;
                this.f14372a = aVar;
            }

            @Override // p284b8.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: a */
            public void mo15780a() {
                this.f14373b.mo15780a();
                this.f14374c.mo15779h(this.f14375d, new C9868a((AnnotationDescriptor) _Collections.m28179M0(this.f14376e)));
            }

            @Override // p284b8.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: b */
            public void mo15773b(Name2 name2, ClassId enumClassId, Name2 enumEntryName) {
                Intrinsics3.m34267g(enumClassId, "enumClassId");
                Intrinsics3.m34267g(enumEntryName, "enumEntryName");
                this.f14372a.mo15773b(name2, enumClassId, enumEntryName);
            }

            @Override // p284b8.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: c */
            public KotlinJvmBinaryClass.a mo15774c(Name2 name2, ClassId classId) {
                Intrinsics3.m34267g(classId, "classId");
                return this.f14372a.mo15774c(name2, classId);
            }

            @Override // p284b8.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: d */
            public void mo15775d(Name2 name2, ClassLiteralValue value) {
                Intrinsics3.m34267g(value, "value");
                this.f14372a.mo15775d(name2, value);
            }

            @Override // p284b8.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: e */
            public KotlinJvmBinaryClass.b mo15776e(Name2 name2) {
                return this.f14372a.mo15776e(name2);
            }

            @Override // p284b8.KotlinJvmBinaryClass.a
            /* JADX INFO: renamed from: f */
            public void mo15777f(Name2 name2, Object obj) {
                this.f14372a.mo15777f(name2, obj);
            }
        }

        /* JADX INFO: renamed from: b8.e$a$b */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class b implements KotlinJvmBinaryClass.b {

            /* JADX INFO: renamed from: a */
            public final ArrayList<AbstractC9874g<?>> f14377a = new ArrayList<>();

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BinaryClassAnnotationAndConstantLoaderImpl f14378b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Name2 f14379c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a f14380d;

            /* JADX INFO: renamed from: b8.e$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
            public static final class C11090a implements KotlinJvmBinaryClass.a {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ KotlinJvmBinaryClass.a f14381a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ KotlinJvmBinaryClass.a f14382b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ b f14383c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ ArrayList<AnnotationDescriptor> f14384d;

                public C11090a(KotlinJvmBinaryClass.a aVar, b bVar, ArrayList<AnnotationDescriptor> arrayList) {
                    this.f14382b = aVar;
                    this.f14383c = bVar;
                    this.f14384d = arrayList;
                    this.f14381a = aVar;
                }

                @Override // p284b8.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: a */
                public void mo15780a() {
                    this.f14382b.mo15780a();
                    this.f14383c.f14377a.add(new C9868a((AnnotationDescriptor) _Collections.m28179M0(this.f14384d)));
                }

                @Override // p284b8.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: b */
                public void mo15773b(Name2 name2, ClassId enumClassId, Name2 enumEntryName) {
                    Intrinsics3.m34267g(enumClassId, "enumClassId");
                    Intrinsics3.m34267g(enumEntryName, "enumEntryName");
                    this.f14381a.mo15773b(name2, enumClassId, enumEntryName);
                }

                @Override // p284b8.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: c */
                public KotlinJvmBinaryClass.a mo15774c(Name2 name2, ClassId classId) {
                    Intrinsics3.m34267g(classId, "classId");
                    return this.f14381a.mo15774c(name2, classId);
                }

                @Override // p284b8.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: d */
                public void mo15775d(Name2 name2, ClassLiteralValue value) {
                    Intrinsics3.m34267g(value, "value");
                    this.f14381a.mo15775d(name2, value);
                }

                @Override // p284b8.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: e */
                public KotlinJvmBinaryClass.b mo15776e(Name2 name2) {
                    return this.f14381a.mo15776e(name2);
                }

                @Override // p284b8.KotlinJvmBinaryClass.a
                /* JADX INFO: renamed from: f */
                public void mo15777f(Name2 name2, Object obj) {
                    this.f14381a.mo15777f(name2, obj);
                }
            }

            public b(BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl, Name2 name2, a aVar) {
                this.f14378b = binaryClassAnnotationAndConstantLoaderImpl;
                this.f14379c = name2;
                this.f14380d = aVar;
            }

            @Override // p284b8.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: a */
            public void mo15782a() {
                this.f14380d.mo15778g(this.f14379c, this.f14377a);
            }

            @Override // p284b8.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: b */
            public void mo15783b(Object obj) {
                this.f14377a.add(this.f14378b.m15767J(this.f14379c, obj));
            }

            @Override // p284b8.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: c */
            public void mo15784c(ClassLiteralValue value) {
                Intrinsics3.m34267g(value, "value");
                this.f14377a.add(new C9884q(value));
            }

            @Override // p284b8.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: d */
            public KotlinJvmBinaryClass.a mo15785d(ClassId classId) {
                Intrinsics3.m34267g(classId, "classId");
                ArrayList arrayList = new ArrayList();
                BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = this.f14378b;
                SourceElement NO_SOURCE = SourceElement.f5860a;
                Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
                KotlinJvmBinaryClass.a aVarMo15756w = binaryClassAnnotationAndConstantLoaderImpl.mo15756w(classId, NO_SOURCE, arrayList);
                Intrinsics3.m34264d(aVarMo15756w);
                return new C11090a(aVarMo15756w, this, arrayList);
            }

            @Override // p284b8.KotlinJvmBinaryClass.b
            /* JADX INFO: renamed from: e */
            public void mo15786e(ClassId enumClassId, Name2 enumEntryName) {
                Intrinsics3.m34267g(enumClassId, "enumClassId");
                Intrinsics3.m34267g(enumEntryName, "enumEntryName");
                this.f14377a.add(new C9877j(enumClassId, enumEntryName));
            }
        }

        public a() {
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: b */
        public void mo15773b(Name2 name2, ClassId enumClassId, Name2 enumEntryName) {
            Intrinsics3.m34267g(enumClassId, "enumClassId");
            Intrinsics3.m34267g(enumEntryName, "enumEntryName");
            mo15779h(name2, new C9877j(enumClassId, enumEntryName));
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.a mo15774c(Name2 name2, ClassId classId) {
            Intrinsics3.m34267g(classId, "classId");
            ArrayList arrayList = new ArrayList();
            BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = BinaryClassAnnotationAndConstantLoaderImpl.this;
            SourceElement NO_SOURCE = SourceElement.f5860a;
            Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
            KotlinJvmBinaryClass.a aVarMo15756w = binaryClassAnnotationAndConstantLoaderImpl.mo15756w(classId, NO_SOURCE, arrayList);
            Intrinsics3.m34264d(aVarMo15756w);
            return new C11089a(aVarMo15756w, this, name2, arrayList);
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: d */
        public void mo15775d(Name2 name2, ClassLiteralValue value) {
            Intrinsics3.m34267g(value, "value");
            mo15779h(name2, new C9884q(value));
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: e */
        public KotlinJvmBinaryClass.b mo15776e(Name2 name2) {
            return new b(BinaryClassAnnotationAndConstantLoaderImpl.this, name2, this);
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: f */
        public void mo15777f(Name2 name2, Object obj) {
            mo15779h(name2, BinaryClassAnnotationAndConstantLoaderImpl.this.m15767J(name2, obj));
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo15778g(Name2 name2, ArrayList<AbstractC9874g<?>> arrayList);

        /* JADX INFO: renamed from: h */
        public abstract void mo15779h(Name2 name2, AbstractC9874g<?> abstractC9874g);
    }

    /* JADX INFO: renamed from: b8.e$b */
    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    public static final class b extends a {

        /* JADX INFO: renamed from: b */
        public final HashMap<Name2, AbstractC9874g<?>> f14385b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ClassDescriptor f14387d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ClassId f14388e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ List<AnnotationDescriptor> f14389f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ SourceElement f14390g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ClassDescriptor classDescriptor, ClassId classId, List<AnnotationDescriptor> list, SourceElement sourceElement) {
            super();
            this.f14387d = classDescriptor;
            this.f14388e = classId;
            this.f14389f = list;
            this.f14390g = sourceElement;
            this.f14385b = new HashMap<>();
        }

        @Override // p284b8.KotlinJvmBinaryClass.a
        /* JADX INFO: renamed from: a */
        public void mo15780a() {
            if (BinaryClassAnnotationAndConstantLoaderImpl.this.m15721D(this.f14388e, this.f14385b) || BinaryClassAnnotationAndConstantLoaderImpl.this.m15755v(this.f14388e)) {
                return;
            }
            this.f14389f.add(new AnnotationDescriptorImpl(this.f14387d.mo6912r(), this.f14385b, this.f14390g));
        }

        @Override // p284b8.BinaryClassAnnotationAndConstantLoaderImpl.a
        /* JADX INFO: renamed from: g */
        public void mo15778g(Name2 name2, ArrayList<AbstractC9874g<?>> elements) {
            Intrinsics3.m34267g(elements, "elements");
            if (name2 == null) {
                return;
            }
            ValueParameterDescriptor valueParameterDescriptorM11630b = DescriptorResolverUtils.m11630b(name2, this.f14387d);
            if (valueParameterDescriptorM11630b != null) {
                HashMap<Name2, AbstractC9874g<?>> map = this.f14385b;
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f38846a;
                List<? extends AbstractC9874g<?>> listM7230c = collections.m7230c(elements);
                KotlinType2 type = valueParameterDescriptorM11630b.getType();
                Intrinsics3.m34266f(type, "getType(...)");
                map.put(name2, constantValueFactory.m36801a(listM7230c, type));
                return;
            }
            if (BinaryClassAnnotationAndConstantLoaderImpl.this.m15755v(this.f14388e) && Intrinsics3.m34262b(name2.m29900d(), "value")) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    if (obj instanceof C9868a) {
                        arrayList.add(obj);
                    }
                }
                List<AnnotationDescriptor> list = this.f14389f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add(((C9868a) it.next()).mo36799b());
                }
            }
        }

        @Override // p284b8.BinaryClassAnnotationAndConstantLoaderImpl.a
        /* JADX INFO: renamed from: h */
        public void mo15779h(Name2 name2, AbstractC9874g<?> value) {
            Intrinsics3.m34267g(value, "value");
            if (name2 != null) {
                this.f14385b.put(name2, value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinaryClassAnnotationAndConstantLoaderImpl(ModuleDescriptor module, NotFoundClasses notFoundClasses, StorageManager storageManager, KotlinClassFinder kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
        this.f14367d = module;
        this.f14368e = notFoundClasses;
        this.f14369f = new AnnotationDeserializer(module, notFoundClasses);
        this.f14370g = JvmMetadataVersion.f32842i;
    }

    /* JADX INFO: renamed from: J */
    public final AbstractC9874g<?> m15767J(Name2 name2, Object obj) {
        AbstractC9874g<?> abstractC9874gM36803c = ConstantValueFactory.f38846a.m36803c(obj, this.f14367d);
        if (abstractC9874gM36803c != null) {
            return abstractC9874gM36803c;
        }
        return AbstractC9878k.f38850b.m36808a("Unsupported annotation argument: " + name2);
    }

    @Override // p284b8.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public AnnotationDescriptor mo15757x(C7958b proto, NameResolver nameResolver) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        return this.f14369f.m39624a(proto, nameResolver);
    }

    @Override // p284b8.AbstractBinaryClassAnnotationAndConstantLoader
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public AbstractC9874g<?> mo15723F(String desc, Object initializer) {
        Intrinsics3.m34267g(desc, "desc");
        Intrinsics3.m34267g(initializer, "initializer");
        if (Strings2.m9018P("ZBCS", desc, false, 2, null)) {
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
        return ConstantValueFactory.f38846a.m36803c(initializer, this.f14367d);
    }

    /* JADX INFO: renamed from: M */
    public final ClassDescriptor m15770M(ClassId classId) {
        return findClassInModule.m6989c(this.f14367d, classId, this.f14368e);
    }

    /* JADX INFO: renamed from: N */
    public void m15771N(JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics3.m34267g(jvmMetadataVersion, "<set-?>");
        this.f14370g = jvmMetadataVersion;
    }

    @Override // p284b8.AbstractBinaryClassAnnotationAndConstantLoader
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public AbstractC9874g<?> mo15725H(AbstractC9874g<?> constant) {
        AbstractC9874g<?> c9893z;
        Intrinsics3.m34267g(constant, "constant");
        if (constant instanceof C9871d) {
            c9893z = new C9891x(((C9871d) constant).mo36799b().byteValue());
        } else if (constant instanceof C9888u) {
            c9893z = new C9866A(((C9888u) constant).mo36799b().shortValue());
        } else if (constant instanceof C9880m) {
            c9893z = new C9892y(((C9880m) constant).mo36799b().intValue());
        } else {
            if (!(constant instanceof C9885r)) {
                return constant;
            }
            c9893z = new C9893z(((C9885r) constant).mo36799b().longValue());
        }
        return c9893z;
    }

    @Override // p284b8.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: t */
    public JvmMetadataVersion mo15753t() {
        return this.f14370g;
    }

    @Override // p284b8.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: w */
    public KotlinJvmBinaryClass.a mo15756w(ClassId annotationClassId, SourceElement source, List<AnnotationDescriptor> result) {
        Intrinsics3.m34267g(annotationClassId, "annotationClassId");
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(result, "result");
        return new b(m15770M(annotationClassId), annotationClassId, result, source);
    }
}
