package p284b8;

import ch.qos.logback.core.CoreConstants;
import p098J7.InterfaceC1011c0;
import p357h8.JvmMetadataVersion;
import p522w8.IncompatibleVersionErrorData;
import p543y8.DeserializedContainerSource;
import p543y8.DeserializedContainerSource2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.v, reason: use source file name */
/* JADX INFO: compiled from: KotlinJvmBinarySourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinJvmBinarySourceElement implements DeserializedContainerSource2 {

    /* JADX INFO: renamed from: b */
    public final KotlinJvmBinaryClass f14431b;

    /* JADX INFO: renamed from: c */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> f14432c;

    /* JADX INFO: renamed from: d */
    public final boolean f14433d;

    /* JADX INFO: renamed from: e */
    public final DeserializedContainerSource f14434e;

    public KotlinJvmBinarySourceElement(KotlinJvmBinaryClass binaryClass, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z9, DeserializedContainerSource abiStability) {
        Intrinsics3.m34267g(binaryClass, "binaryClass");
        Intrinsics3.m34267g(abiStability, "abiStability");
        this.f14431b = binaryClass;
        this.f14432c = incompatibleVersionErrorData;
        this.f14433d = z9;
        this.f14434e = abiStability;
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
        return "Class '" + this.f14431b.mo9309j().m29854b().m29865b() + CoreConstants.SINGLE_QUOTE_CHAR;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinJvmBinaryClass m15860d() {
        return this.f14431b;
    }

    public String toString() {
        return KotlinJvmBinarySourceElement.class.getSimpleName() + ": " + this.f14431b;
    }
}
