package p187U6;

import p071H7.StorageManager;
import p160R6.ModuleCapability;
import p160R6.PackageViewDescriptor;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.A, reason: use source file name */
/* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PackageViewDescriptorFactory {

    /* JADX INFO: renamed from: a */
    public static final a f5622a = a.f5623a;

    /* JADX INFO: renamed from: U6.A$a */
    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f5623a = new a();

        /* JADX INFO: renamed from: b */
        public static final ModuleCapability<PackageViewDescriptorFactory> f5624b = new ModuleCapability<>("PackageViewDescriptorFactory");

        /* JADX INFO: renamed from: a */
        public final ModuleCapability<PackageViewDescriptorFactory> m6594a() {
            return f5624b;
        }
    }

    /* JADX INFO: renamed from: U6.A$b */
    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class b implements PackageViewDescriptorFactory {

        /* JADX INFO: renamed from: b */
        public static final b f5625b = new b();

        @Override // p187U6.PackageViewDescriptorFactory
        /* JADX INFO: renamed from: a */
        public PackageViewDescriptor mo6593a(ModuleDescriptorImpl3 module, FqName fqName, StorageManager storageManager) {
            Intrinsics.m19859f(module, "module");
            Intrinsics.m19859f(fqName, "fqName");
            Intrinsics.m19859f(storageManager, "storageManager");
            return new LazyPackageViewDescriptorImpl(module, fqName, storageManager);
        }
    }

    /* JADX INFO: renamed from: a */
    PackageViewDescriptor mo6593a(ModuleDescriptorImpl3 moduleDescriptorImpl3, FqName fqName, StorageManager storageManager);
}
