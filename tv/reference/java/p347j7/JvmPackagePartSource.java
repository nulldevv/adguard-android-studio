package p347j7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p044E7.IncompatibleVersionErrorData;
import p062G7.DeserializedContainerSource;
import p062G7.DeserializedContainerSource2;
import p160R6.InterfaceC1318c0;
import p197V7.Strings2;
import p367l7.C6538l;
import p387n7.NameResolver;
import p387n7.ProtoBufUtil;
import p397o7.JvmProtoBuf;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p417q7.Name2;
import p437s7.GeneratedMessageLite2;
import p507z7.JvmClassName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.n, reason: use source file name */
/* JADX INFO: compiled from: JvmPackagePartSource.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmPackagePartSource implements DeserializedContainerSource2 {

    /* JADX INFO: renamed from: b */
    public final JvmClassName f16371b;

    /* JADX INFO: renamed from: c */
    public final JvmClassName f16372c;

    /* JADX INFO: renamed from: d */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> f16373d;

    /* JADX INFO: renamed from: e */
    public final boolean f16374e;

    /* JADX INFO: renamed from: f */
    public final DeserializedContainerSource f16375f;

    /* JADX INFO: renamed from: g */
    public final KotlinJvmBinaryClass f16376g;

    /* JADX INFO: renamed from: h */
    public final String f16377h;

    public JvmPackagePartSource(JvmClassName className, JvmClassName jvmClassName, C6538l packageProto, NameResolver nameResolver, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z9, DeserializedContainerSource abiStability, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        String string;
        Intrinsics.m19859f(className, "className");
        Intrinsics.m19859f(packageProto, "packageProto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(abiStability, "abiStability");
        this.f16371b = className;
        this.f16372c = jvmClassName;
        this.f16373d = incompatibleVersionErrorData;
        this.f16374e = z9;
        this.f16375f = abiStability;
        this.f16376g = kotlinJvmBinaryClass;
        GeneratedMessageLite2.f<C6538l, Integer> packageModuleName = JvmProtoBuf.f19186m;
        Intrinsics.m19858e(packageModuleName, "packageModuleName");
        Integer num = (Integer) ProtoBufUtil.m22386a(packageProto, packageModuleName);
        this.f16377h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // p160R6.SourceElement
    /* JADX INFO: renamed from: a */
    public InterfaceC1318c0 mo5789a() {
        InterfaceC1318c0 NO_SOURCE_FILE = InterfaceC1318c0.f5101a;
        Intrinsics.m19858e(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // p062G7.DeserializedContainerSource2
    /* JADX INFO: renamed from: c */
    public String mo1857c() {
        return "Class '" + m18976d().m23551b().m23562b() + CoreConstants.SINGLE_QUOTE_CHAR;
    }

    /* JADX INFO: renamed from: d */
    public final ClassId m18976d() {
        return new ClassId(m18977e().m26406g(), m18980h());
    }

    /* JADX INFO: renamed from: e */
    public JvmClassName m18977e() {
        return this.f16371b;
    }

    /* JADX INFO: renamed from: f */
    public JvmClassName m18978f() {
        return this.f16372c;
    }

    /* JADX INFO: renamed from: g */
    public final KotlinJvmBinaryClass m18979g() {
        return this.f16376g;
    }

    /* JADX INFO: renamed from: h */
    public final Name2 m18980h() {
        String strM26405f = m18977e().m26405f();
        Intrinsics.m19858e(strM26405f, "getInternalName(...)");
        Name2 name2M23594j = Name2.m23594j(Strings2.m7173T0(strM26405f, JsonPointer.SEPARATOR, null, 2, null));
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        return name2M23594j;
    }

    public String toString() {
        return JvmPackagePartSource.class.getSimpleName() + ": " + m18977e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmPackagePartSource(KotlinJvmBinaryClass kotlinClass, C6538l packageProto, NameResolver nameResolver, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z9, DeserializedContainerSource abiStability) {
        Intrinsics.m19859f(kotlinClass, "kotlinClass");
        Intrinsics.m19859f(packageProto, "packageProto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(abiStability, "abiStability");
        JvmClassName jvmClassNameM26401b = JvmClassName.m26401b(kotlinClass.mo7378j());
        Intrinsics.m19858e(jvmClassNameM26401b, "byClassId(...)");
        String strM19765e = kotlinClass.mo7375b().m19765e();
        JvmClassName jvmClassNameM26403d = null;
        if (strM19765e != null && strM19765e.length() > 0) {
            jvmClassNameM26403d = JvmClassName.m26403d(strM19765e);
        }
        this(jvmClassNameM26401b, jvmClassNameM26403d, packageProto, nameResolver, incompatibleVersionErrorData, z9, abiStability, kotlinClass);
    }
}
