package p507z7;

import p017B7.MemberScope3;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p232Z6.LookupLocation3;
import p256b7.JavaResolverCache;
import p287d7.LazyJavaPackageFragmentProvider;
import p297e7.LazyJavaPackageFragment;
import p327h7.EnumC5523D;
import p327h7.InterfaceC5530g;
import p386n6._Collections;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z7.c, reason: use source file name */
/* JADX INFO: compiled from: JavaDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaDescriptorResolver {

    /* JADX INFO: renamed from: a */
    public final LazyJavaPackageFragmentProvider f21994a;

    /* JADX INFO: renamed from: b */
    public final JavaResolverCache f21995b;

    public JavaDescriptorResolver(LazyJavaPackageFragmentProvider packageFragmentProvider, JavaResolverCache javaResolverCache) {
        Intrinsics.m19859f(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.m19859f(javaResolverCache, "javaResolverCache");
        this.f21994a = packageFragmentProvider;
        this.f21995b = javaResolverCache;
    }

    /* JADX INFO: renamed from: a */
    public final LazyJavaPackageFragmentProvider m26398a() {
        return this.f21994a;
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m26399b(InterfaceC5530g javaClass) {
        Intrinsics.m19859f(javaClass, "javaClass");
        FqName fqNameMo7758d = javaClass.mo7758d();
        if (fqNameMo7758d != null && javaClass.mo7745I() == EnumC5523D.SOURCE) {
            return this.f21995b.mo10055d(fqNameMo7758d);
        }
        InterfaceC5530g interfaceC5530gMo7761m = javaClass.mo7761m();
        if (interfaceC5530gMo7761m != null) {
            ClassDescriptor classDescriptorM26399b = m26399b(interfaceC5530gMo7761m);
            MemberScope3 memberScope3Mo5799w0 = classDescriptorM26399b != null ? classDescriptorM26399b.mo5799w0() : null;
            ClassifierDescriptor classifierDescriptorMo386e = memberScope3Mo5799w0 != null ? memberScope3Mo5799w0.mo386e(javaClass.getName(), LookupLocation3.FROM_JAVA_LOADER) : null;
            if (classifierDescriptorMo386e instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo386e;
            }
            return null;
        }
        if (fqNameMo7758d == null) {
            return null;
        }
        LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider = this.f21994a;
        FqName fqNameM23565e = fqNameMo7758d.m23565e();
        Intrinsics.m19858e(fqNameM23565e, "parent(...)");
        LazyJavaPackageFragment lazyJavaPackageFragment = (LazyJavaPackageFragment) _Collections.m21925o0(lazyJavaPackageFragmentProvider.mo1236b(fqNameM23565e));
        if (lazyJavaPackageFragment != null) {
            return lazyJavaPackageFragment.m14657J0(javaClass);
        }
        return null;
    }
}
