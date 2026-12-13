package p284b8;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p098J7.InterfaceC1011c0;
import p139N8.Strings2;
import p313d8.C7968l;
import p335f8.NameResolver;
import p335f8.ProtoBufUtil;
import p346g8.JvmProtoBuf;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p368i8.Name2;
import p390k8.GeneratedMessageLite2;
import p467r8.JvmClassName;
import p522w8.IncompatibleVersionErrorData;
import p543y8.DeserializedContainerSource;
import p543y8.DeserializedContainerSource2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.n, reason: use source file name */
/* JADX INFO: compiled from: JvmPackagePartSource.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmPackagePartSource implements DeserializedContainerSource2 {

    /* JADX INFO: renamed from: b */
    public final JvmClassName f14406b;

    /* JADX INFO: renamed from: c */
    public final JvmClassName f14407c;

    /* JADX INFO: renamed from: d */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> f14408d;

    /* JADX INFO: renamed from: e */
    public final boolean f14409e;

    /* JADX INFO: renamed from: f */
    public final DeserializedContainerSource f14410f;

    /* JADX INFO: renamed from: g */
    public final KotlinJvmBinaryClass f14411g;

    /* JADX INFO: renamed from: h */
    public final String f14412h;

    public JvmPackagePartSource(JvmClassName className, JvmClassName jvmClassName, C7968l packageProto, NameResolver nameResolver, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z9, DeserializedContainerSource abiStability, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        String string;
        Intrinsics3.m34267g(className, "className");
        Intrinsics3.m34267g(packageProto, "packageProto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(abiStability, "abiStability");
        this.f14406b = className;
        this.f14407c = jvmClassName;
        this.f14408d = incompatibleVersionErrorData;
        this.f14409e = z9;
        this.f14410f = abiStability;
        this.f14411g = kotlinJvmBinaryClass;
        GeneratedMessageLite2.f<C7968l, Integer> packageModuleName = JvmProtoBuf.f32444m;
        Intrinsics3.m34266f(packageModuleName, "packageModuleName");
        Integer num = (Integer) ProtoBufUtil.m28685a(packageProto, packageModuleName);
        this.f14412h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // p098J7.SourceElement
    /* JADX INFO: renamed from: a */
    public InterfaceC1011c0 mo6905a() {
        InterfaceC1011c0 NO_SOURCE_FILE = InterfaceC1011c0.f5864a;
        Intrinsics3.m34266f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // p543y8.DeserializedContainerSource2
    /* JADX INFO: renamed from: c */
    public String mo15818c() {
        return "Class '" + m15819d().m29854b().m29865b() + CoreConstants.SINGLE_QUOTE_CHAR;
    }

    /* JADX INFO: renamed from: d */
    public final ClassId m15819d() {
        return new ClassId(m15820e().m37801g(), m15823h());
    }

    /* JADX INFO: renamed from: e */
    public JvmClassName m15820e() {
        return this.f14406b;
    }

    /* JADX INFO: renamed from: f */
    public JvmClassName m15821f() {
        return this.f14407c;
    }

    /* JADX INFO: renamed from: g */
    public final KotlinJvmBinaryClass m15822g() {
        return this.f14411g;
    }

    /* JADX INFO: renamed from: h */
    public final Name2 m15823h() {
        String strM37800f = m15820e().m37800f();
        Intrinsics3.m34266f(strM37800f, "getInternalName(...)");
        Name2 name2M29897j = Name2.m29897j(Strings2.m9027T0(strM37800f, JsonPointer.SEPARATOR, null, 2, null));
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        return name2M29897j;
    }

    public String toString() {
        return JvmPackagePartSource.class.getSimpleName() + ": " + m15820e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmPackagePartSource(KotlinJvmBinaryClass kotlinClass, C7968l packageProto, NameResolver nameResolver, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z9, DeserializedContainerSource abiStability) {
        Intrinsics3.m34267g(kotlinClass, "kotlinClass");
        Intrinsics3.m34267g(packageProto, "packageProto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(abiStability, "abiStability");
        JvmClassName jvmClassNameM37796b = JvmClassName.m37796b(kotlinClass.mo9309j());
        Intrinsics3.m34266f(jvmClassNameM37796b, "byClassId(...)");
        String strM16395e = kotlinClass.mo9306b().m16395e();
        JvmClassName jvmClassNameM37798d = null;
        if (strM16395e != null && strM16395e.length() > 0) {
            jvmClassNameM37798d = JvmClassName.m37798d(strM16395e);
        }
        this(jvmClassNameM37796b, jvmClassNameM37798d, packageProto, nameResolver, incompatibleVersionErrorData, z9, abiStability, kotlinClass);
    }
}
