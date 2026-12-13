package p457u7;

import p160R6.ModuleCapability;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.p, reason: use source file name */
/* JADX INFO: compiled from: ResolutionAnchorProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ResolutionAnchorProvider2 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<ResolutionAnchorProvider> f21047a = new ModuleCapability<>("ResolutionAnchorProvider");

    /* JADX INFO: renamed from: a */
    public static final ModuleDescriptor m25403a(ModuleDescriptor moduleDescriptor) {
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        ResolutionAnchorProvider resolutionAnchorProvider = (ResolutionAnchorProvider) moduleDescriptor.mo3428w(f21047a);
        if (resolutionAnchorProvider != null) {
            return resolutionAnchorProvider.m25402a(moduleDescriptor);
        }
        return null;
    }
}
