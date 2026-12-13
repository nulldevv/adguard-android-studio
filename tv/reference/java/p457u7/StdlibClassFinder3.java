package p457u7;

import p160R6.ModuleCapability;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.s, reason: use source file name */
/* JADX INFO: compiled from: StdlibClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StdlibClassFinder3 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<StdlibClassFinder2> f21048a = new ModuleCapability<>("StdlibClassFinder");

    /* JADX INFO: renamed from: a */
    public static final StdlibClassFinder2 m25404a(ModuleDescriptor moduleDescriptor) {
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        StdlibClassFinder2 stdlibClassFinder2 = (StdlibClassFinder2) moduleDescriptor.mo3428w(f21048a);
        return stdlibClassFinder2 == null ? StdlibClassFinder.f21010a : stdlibClassFinder2;
    }
}
