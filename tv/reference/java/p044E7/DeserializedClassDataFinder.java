package p044E7;

import p160R6.PackageFragmentDescriptor;
import p160R6.PackageFragmentProvider;
import p160R6.PackageFragmentProvider2;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.n, reason: use source file name */
/* JADX INFO: compiled from: DeserializedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    public final PackageFragmentProvider f1089a;

    public DeserializedClassDataFinder(PackageFragmentProvider packageFragmentProvider) {
        Intrinsics.m19859f(packageFragmentProvider, "packageFragmentProvider");
        this.f1089a = packageFragmentProvider;
    }

    @Override // p044E7.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo1270a(ClassId classId) {
        ClassData classDataMo1270a;
        Intrinsics.m19859f(classId, "classId");
        PackageFragmentProvider packageFragmentProvider = this.f1089a;
        FqName fqNameM23555h = classId.m23555h();
        Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
        for (PackageFragmentDescriptor packageFragmentDescriptor : PackageFragmentProvider2.m5772c(packageFragmentProvider, fqNameM23555h)) {
            if ((packageFragmentDescriptor instanceof DeserializedPackageFragment) && (classDataMo1270a = ((DeserializedPackageFragment) packageFragmentDescriptor).mo1322G0().mo1270a(classId)) != null) {
                return classDataMo1270a;
            }
        }
        return null;
    }
}
