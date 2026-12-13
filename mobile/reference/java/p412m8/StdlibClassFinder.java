package p412m8;

import p098J7.ClassDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.findClassInModule;
import p368i8.StandardClassIds;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.b, reason: use source file name */
/* JADX INFO: compiled from: StdlibClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StdlibClassFinder implements StdlibClassFinder2 {

    /* JADX INFO: renamed from: a */
    public static final StdlibClassFinder f37436a = new StdlibClassFinder();

    @Override // p412m8.StdlibClassFinder2
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo35132a(ModuleDescriptor moduleDescriptor) {
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        return findClassInModule.m6987a(moduleDescriptor, StandardClassIds.f33825a.m29916i());
    }
}
