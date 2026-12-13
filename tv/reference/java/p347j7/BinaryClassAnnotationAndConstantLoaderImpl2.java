package p347j7;

import p071H7.StorageManager;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p407p7.JvmMetadataVersion;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.f, reason: use source file name */
/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BinaryClassAnnotationAndConstantLoaderImpl2 {
    /* JADX INFO: renamed from: a */
    public static final BinaryClassAnnotationAndConstantLoaderImpl m18947a(ModuleDescriptor module, NotFoundClasses notFoundClasses, StorageManager storageManager, KotlinClassFinder kotlinClassFinder, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.m19859f(jvmMetadataVersion, "jvmMetadataVersion");
        BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = new BinaryClassAnnotationAndConstantLoaderImpl(module, notFoundClasses, storageManager, kotlinClassFinder);
        binaryClassAnnotationAndConstantLoaderImpl.m18931N(jvmMetadataVersion);
        return binaryClassAnnotationAndConstantLoaderImpl;
    }
}
