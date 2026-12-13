package p284b8;

import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p357h8.JvmMetadataVersion;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.f, reason: use source file name */
/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BinaryClassAnnotationAndConstantLoaderImpl2 {
    /* JADX INFO: renamed from: a */
    public static final BinaryClassAnnotationAndConstantLoaderImpl m15787a(ModuleDescriptor module, NotFoundClasses notFoundClasses, StorageManager storageManager, KotlinClassFinder kotlinClassFinder, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics3.m34267g(jvmMetadataVersion, "jvmMetadataVersion");
        BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = new BinaryClassAnnotationAndConstantLoaderImpl(module, notFoundClasses, storageManager, kotlinClassFinder);
        binaryClassAnnotationAndConstantLoaderImpl.m15771N(jvmMetadataVersion);
        return binaryClassAnnotationAndConstantLoaderImpl;
    }
}
