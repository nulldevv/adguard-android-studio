package p284b8;

import java.util.Collection;
import java.util.Set;
import p098J7.ClassDescriptor;
import p098J7.PackageFragmentDescriptor;
import p109K8.deserializationHelpers;
import p295c8.KotlinClassHeader;
import p313d8.C7959c;
import p313d8.C7968l;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p357h8.JvmMetadataVersion;
import p357h8.JvmNameResolver;
import p357h8.JvmProtoBufUtil;
import p368i8.Name2;
import p390k8.InvalidProtocolBufferException2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p522w8.ClassData;
import p522w8.IncompatibleVersionErrorData;
import p522w8.context5;
import p543y8.DeserializedContainerSource;
import p543y8.DeserializedPackageMemberScope;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b8.j, reason: use source file name */
/* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedDescriptorResolver {

    /* JADX INFO: renamed from: b */
    public static final a f14395b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final Set<KotlinClassHeader.a> f14396c = SetsJVM.m28320c(KotlinClassHeader.a.CLASS);

    /* JADX INFO: renamed from: d */
    public static final Set<KotlinClassHeader.a> f14397d = Sets2.m28326i(KotlinClassHeader.a.FILE_FACADE, KotlinClassHeader.a.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e */
    public static final JvmMetadataVersion f14398e = new JvmMetadataVersion(1, 1, 2);

    /* JADX INFO: renamed from: f */
    public static final JvmMetadataVersion f14399f = new JvmMetadataVersion(1, 1, 11);

    /* JADX INFO: renamed from: g */
    public static final JvmMetadataVersion f14400g = new JvmMetadataVersion(1, 1, 13);

    /* JADX INFO: renamed from: a */
    public context5 f14401a;

    /* JADX INFO: renamed from: b8.j$a */
    /* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final JvmMetadataVersion m15814a() {
            return DeserializedDescriptorResolver.f14400g;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b8.j$b */
    /* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
    public static final class b extends Lambda implements InterfaceC10177a<Collection<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public static final b f14402e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<Name2> invoke() {
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: b */
    public final MemberScope3 m15801b(PackageFragmentDescriptor descriptor, KotlinJvmBinaryClass kotlinClass) {
        String[] strArrM16397g;
        Tuples<JvmNameResolver, C7968l> tuplesM29627m;
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(kotlinClass, "kotlinClass");
        String[] strArrM15810k = m15810k(kotlinClass, f14397d);
        if (strArrM15810k == null || (strArrM16397g = kotlinClass.mo9306b().m16397g()) == null) {
            return null;
        }
        try {
            try {
                tuplesM29627m = JvmProtoBufUtil.m29627m(strArrM15810k, strArrM16397g);
            } catch (InvalidProtocolBufferException2 e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e10);
            }
        } catch (Throwable th) {
            if (m15806g() || kotlinClass.mo9306b().m16394d().m29614h(m15805f())) {
                throw th;
            }
            tuplesM29627m = null;
        }
        if (tuplesM29627m == null) {
            return null;
        }
        JvmNameResolver jvmNameResolverM27664a = tuplesM29627m.m27664a();
        C7968l c7968lM27665b = tuplesM29627m.m27665b();
        JvmPackagePartSource jvmPackagePartSource = new JvmPackagePartSource(kotlinClass, c7968lM27665b, jvmNameResolverM27664a, m15804e(kotlinClass), m15808i(kotlinClass), m15802c(kotlinClass));
        return new DeserializedPackageMemberScope(descriptor, c7968lM27665b, jvmNameResolverM27664a, kotlinClass.mo9306b().m16394d(), jvmPackagePartSource, m15803d(), "scope for " + jvmPackagePartSource + " in " + descriptor, b.f14402e);
    }

    /* JADX INFO: renamed from: c */
    public final DeserializedContainerSource m15802c(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (m15803d().m39652g().mo39669b()) {
            return DeserializedContainerSource.STABLE;
        }
        if (kotlinJvmBinaryClass.mo9306b().m16400j()) {
            return DeserializedContainerSource.FIR_UNSTABLE;
        }
        return kotlinJvmBinaryClass.mo9306b().m16401k() ? DeserializedContainerSource.IR_UNSTABLE : DeserializedContainerSource.STABLE;
    }

    /* JADX INFO: renamed from: d */
    public final context5 m15803d() {
        context5 context5Var = this.f14401a;
        if (context5Var != null) {
            return context5Var;
        }
        Intrinsics3.m34284x("components");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> m15804e(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (m15806g() || kotlinJvmBinaryClass.mo9306b().m16394d().m29614h(m15805f())) {
            return null;
        }
        return new IncompatibleVersionErrorData<>(kotlinJvmBinaryClass.mo9306b().m16394d(), JvmMetadataVersion.f32842i, m15805f(), m15805f().m29617k(kotlinJvmBinaryClass.mo9306b().m16394d().m29616j()), kotlinJvmBinaryClass.getLocation(), kotlinJvmBinaryClass.mo9309j());
    }

    /* JADX INFO: renamed from: f */
    public final JvmMetadataVersion m15805f() {
        return deserializationHelpers.m7244a(m15803d().m39652g());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15806g() {
        return m15803d().m39652g().mo39672e();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15807h(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return !m15803d().m39652g().mo39670c() && kotlinJvmBinaryClass.mo9306b().m16399i() && Intrinsics3.m34262b(kotlinJvmBinaryClass.mo9306b().m16394d(), f14399f);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m15808i(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return (m15803d().m39652g().mo39673f() && (kotlinJvmBinaryClass.mo9306b().m16399i() || Intrinsics3.m34262b(kotlinJvmBinaryClass.mo9306b().m16394d(), f14398e))) || m15807h(kotlinJvmBinaryClass);
    }

    /* JADX INFO: renamed from: j */
    public final ClassData m15809j(KotlinJvmBinaryClass kotlinClass) {
        String[] strArrM16397g;
        Tuples<JvmNameResolver, C7959c> tuplesM29624i;
        Intrinsics3.m34267g(kotlinClass, "kotlinClass");
        String[] strArrM15810k = m15810k(kotlinClass, f14396c);
        if (strArrM15810k == null || (strArrM16397g = kotlinClass.mo9306b().m16397g()) == null) {
            return null;
        }
        try {
            try {
                tuplesM29624i = JvmProtoBufUtil.m29624i(strArrM15810k, strArrM16397g);
            } catch (InvalidProtocolBufferException2 e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e10);
            }
        } catch (Throwable th) {
            if (m15806g() || kotlinClass.mo9306b().m16394d().m29614h(m15805f())) {
                throw th;
            }
            tuplesM29624i = null;
        }
        if (tuplesM29624i == null) {
            return null;
        }
        return new ClassData(tuplesM29624i.m27664a(), tuplesM29624i.m27665b(), kotlinClass.mo9306b().m16394d(), new KotlinJvmBinarySourceElement(kotlinClass, m15804e(kotlinClass), m15808i(kotlinClass), m15802c(kotlinClass)));
    }

    /* JADX INFO: renamed from: k */
    public final String[] m15810k(KotlinJvmBinaryClass kotlinJvmBinaryClass, Set<? extends KotlinClassHeader.a> set) {
        KotlinClassHeader kotlinClassHeaderMo9306b = kotlinJvmBinaryClass.mo9306b();
        String[] strArrM16391a = kotlinClassHeaderMo9306b.m16391a();
        if (strArrM16391a == null) {
            strArrM16391a = kotlinClassHeaderMo9306b.m16392b();
        }
        if (strArrM16391a == null || !set.contains(kotlinClassHeaderMo9306b.m16393c())) {
            return null;
        }
        return strArrM16391a;
    }

    /* JADX INFO: renamed from: l */
    public final ClassDescriptor m15811l(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics3.m34267g(kotlinClass, "kotlinClass");
        ClassData classDataM15809j = m15809j(kotlinClass);
        if (classDataM15809j == null) {
            return null;
        }
        return m15803d().m39651f().m39639d(kotlinClass.mo9309j(), classDataM15809j);
    }

    /* JADX INFO: renamed from: m */
    public final void m15812m(DeserializationComponentsForJava components) {
        Intrinsics3.m34267g(components, "components");
        m15813n(components.m15793a());
    }

    /* JADX INFO: renamed from: n */
    public final void m15813n(context5 context5Var) {
        Intrinsics3.m34267g(context5Var, "<set-?>");
        this.f14401a = context5Var;
    }
}
