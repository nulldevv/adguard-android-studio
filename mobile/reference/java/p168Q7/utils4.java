package p168Q7;

import p098J7.ClassDescriptor;
import p098J7.PackageFragmentDescriptor;
import p178R7.LookupLocation2;
import p178R7.LookupTracker;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q7.a, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils4 {
    /* JADX INFO: renamed from: a */
    public static final void m10248a(LookupTracker lookupTracker, LookupLocation2 from, ClassDescriptor scopeOwner, Name2 name) {
        Intrinsics3.m34267g(lookupTracker, "<this>");
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(scopeOwner, "scopeOwner");
        Intrinsics3.m34267g(name, "name");
        if (lookupTracker == LookupTracker.a.f8892a) {
            return;
        }
        from.getLocation();
    }

    /* JADX INFO: renamed from: b */
    public static final void m10249b(LookupTracker lookupTracker, LookupLocation2 from, PackageFragmentDescriptor scopeOwner, Name2 name) {
        Intrinsics3.m34267g(lookupTracker, "<this>");
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(scopeOwner, "scopeOwner");
        Intrinsics3.m34267g(name, "name");
        String strM29865b = scopeOwner.mo6879d().m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        String strM29900d = name.m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        m10250c(lookupTracker, from, strM29865b, strM29900d);
    }

    /* JADX INFO: renamed from: c */
    public static final void m10250c(LookupTracker lookupTracker, LookupLocation2 from, String packageFqName, String name) {
        Intrinsics3.m34267g(lookupTracker, "<this>");
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        Intrinsics3.m34267g(name, "name");
        if (lookupTracker == LookupTracker.a.f8892a) {
            return;
        }
        from.getLocation();
    }
}
