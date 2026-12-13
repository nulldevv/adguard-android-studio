package p044E7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p035D7.SerializerExtensionProtocol;
import p080I7.KotlinType2;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p169S6.AnnotationDescriptor;
import p367l7.C6528b;
import p367l7.C6530d;
import p367l7.C6533g;
import p367l7.C6535i;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6545s;
import p367l7.C6547u;
import p386n6.Collections5;
import p386n6.Iterables2;
import p387n7.NameResolver;
import p387n7.ProtoBufUtil;
import p437s7.GeneratedMessageLite2;
import p437s7.MessageLite2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.d, reason: use source file name */
/* JADX INFO: compiled from: AnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationAndConstantLoaderImpl implements AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC7384g<?>> {

    /* JADX INFO: renamed from: a */
    public final SerializerExtensionProtocol f1038a;

    /* JADX INFO: renamed from: b */
    public final AnnotationDeserializer f1039b;

    /* JADX INFO: renamed from: E7.d$a */
    /* JADX INFO: compiled from: AnnotationAndConstantLoaderImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1040a;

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
            f1040a = iArr;
        }
    }

    public AnnotationAndConstantLoaderImpl(ModuleDescriptor module, NotFoundClasses notFoundClasses, SerializerExtensionProtocol protocol) {
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(protocol, "protocol");
        this.f1038a = protocol;
        this.f1039b = new AnnotationDeserializer(module, notFoundClasses);
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: a */
    public List<AnnotationDescriptor> mo1248a(ProtoContainer container, C6540n proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        GeneratedMessageLite2.f<C6540n, List<C6528b>> fVarM823j = this.f1038a.m823j();
        List listM22325m = fVarM823j != null ? (List) proto.m24135u(fVarM823j) : null;
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), container.m1194b()));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: c */
    public List<AnnotationDescriptor> mo1249c(ProtoContainer.a container) {
        Intrinsics.m19859f(container, "container");
        List listM22325m = (List) container.m1198f().m24135u(this.f1038a.m814a());
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), container.m1194b()));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: d */
    public List<AnnotationDescriptor> mo1250d(C6545s proto, NameResolver nameResolver) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        List listM22325m = (List) proto.m24135u(this.f1038a.m829p());
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: e */
    public List<AnnotationDescriptor> mo1251e(ProtoContainer container, C6533g proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        List listM22325m = (List) proto.m24135u(this.f1038a.m817d());
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), container.m1194b()));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: f */
    public List<AnnotationDescriptor> mo1252f(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        List listM22325m;
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(kind, "kind");
        if (proto instanceof C6530d) {
            listM22325m = (List) ((C6530d) proto).m24135u(this.f1038a.m816c());
        } else if (proto instanceof C6535i) {
            listM22325m = (List) ((C6535i) proto).m24135u(this.f1038a.m819f());
        } else {
            if (!(proto instanceof C6540n)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i9 = a.f1040a[kind.ordinal()];
            if (i9 == 1) {
                listM22325m = (List) ((C6540n) proto).m24135u(this.f1038a.m822i());
            } else if (i9 == 2) {
                listM22325m = (List) ((C6540n) proto).m24135u(this.f1038a.m826m());
            } else {
                if (i9 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto".toString());
                }
                listM22325m = (List) ((C6540n) proto).m24135u(this.f1038a.m827n());
            }
        }
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), container.m1194b()));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: g */
    public List<AnnotationDescriptor> mo1253g(ProtoContainer container, MessageLite2 callableProto, AnnotatedCallableKind kind, int i9, C6547u proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(callableProto, "callableProto");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(proto, "proto");
        List listM22325m = (List) proto.m24135u(this.f1038a.m821h());
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), container.m1194b()));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: h */
    public List<AnnotationDescriptor> mo1254h(C6543q proto, NameResolver nameResolver) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        List listM22325m = (List) proto.m24135u(this.f1038a.m828o());
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: i */
    public List<AnnotationDescriptor> mo1255i(ProtoContainer container, MessageLite2 proto, AnnotatedCallableKind kind) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(kind, "kind");
        List listM22325m = null;
        if (proto instanceof C6535i) {
            GeneratedMessageLite2.f<C6535i, List<C6528b>> fVarM820g = this.f1038a.m820g();
            if (fVarM820g != null) {
                listM22325m = (List) ((C6535i) proto).m24135u(fVarM820g);
            }
        } else {
            if (!(proto instanceof C6540n)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i9 = a.f1040a[kind.ordinal()];
            if (i9 != 1 && i9 != 2 && i9 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            GeneratedMessageLite2.f<C6540n, List<C6528b>> fVarM825l = this.f1038a.m825l();
            if (fVarM825l != null) {
                listM22325m = (List) ((C6540n) proto).m24135u(fVarM825l);
            }
        }
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), container.m1194b()));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationLoader
    /* JADX INFO: renamed from: k */
    public List<AnnotationDescriptor> mo1256k(ProtoContainer container, C6540n proto) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        GeneratedMessageLite2.f<C6540n, List<C6528b>> fVarM824k = this.f1038a.m824k();
        List listM22325m = fVarM824k != null ? (List) proto.m24135u(fVarM824k) : null;
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22325m, 10));
        Iterator it = listM22325m.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f1039b.m1259a((C6528b) it.next(), container.m1194b()));
        }
        return arrayList;
    }

    @Override // p044E7.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC7384g<?> mo1246b(ProtoContainer container, C6540n proto, KotlinType2 expectedType) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(expectedType, "expectedType");
        return null;
    }

    @Override // p044E7.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC7384g<?> mo1247j(ProtoContainer container, C6540n proto, KotlinType2 expectedType) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(expectedType, "expectedType");
        C6528b.b.c cVar = (C6528b.b.c) ProtoBufUtil.m22386a(proto, this.f1038a.m815b());
        if (cVar == null) {
            return null;
        }
        return this.f1039b.m1264f(expectedType, cVar, container.m1194b());
    }
}
