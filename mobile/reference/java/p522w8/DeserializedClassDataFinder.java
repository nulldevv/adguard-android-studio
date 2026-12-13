package p522w8;

import p098J7.PackageFragmentDescriptor;
import p098J7.PackageFragmentProvider;
import p098J7.PackageFragmentProvider2;
import p368i8.ClassId;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.n, reason: use source file name */
/* JADX INFO: compiled from: DeserializedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    public final PackageFragmentProvider f41631a;

    public DeserializedClassDataFinder(PackageFragmentProvider packageFragmentProvider) {
        Intrinsics3.m34267g(packageFragmentProvider, "packageFragmentProvider");
        this.f41631a = packageFragmentProvider;
    }

    @Override // p522w8.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo15816a(ClassId classId) {
        ClassData classDataMo15816a;
        Intrinsics3.m34267g(classId, "classId");
        PackageFragmentProvider packageFragmentProvider = this.f41631a;
        FqName fqNameM29858h = classId.m29858h();
        Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
        for (PackageFragmentDescriptor packageFragmentDescriptor : PackageFragmentProvider2.m6888c(packageFragmentProvider, fqNameM29858h)) {
            if ((packageFragmentDescriptor instanceof DeserializedPackageFragment) && (classDataMo15816a = ((DeserializedPackageFragment) packageFragmentDescriptor).mo39686G0().mo15816a(classId)) != null) {
                return classDataMo15816a;
            }
        }
        return null;
    }
}
