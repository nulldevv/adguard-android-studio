package p324e8;

import java.io.IOException;
import java.io.InputStream;
import p313d8.C7969m;
import p323e7.Tuples;
import p323e7.Tuples3;
import p390k8.ExtensionRegistryLite2;
import p455q7.Closeable;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e8.c, reason: use source file name */
/* JADX INFO: compiled from: readPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class readPackageFragment {
    /* JADX INFO: renamed from: a */
    public static final Tuples<C7969m, BuiltInsBinaryVersion> m27738a(InputStream inputStream) throws IOException {
        C7969m c7969mM27001W;
        Intrinsics3.m34267g(inputStream, "<this>");
        try {
            BuiltInsBinaryVersion builtInsBinaryVersionM27736a = BuiltInsBinaryVersion.f31274g.m27736a(inputStream);
            if (builtInsBinaryVersionM27736a.m27735h()) {
                ExtensionRegistryLite2 extensionRegistryLite2M34026d = ExtensionRegistryLite2.m34026d();
                BuiltInsProtoBuf.m27737a(extensionRegistryLite2M34026d);
                c7969mM27001W = C7969m.m27001W(inputStream, extensionRegistryLite2M34026d);
            } else {
                c7969mM27001W = null;
            }
            Tuples<C7969m, BuiltInsBinaryVersion> tuplesM27680a = Tuples3.m27680a(c7969mM27001W, builtInsBinaryVersionM27736a);
            Closeable.m37581a(inputStream, null);
            return tuplesM27680a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(inputStream, th);
                throw th2;
            }
        }
    }
}
