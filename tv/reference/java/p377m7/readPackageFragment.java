package p377m7;

import java.io.IOException;
import java.io.InputStream;
import p367l7.C6539m;
import p376m6.Tuples;
import p376m6.Tuples3;
import p437s7.ExtensionRegistryLite2;
import p496y6.Closeable;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m7.c, reason: use source file name */
/* JADX INFO: compiled from: readPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class readPackageFragment {
    /* JADX INFO: renamed from: a */
    public static final Tuples<C6539m, BuiltInsBinaryVersion> m21682a(InputStream inputStream) throws IOException {
        C6539m c6539mM20614X;
        Intrinsics.m19859f(inputStream, "<this>");
        try {
            BuiltInsBinaryVersion builtInsBinaryVersionM21680a = BuiltInsBinaryVersion.f18593g.m21680a(inputStream);
            if (builtInsBinaryVersionM21680a.m21679h()) {
                ExtensionRegistryLite2 extensionRegistryLite2M24086d = ExtensionRegistryLite2.m24086d();
                BuiltInsProtoBuf.m21681a(extensionRegistryLite2M24086d);
                c6539mM20614X = C6539m.m20614X(inputStream, extensionRegistryLite2M24086d);
            } else {
                c6539mM20614X = null;
            }
            Tuples<C6539m, BuiltInsBinaryVersion> tuplesM21624a = Tuples3.m21624a(c6539mM20614X, builtInsBinaryVersionM21680a);
            Closeable.m26207a(inputStream, null);
            return tuplesM21624a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(inputStream, th);
                throw th2;
            }
        }
    }
}
