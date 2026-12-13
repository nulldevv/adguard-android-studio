package p412m8;

import p098J7.ModuleCapability;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.s, reason: use source file name */
/* JADX INFO: compiled from: StdlibClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StdlibClassFinder3 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<StdlibClassFinder2> f37474a = new ModuleCapability<>("StdlibClassFinder");

    /* JADX INFO: renamed from: a */
    public static final StdlibClassFinder2 m35277a(ModuleDescriptor moduleDescriptor) {
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        StdlibClassFinder2 stdlibClassFinder2 = (StdlibClassFinder2) moduleDescriptor.mo1424A(f37474a);
        return stdlibClassFinder2 == null ? StdlibClassFinder.f37436a : stdlibClassFinder2;
    }
}
