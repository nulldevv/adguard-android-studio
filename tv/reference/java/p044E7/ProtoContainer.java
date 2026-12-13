package p044E7;

import p160R6.SourceElement;
import p367l7.C6529c;
import p387n7.Flags2;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.A, reason: use source file name */
/* JADX INFO: compiled from: ProtoContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ProtoContainer {

    /* JADX INFO: renamed from: a */
    public final NameResolver f994a;

    /* JADX INFO: renamed from: b */
    public final TypeTable f995b;

    /* JADX INFO: renamed from: c */
    public final SourceElement f996c;

    /* JADX INFO: renamed from: E7.A$a */
    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class a extends ProtoContainer {

        /* JADX INFO: renamed from: d */
        public final C6529c f997d;

        /* JADX INFO: renamed from: e */
        public final a f998e;

        /* JADX INFO: renamed from: f */
        public final ClassId f999f;

        /* JADX INFO: renamed from: g */
        public final C6529c.c f1000g;

        /* JADX INFO: renamed from: h */
        public final boolean f1001h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6529c classProto, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, a aVar) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.m19859f(classProto, "classProto");
            Intrinsics.m19859f(nameResolver, "nameResolver");
            Intrinsics.m19859f(typeTable, "typeTable");
            this.f997d = classProto;
            this.f998e = aVar;
            this.f999f = NameResolverUtil.m1356a(nameResolver, classProto.m20230F0());
            C6529c.c cVarMo22372d = Flags2.f18857f.mo22372d(classProto.m20229E0());
            this.f1000g = cVarMo22372d == null ? C6529c.c.CLASS : cVarMo22372d;
            Boolean boolMo22372d = Flags2.f18858g.mo22372d(classProto.m20229E0());
            Intrinsics.m19858e(boolMo22372d, "get(...)");
            this.f1001h = boolMo22372d.booleanValue();
        }

        @Override // p044E7.ProtoContainer
        /* JADX INFO: renamed from: a */
        public FqName mo1193a() {
            FqName fqNameM23551b = this.f999f.m23551b();
            Intrinsics.m19858e(fqNameM23551b, "asSingleFqName(...)");
            return fqNameM23551b;
        }

        /* JADX INFO: renamed from: e */
        public final ClassId m1197e() {
            return this.f999f;
        }

        /* JADX INFO: renamed from: f */
        public final C6529c m1198f() {
            return this.f997d;
        }

        /* JADX INFO: renamed from: g */
        public final C6529c.c m1199g() {
            return this.f1000g;
        }

        /* JADX INFO: renamed from: h */
        public final a m1200h() {
            return this.f998e;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m1201i() {
            return this.f1001h;
        }
    }

    /* JADX INFO: renamed from: E7.A$b */
    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class b extends ProtoContainer {

        /* JADX INFO: renamed from: d */
        public final FqName f1002d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FqName fqName, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.m19859f(fqName, "fqName");
            Intrinsics.m19859f(nameResolver, "nameResolver");
            Intrinsics.m19859f(typeTable, "typeTable");
            this.f1002d = fqName;
        }

        @Override // p044E7.ProtoContainer
        /* JADX INFO: renamed from: a */
        public FqName mo1193a() {
            return this.f1002d;
        }
    }

    public /* synthetic */ ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(nameResolver, typeTable, sourceElement);
    }

    /* JADX INFO: renamed from: a */
    public abstract FqName mo1193a();

    /* JADX INFO: renamed from: b */
    public final NameResolver m1194b() {
        return this.f994a;
    }

    /* JADX INFO: renamed from: c */
    public final SourceElement m1195c() {
        return this.f996c;
    }

    /* JADX INFO: renamed from: d */
    public final TypeTable m1196d() {
        return this.f995b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + mo1193a();
    }

    public ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
        this.f994a = nameResolver;
        this.f995b = typeTable;
        this.f996c = sourceElement;
    }
}
