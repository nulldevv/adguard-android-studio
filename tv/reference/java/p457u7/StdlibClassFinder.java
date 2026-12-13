package p457u7;

import p160R6.ClassDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.findClassInModule;
import p417q7.StandardClassIds;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.b, reason: use source file name */
/* JADX INFO: compiled from: StdlibClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StdlibClassFinder implements StdlibClassFinder2 {

    /* JADX INFO: renamed from: a */
    public static final StdlibClassFinder f21010a = new StdlibClassFinder();

    @Override // p457u7.StdlibClassFinder2
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo25259a(ModuleDescriptor moduleDescriptor) {
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        return findClassInModule.m5866a(moduleDescriptor, StandardClassIds.f19963a.m23613i());
    }
}
