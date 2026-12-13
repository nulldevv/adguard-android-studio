package p170S7;

import p044E7.DeserializationConfiguration;
import p387n7.BinaryVersion;
import p407p7.JvmMetadataVersion;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S7.c, reason: use source file name */
/* JADX INFO: compiled from: deserializationHelpers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class deserializationHelpers {
    /* JADX INFO: renamed from: a */
    public static final JvmMetadataVersion m6170a(DeserializationConfiguration deserializationConfiguration) {
        Intrinsics.m19859f(deserializationConfiguration, "<this>");
        BinaryVersion binaryVersionMo1307d = deserializationConfiguration.mo1307d();
        JvmMetadataVersion jvmMetadataVersion = binaryVersionMo1307d instanceof JvmMetadataVersion ? (JvmMetadataVersion) binaryVersionMo1307d : null;
        return jvmMetadataVersion == null ? JvmMetadataVersion.f19513i : jvmMetadataVersion;
    }
}
