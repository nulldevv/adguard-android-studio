package p128M7;

import p098J7.ModuleCapability;
import p098J7.PackageViewDescriptor;
import p368i8.FqName;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.A, reason: use source file name */
/* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PackageViewDescriptorFactory {

    /* JADX INFO: renamed from: a */
    public static final a f6819a = a.f6820a;

    /* JADX INFO: renamed from: M7.A$a */
    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f6820a = new a();

        /* JADX INFO: renamed from: b */
        public static final ModuleCapability<PackageViewDescriptorFactory> f6821b = new ModuleCapability<>("PackageViewDescriptorFactory");

        /* JADX INFO: renamed from: a */
        public final ModuleCapability<PackageViewDescriptorFactory> m7895a() {
            return f6821b;
        }
    }

    /* JADX INFO: renamed from: M7.A$b */
    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class b implements PackageViewDescriptorFactory {

        /* JADX INFO: renamed from: b */
        public static final b f6822b = new b();

        @Override // p128M7.PackageViewDescriptorFactory
        /* JADX INFO: renamed from: a */
        public PackageViewDescriptor mo7894a(ModuleDescriptorImpl3 module, FqName fqName, StorageManager storageManager) {
            Intrinsics3.m34267g(module, "module");
            Intrinsics3.m34267g(fqName, "fqName");
            Intrinsics3.m34267g(storageManager, "storageManager");
            return new LazyPackageViewDescriptorImpl(module, fqName, storageManager);
        }
    }

    /* JADX INFO: renamed from: a */
    PackageViewDescriptor mo7894a(ModuleDescriptorImpl3 moduleDescriptorImpl3, FqName fqName, StorageManager storageManager);
}
