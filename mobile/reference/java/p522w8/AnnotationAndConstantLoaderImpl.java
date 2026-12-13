package p522w8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p108K7.AnnotationDescriptor;
import p313d8.C7958b;
import p313d8.C7960d;
import p313d8.C7963g;
import p313d8.C7965i;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7975s;
import p313d8.C7977u;
import p334f7.Collections4;
import p334f7.Iterables2;
import p335f8.NameResolver;
import p335f8.ProtoBufUtil;
import p390k8.GeneratedMessageLite2;
import p390k8.MessageLite2;
import p434o8.AbstractC9874g;
import p511v8.SerializerExtensionProtocol;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.d, reason: use source file name */
/* JADX INFO: compiled from: AnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationAndConstantLoaderImpl implements AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC9874g<?>> {

    /* JADX INFO: renamed from: a */
    public final SerializerExtensionProtocol f41580a;

    /* JADX INFO: renamed from: b */
    public final AnnotationDeserializer f41581b;

    /* JADX INFO: renamed from: w8.d$a */
    /* JADX INFO: compiled from: AnnotationAndConstantLoaderImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41582a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41582a = iArr;
        }
    }

    public AnnotationAndConstantLoaderImpl(ModuleDescriptor module, NotFoundClasses notFoundClasses, SerializerExtensionProtocol protocol) {
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(protocol, "protocol");
        this.f41580a = protocol;
        this.f41581b = new AnnotationDeserializer(module, notFoundClasses);
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: b */
    public List<AnnotationDescriptor> mo15739b(ProtoContainer container, C7963g proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        List listM28624m = (List) proto.m34075u(this.f41580a.m39432d());
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), container.m39575b()));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: d */
    public List<AnnotationDescriptor> mo15740d(ProtoContainer.a container) {
        Intrinsics3.m34267g(container, "container");
        List listM28624m = (List) container.m39579f().m34075u(this.f41580a.m39429a());
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), container.m39575b()));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: e */
    public List<AnnotationDescriptor> mo15741e(ProtoContainer container, MessageLite2 callableProto, AnnotatedCallableKind kind, int i10, C7977u proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(callableProto, "callableProto");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(proto, "proto");
        List listM28624m = (List) proto.m34075u(this.f41580a.m39436h());
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), container.m39575b()));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: f */
    public List<AnnotationDescriptor> mo15742f(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        List listM28624m;
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(kind, "kind");
        if (proto instanceof C7960d) {
            listM28624m = (List) ((C7960d) proto).m34075u(this.f41580a.m39431c());
        } else if (proto instanceof C7965i) {
            listM28624m = (List) ((C7965i) proto).m34075u(this.f41580a.m39434f());
        } else {
            if (!(proto instanceof C7970n)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = a.f41582a[kind.ordinal()];
            if (i10 == 1) {
                listM28624m = (List) ((C7970n) proto).m34075u(this.f41580a.m39437i());
            } else if (i10 == 2) {
                listM28624m = (List) ((C7970n) proto).m34075u(this.f41580a.m39441m());
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto".toString());
                }
                listM28624m = (List) ((C7970n) proto).m34075u(this.f41580a.m39442n());
            }
        }
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), container.m39575b()));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: g */
    public List<AnnotationDescriptor> mo15743g(C7973q proto, NameResolver nameResolver) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        List listM28624m = (List) proto.m34075u(this.f41580a.m39443o());
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: h */
    public List<AnnotationDescriptor> mo15744h(ProtoContainer container, C7970n proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        GeneratedMessageLite2.f<C7970n, List<C7958b>> fVarM39439k = this.f41580a.m39439k();
        List listM28624m = fVarM39439k != null ? (List) proto.m34075u(fVarM39439k) : null;
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), container.m39575b()));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: i */
    public List<AnnotationDescriptor> mo15745i(ProtoContainer container, C7970n proto) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        GeneratedMessageLite2.f<C7970n, List<C7958b>> fVarM39438j = this.f41580a.m39438j();
        List listM28624m = fVarM39438j != null ? (List) proto.m34075u(fVarM39438j) : null;
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), container.m39575b()));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: j */
    public List<AnnotationDescriptor> mo15746j(C7975s proto, NameResolver nameResolver) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        List listM28624m = (List) proto.m34075u(this.f41580a.m39444p());
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationLoader
    /* JADX INFO: renamed from: k */
    public List<AnnotationDescriptor> mo15747k(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(kind, "kind");
        List listM28624m = null;
        if (proto instanceof C7965i) {
            GeneratedMessageLite2.f<C7965i, List<C7958b>> fVarM39435g = this.f41580a.m39435g();
            if (fVarM39435g != null) {
                listM28624m = (List) ((C7965i) proto).m34075u(fVarM39435g);
            }
        } else {
            if (!(proto instanceof C7970n)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = a.f41582a[kind.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            GeneratedMessageLite2.f<C7970n, List<C7958b>> fVarM39440l = this.f41580a.m39440l();
            if (fVarM39440l != null) {
                listM28624m = (List) ((C7970n) proto).m34075u(fVarM39440l);
            }
        }
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28624m, 10));
        Iterator it = listM28624m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f41581b.m39624a((C7958b) it.next(), container.m39575b()));
        }
        return arrayList;
    }

    @Override // p522w8.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC9874g<?> mo15727c(ProtoContainer container, C7970n proto, KotlinType2 expectedType) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(expectedType, "expectedType");
        return null;
    }

    @Override // p522w8.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC9874g<?> mo15726a(ProtoContainer container, C7970n proto, KotlinType2 expectedType) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(expectedType, "expectedType");
        C7958b.b.c cVar = (C7958b.b.c) ProtoBufUtil.m28685a(proto, this.f41580a.m39430b());
        if (cVar == null) {
            return null;
        }
        return this.f41581b.m39629f(expectedType, cVar, container.m39575b());
    }
}
