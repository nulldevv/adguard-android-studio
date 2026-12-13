package p223Y6;

import p160R6.ClassDescriptor;
import p160R6.PackageFragmentDescriptor;
import p232Z6.LookupLocation2;
import p232Z6.LookupTracker;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y6.a, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils4 {
    /* JADX INFO: renamed from: a */
    public static final void m8298a(LookupTracker lookupTracker, LookupLocation2 from, ClassDescriptor scopeOwner, Name2 name) {
        Intrinsics.m19859f(lookupTracker, "<this>");
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(scopeOwner, "scopeOwner");
        Intrinsics.m19859f(name, "name");
        if (lookupTracker == LookupTracker.a.f6859a) {
            return;
        }
        from.getLocation();
    }

    /* JADX INFO: renamed from: b */
    public static final void m8299b(LookupTracker lookupTracker, LookupLocation2 from, PackageFragmentDescriptor scopeOwner, Name2 name) {
        Intrinsics.m19859f(lookupTracker, "<this>");
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(scopeOwner, "scopeOwner");
        Intrinsics.m19859f(name, "name");
        String strM23562b = scopeOwner.mo5767d().m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        String strM23597e = name.m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        m8300c(lookupTracker, from, strM23562b, strM23597e);
    }

    /* JADX INFO: renamed from: c */
    public static final void m8300c(LookupTracker lookupTracker, LookupLocation2 from, String packageFqName, String name) {
        Intrinsics.m19859f(lookupTracker, "<this>");
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(packageFqName, "packageFqName");
        Intrinsics.m19859f(name, "name");
        if (lookupTracker == LookupTracker.a.f6859a) {
            return;
        }
        from.getLocation();
    }
}
