package p098J7;

import p323e7.Unit;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.B, reason: use source file name */
/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InvalidModuleException2 {

    /* JADX INFO: renamed from: a */
    public static final ModuleCapability<InvalidModuleException3> f5830a = new ModuleCapability<>("InvalidModuleNotifier");

    /* JADX INFO: renamed from: a */
    public static final void m6860a(ModuleDescriptor moduleDescriptor) {
        Unit unit;
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        InvalidModuleException3 invalidModuleException3 = (InvalidModuleException3) moduleDescriptor.mo1424A(f5830a);
        if (invalidModuleException3 != null) {
            invalidModuleException3.m6861a(moduleDescriptor);
            unit = Unit.f31232a;
        } else {
            unit = null;
        }
        if (unit != null) {
            return;
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + moduleDescriptor);
    }
}
