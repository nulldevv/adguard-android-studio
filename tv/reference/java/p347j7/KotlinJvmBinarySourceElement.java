package p347j7;

import ch.qos.logback.core.CoreConstants;
import p044E7.IncompatibleVersionErrorData;
import p062G7.DeserializedContainerSource;
import p062G7.DeserializedContainerSource2;
import p160R6.InterfaceC1318c0;
import p407p7.JvmMetadataVersion;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.v, reason: use source file name */
/* JADX INFO: compiled from: KotlinJvmBinarySourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinJvmBinarySourceElement implements DeserializedContainerSource2 {

    /* JADX INFO: renamed from: b */
    public final KotlinJvmBinaryClass f16396b;

    /* JADX INFO: renamed from: c */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> f16397c;

    /* JADX INFO: renamed from: d */
    public final boolean f16398d;

    /* JADX INFO: renamed from: e */
    public final DeserializedContainerSource f16399e;

    public KotlinJvmBinarySourceElement(KotlinJvmBinaryClass binaryClass, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z9, DeserializedContainerSource abiStability) {
        Intrinsics.m19859f(binaryClass, "binaryClass");
        Intrinsics.m19859f(abiStability, "abiStability");
        this.f16396b = binaryClass;
        this.f16397c = incompatibleVersionErrorData;
        this.f16398d = z9;
        this.f16399e = abiStability;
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
        return "Class '" + this.f16396b.mo7378j().m23551b().m23562b() + CoreConstants.SINGLE_QUOTE_CHAR;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinJvmBinaryClass m19017d() {
        return this.f16396b;
    }

    public String toString() {
        return KotlinJvmBinarySourceElement.class.getSimpleName() + ": " + this.f16396b;
    }
}
