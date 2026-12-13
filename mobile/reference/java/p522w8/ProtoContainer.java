package p522w8;

import p098J7.SourceElement;
import p313d8.C7959c;
import p335f8.Flags2;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p368i8.ClassId;
import p368i8.FqName;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.A, reason: use source file name */
/* JADX INFO: compiled from: ProtoContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ProtoContainer {

    /* JADX INFO: renamed from: a */
    public final NameResolver f41536a;

    /* JADX INFO: renamed from: b */
    public final TypeTable f41537b;

    /* JADX INFO: renamed from: c */
    public final SourceElement f41538c;

    /* JADX INFO: renamed from: w8.A$a */
    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class a extends ProtoContainer {

        /* JADX INFO: renamed from: d */
        public final C7959c f41539d;

        /* JADX INFO: renamed from: e */
        public final a f41540e;

        /* JADX INFO: renamed from: f */
        public final ClassId f41541f;

        /* JADX INFO: renamed from: g */
        public final C7959c.c f41542g;

        /* JADX INFO: renamed from: h */
        public final boolean f41543h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7959c classProto, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, a aVar) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics3.m34267g(classProto, "classProto");
            Intrinsics3.m34267g(nameResolver, "nameResolver");
            Intrinsics3.m34267g(typeTable, "typeTable");
            this.f41539d = classProto;
            this.f41540e = aVar;
            this.f41541f = NameResolverUtil.m39715a(nameResolver, classProto.m26617F0());
            C7959c.c cVarMo28671d = Flags2.f31967f.mo28671d(classProto.m26616E0());
            this.f41542g = cVarMo28671d == null ? C7959c.c.CLASS : cVarMo28671d;
            Boolean boolMo28671d = Flags2.f31968g.mo28671d(classProto.m26616E0());
            Intrinsics3.m34266f(boolMo28671d, "get(...)");
            this.f41543h = boolMo28671d.booleanValue();
        }

        @Override // p522w8.ProtoContainer
        /* JADX INFO: renamed from: a */
        public FqName mo39574a() {
            FqName fqNameM29854b = this.f41541f.m29854b();
            Intrinsics3.m34266f(fqNameM29854b, "asSingleFqName(...)");
            return fqNameM29854b;
        }

        /* JADX INFO: renamed from: e */
        public final ClassId m39578e() {
            return this.f41541f;
        }

        /* JADX INFO: renamed from: f */
        public final C7959c m39579f() {
            return this.f41539d;
        }

        /* JADX INFO: renamed from: g */
        public final C7959c.c m39580g() {
            return this.f41542g;
        }

        /* JADX INFO: renamed from: h */
        public final a m39581h() {
            return this.f41540e;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m39582i() {
            return this.f41543h;
        }
    }

    /* JADX INFO: renamed from: w8.A$b */
    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class b extends ProtoContainer {

        /* JADX INFO: renamed from: d */
        public final FqName f41544d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FqName fqName, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics3.m34267g(fqName, "fqName");
            Intrinsics3.m34267g(nameResolver, "nameResolver");
            Intrinsics3.m34267g(typeTable, "typeTable");
            this.f41544d = fqName;
        }

        @Override // p522w8.ProtoContainer
        /* JADX INFO: renamed from: a */
        public FqName mo39574a() {
            return this.f41544d;
        }
    }

    public /* synthetic */ ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(nameResolver, typeTable, sourceElement);
    }

    /* JADX INFO: renamed from: a */
    public abstract FqName mo39574a();

    /* JADX INFO: renamed from: b */
    public final NameResolver m39575b() {
        return this.f41536a;
    }

    /* JADX INFO: renamed from: c */
    public final SourceElement m39576c() {
        return this.f41538c;
    }

    /* JADX INFO: renamed from: d */
    public final TypeTable m39577d() {
        return this.f41537b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + mo39574a();
    }

    public ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
        this.f41536a = nameResolver;
        this.f41537b = typeTable;
        this.f41538c = sourceElement;
    }
}
