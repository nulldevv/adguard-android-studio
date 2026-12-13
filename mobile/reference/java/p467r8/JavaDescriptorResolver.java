package p467r8;

import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p178R7.LookupLocation3;
import p198T7.JavaResolverCache;
import p218V7.LazyJavaPackageFragmentProvider;
import p228W7.LazyJavaPackageFragment;
import p258Z7.EnumC2674D;
import p258Z7.InterfaceC2681g;
import p334f7._Collections;
import p368i8.FqName;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r8.c, reason: use source file name */
/* JADX INFO: compiled from: JavaDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaDescriptorResolver {

    /* JADX INFO: renamed from: a */
    public final LazyJavaPackageFragmentProvider f39584a;

    /* JADX INFO: renamed from: b */
    public final JavaResolverCache f39585b;

    public JavaDescriptorResolver(LazyJavaPackageFragmentProvider packageFragmentProvider, JavaResolverCache javaResolverCache) {
        Intrinsics3.m34267g(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics3.m34267g(javaResolverCache, "javaResolverCache");
        this.f39584a = packageFragmentProvider;
        this.f39585b = javaResolverCache;
    }

    /* JADX INFO: renamed from: a */
    public final LazyJavaPackageFragmentProvider m37793a() {
        return this.f39584a;
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m37794b(InterfaceC2681g javaClass) {
        Intrinsics3.m34267g(javaClass, "javaClass");
        FqName fqNameMo9769d = javaClass.mo9769d();
        if (fqNameMo9769d != null && javaClass.mo9756I() == EnumC2674D.SOURCE) {
            return this.f39585b.mo11654b(fqNameMo9769d);
        }
        InterfaceC2681g interfaceC2681gMo9772m = javaClass.mo9772m();
        if (interfaceC2681gMo9772m != null) {
            ClassDescriptor classDescriptorM37794b = m37794b(interfaceC2681gMo9772m);
            MemberScope3 memberScope3Mo6915s0 = classDescriptorM37794b != null ? classDescriptorM37794b.mo6915s0() : null;
            ClassifierDescriptor classifierDescriptorMo1456e = memberScope3Mo6915s0 != null ? memberScope3Mo6915s0.mo1456e(javaClass.getName(), LookupLocation3.FROM_JAVA_LOADER) : null;
            if (classifierDescriptorMo1456e instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo1456e;
            }
            return null;
        }
        if (fqNameMo9769d == null) {
            return null;
        }
        LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider = this.f39584a;
        FqName fqNameM29868e = fqNameMo9769d.m29868e();
        Intrinsics3.m34266f(fqNameM29868e, "parent(...)");
        LazyJavaPackageFragment lazyJavaPackageFragment = (LazyJavaPackageFragment) _Collections.m28216n0(lazyJavaPackageFragmentProvider.mo6880a(fqNameM29868e));
        if (lazyJavaPackageFragment != null) {
            return lazyJavaPackageFragment.m13249J0(javaClass);
        }
        return null;
    }
}
