package p335f8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f8.i, reason: use source file name */
/* JADX INFO: compiled from: versionSpecificBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class versionSpecificBehavior {
    /* JADX INFO: renamed from: a */
    public static final boolean m28711a(BinaryVersion version) {
        Intrinsics3.m34267g(version, "version");
        return (version.m28662a() == 1 && version.m28663b() >= 4) || version.m28662a() > 1;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m28712b(BinaryVersion version) {
        Intrinsics3.m34267g(version, "version");
        return m28711a(version);
    }
}
