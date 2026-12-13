package p412m8;

import p098J7.ModuleCapability;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.p, reason: use source file name */
/* JADX INFO: compiled from: ResolutionAnchorProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ResolutionAnchorProvider2 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<ResolutionAnchorProvider> f37473a = new ModuleCapability<>("ResolutionAnchorProvider");

    /* JADX INFO: renamed from: a */
    public static final ModuleDescriptor m35276a(ModuleDescriptor moduleDescriptor) {
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        ResolutionAnchorProvider resolutionAnchorProvider = (ResolutionAnchorProvider) moduleDescriptor.mo1424A(f37473a);
        if (resolutionAnchorProvider != null) {
            return resolutionAnchorProvider.m35275a(moduleDescriptor);
        }
        return null;
    }
}
