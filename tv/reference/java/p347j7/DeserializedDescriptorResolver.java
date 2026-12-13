package p347j7;

import java.util.Collection;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p044E7.ClassData;
import p044E7.IncompatibleVersionErrorData;
import p044E7.context;
import p062G7.DeserializedContainerSource;
import p062G7.DeserializedPackageMemberScope;
import p160R6.ClassDescriptor;
import p160R6.PackageFragmentDescriptor;
import p170S7.deserializationHelpers;
import p357k7.KotlinClassHeader;
import p367l7.C6529c;
import p367l7.C6538l;
import p376m6.Tuples;
import p386n6.Collections5;
import p386n6.Sets2;
import p386n6.SetsJVM;
import p407p7.JvmMetadataVersion;
import p407p7.JvmNameResolver;
import p407p7.JvmProtoBufUtil;
import p417q7.Name2;
import p437s7.InvalidProtocolBufferException2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j7.j, reason: use source file name */
/* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedDescriptorResolver {

    /* JADX INFO: renamed from: b */
    public static final a f16360b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final Set<KotlinClassHeader.a> f16361c = SetsJVM.m22028c(KotlinClassHeader.a.CLASS);

    /* JADX INFO: renamed from: d */
    public static final Set<KotlinClassHeader.a> f16362d = Sets2.m22034i(KotlinClassHeader.a.FILE_FACADE, KotlinClassHeader.a.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e */
    public static final JvmMetadataVersion f16363e = new JvmMetadataVersion(1, 1, 2);

    /* JADX INFO: renamed from: f */
    public static final JvmMetadataVersion f16364f = new JvmMetadataVersion(1, 1, 11);

    /* JADX INFO: renamed from: g */
    public static final JvmMetadataVersion f16365g = new JvmMetadataVersion(1, 1, 13);

    /* JADX INFO: renamed from: a */
    public context f16366a;

    /* JADX INFO: renamed from: j7.j$a */
    /* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final JvmMetadataVersion m18974a() {
            return DeserializedDescriptorResolver.f16365g;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: j7.j$b */
    /* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
    public static final class b extends Lambda implements InterfaceC0107a<Collection<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public static final b f16367e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<Name2> invoke() {
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: b */
    public final MemberScope3 m18961b(PackageFragmentDescriptor descriptor, KotlinJvmBinaryClass kotlinClass) {
        Tuples<JvmNameResolver, C6538l> tuplesM23227m;
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(kotlinClass, "kotlinClass");
        String[] strArrM18970k = m18970k(kotlinClass, f16362d);
        if (strArrM18970k == null) {
            return null;
        }
        String[] strArrM19767g = kotlinClass.mo7375b().m19767g();
        try {
            if (strArrM19767g == null) {
                return null;
            }
            try {
                tuplesM23227m = JvmProtoBufUtil.m23227m(strArrM18970k, strArrM19767g);
            } catch (InvalidProtocolBufferException2 e9) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e9);
            }
        } catch (Throwable th) {
            if (m18966g() || kotlinClass.mo7375b().m19764d().m23214h(m18965f())) {
                throw th;
            }
            tuplesM23227m = null;
        }
        if (tuplesM23227m == null) {
            return null;
        }
        JvmNameResolver jvmNameResolverM21608a = tuplesM23227m.m21608a();
        C6538l c6538lM21609b = tuplesM23227m.m21609b();
        JvmPackagePartSource jvmPackagePartSource = new JvmPackagePartSource(kotlinClass, c6538lM21609b, jvmNameResolverM21608a, m18964e(kotlinClass), m18968i(kotlinClass), m18962c(kotlinClass));
        return new DeserializedPackageMemberScope(descriptor, c6538lM21609b, jvmNameResolverM21608a, kotlinClass.mo7375b().m19764d(), jvmPackagePartSource, m18963d(), "scope for " + jvmPackagePartSource + " in " + descriptor, b.f16367e);
    }

    /* JADX INFO: renamed from: c */
    public final DeserializedContainerSource m18962c(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (m18963d().m1288g().mo1305b()) {
            return DeserializedContainerSource.STABLE;
        }
        if (kotlinJvmBinaryClass.mo7375b().m19770j()) {
            return DeserializedContainerSource.FIR_UNSTABLE;
        }
        return kotlinJvmBinaryClass.mo7375b().m19771k() ? DeserializedContainerSource.IR_UNSTABLE : DeserializedContainerSource.STABLE;
    }

    /* JADX INFO: renamed from: d */
    public final context m18963d() {
        context contextVar = this.f16366a;
        if (contextVar != null) {
            return contextVar;
        }
        Intrinsics.m19876w("components");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> m18964e(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (m18966g() || kotlinJvmBinaryClass.mo7375b().m19764d().m23214h(m18965f())) {
            return null;
        }
        return new IncompatibleVersionErrorData<>(kotlinJvmBinaryClass.mo7375b().m19764d(), JvmMetadataVersion.f19513i, m18965f(), m18965f().m23217k(kotlinJvmBinaryClass.mo7375b().m19764d().m23216j()), kotlinJvmBinaryClass.getLocation(), kotlinJvmBinaryClass.mo7378j());
    }

    /* JADX INFO: renamed from: f */
    public final JvmMetadataVersion m18965f() {
        return deserializationHelpers.m6170a(m18963d().m1288g());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m18966g() {
        return m18963d().m1288g().mo1308e();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m18967h(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return !m18963d().m1288g().mo1306c() && kotlinJvmBinaryClass.mo7375b().m19769i() && Intrinsics.m19854a(kotlinJvmBinaryClass.mo7375b().m19764d(), f16364f);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m18968i(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return (m18963d().m1288g().mo1309f() && (kotlinJvmBinaryClass.mo7375b().m19769i() || Intrinsics.m19854a(kotlinJvmBinaryClass.mo7375b().m19764d(), f16363e))) || m18967h(kotlinJvmBinaryClass);
    }

    /* JADX INFO: renamed from: j */
    public final ClassData m18969j(KotlinJvmBinaryClass kotlinClass) {
        String[] strArrM19767g;
        Tuples<JvmNameResolver, C6529c> tuplesM23224i;
        Intrinsics.m19859f(kotlinClass, "kotlinClass");
        String[] strArrM18970k = m18970k(kotlinClass, f16361c);
        if (strArrM18970k == null || (strArrM19767g = kotlinClass.mo7375b().m19767g()) == null) {
            return null;
        }
        try {
            try {
                tuplesM23224i = JvmProtoBufUtil.m23224i(strArrM18970k, strArrM19767g);
            } catch (InvalidProtocolBufferException2 e9) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e9);
            }
        } catch (Throwable th) {
            if (m18966g() || kotlinClass.mo7375b().m19764d().m23214h(m18965f())) {
                throw th;
            }
            tuplesM23224i = null;
        }
        if (tuplesM23224i == null) {
            return null;
        }
        return new ClassData(tuplesM23224i.m21608a(), tuplesM23224i.m21609b(), kotlinClass.mo7375b().m19764d(), new KotlinJvmBinarySourceElement(kotlinClass, m18964e(kotlinClass), m18968i(kotlinClass), m18962c(kotlinClass)));
    }

    /* JADX INFO: renamed from: k */
    public final String[] m18970k(KotlinJvmBinaryClass kotlinJvmBinaryClass, Set<? extends KotlinClassHeader.a> set) {
        KotlinClassHeader kotlinClassHeaderMo7375b = kotlinJvmBinaryClass.mo7375b();
        String[] strArrM19761a = kotlinClassHeaderMo7375b.m19761a();
        if (strArrM19761a == null) {
            strArrM19761a = kotlinClassHeaderMo7375b.m19762b();
        }
        if (strArrM19761a == null || !set.contains(kotlinClassHeaderMo7375b.m19763c())) {
            return null;
        }
        return strArrM19761a;
    }

    /* JADX INFO: renamed from: l */
    public final ClassDescriptor m18971l(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.m19859f(kotlinClass, "kotlinClass");
        ClassData classDataM18969j = m18969j(kotlinClass);
        if (classDataM18969j == null) {
            return null;
        }
        return m18963d().m1287f().m1275d(kotlinClass.mo7378j(), classDataM18969j);
    }

    /* JADX INFO: renamed from: m */
    public final void m18972m(context contextVar) {
        Intrinsics.m19859f(contextVar, "<set-?>");
        this.f16366a = contextVar;
    }

    /* JADX INFO: renamed from: n */
    public final void m18973n(DeserializationComponentsForJava components) {
        Intrinsics.m19859f(components, "components");
        m18972m(components.m18953a());
    }
}
