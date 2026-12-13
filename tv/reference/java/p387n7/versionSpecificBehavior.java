package p387n7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n7.i, reason: use source file name */
/* JADX INFO: compiled from: versionSpecificBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class versionSpecificBehavior {
    /* JADX INFO: renamed from: a */
    public static final boolean m22412a(BinaryVersion version) {
        Intrinsics.m19859f(version, "version");
        return (version.m22363a() == 1 && version.m22364b() >= 4) || version.m22363a() > 1;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m22413b(BinaryVersion version) {
        Intrinsics.m19859f(version, "version");
        return m22412a(version);
    }
}
