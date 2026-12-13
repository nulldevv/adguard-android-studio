package p109K8;

import p335f8.BinaryVersion;
import p357h8.JvmMetadataVersion;
import p522w8.DeserializationConfiguration;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K8.c, reason: use source file name */
/* JADX INFO: compiled from: deserializationHelpers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class deserializationHelpers {
    /* JADX INFO: renamed from: a */
    public static final JvmMetadataVersion m7244a(DeserializationConfiguration deserializationConfiguration) {
        Intrinsics3.m34267g(deserializationConfiguration, "<this>");
        BinaryVersion binaryVersionMo39671d = deserializationConfiguration.mo39671d();
        JvmMetadataVersion jvmMetadataVersion = binaryVersionMo39671d instanceof JvmMetadataVersion ? (JvmMetadataVersion) binaryVersionMo39671d : null;
        return jvmMetadataVersion == null ? JvmMetadataVersion.f32842i : jvmMetadataVersion;
    }
}
