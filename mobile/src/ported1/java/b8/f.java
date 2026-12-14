package b8;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public final class f {
    private f() {}

    public static final b8.e a(J7.H module, J7.K notFoundClasses, z8.n storageManager, b8.r kotlinClassFinder, h8.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        kotlin.jvm.internal.p.g((Object) notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) kotlinClassFinder, "kotlinClassFinder");
        kotlin.jvm.internal.p.g((Object) jvmMetadataVersion, "jvmMetadataVersion");
        b8.e item = new b8.e(module, notFoundClasses, storageManager, kotlinClassFinder);
        item.N(jvmMetadataVersion);
        return item;
    }
}
