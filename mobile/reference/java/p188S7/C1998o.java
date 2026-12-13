package p188S7;

import p258Z7.InterfaceC2695u;
import p368i8.FqName;

/* JADX INFO: renamed from: S7.o */
/* JADX INFO: loaded from: classes3.dex */
public /* synthetic */ class C1998o {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC2695u m10982a(JavaClassFinder javaClassFinder, FqName fqName, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
        }
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return javaClassFinder.mo9303c(fqName, z9);
    }
}
