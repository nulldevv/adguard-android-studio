package p160R6;

import p376m6.Unit;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.B, reason: use source file name */
/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InvalidModuleException2 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<InvalidModuleException3> f5067a = new ModuleCapability<>("InvalidModuleNotifier");

    /* JADX INFO: renamed from: a */
    public static final void m5748a(ModuleDescriptor moduleDescriptor) {
        Unit unit;
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        InvalidModuleException3 invalidModuleException3 = (InvalidModuleException3) moduleDescriptor.mo3428w(f5067a);
        if (invalidModuleException3 != null) {
            invalidModuleException3.m5749a(moduleDescriptor);
            unit = Unit.f18551a;
        } else {
            unit = null;
        }
        if (unit != null) {
            return;
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + moduleDescriptor);
    }
}
