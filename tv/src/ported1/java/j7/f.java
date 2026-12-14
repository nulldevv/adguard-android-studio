package j7;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public final class f {
    private f() {}

    public static final j7.e a(R6.H module, R6.K notFoundClasses, H7.n storageManager, j7.r kotlinClassFinder, p7.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        kotlin.jvm.internal.p.f((Object) notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) kotlinClassFinder, "kotlinClassFinder");
        kotlin.jvm.internal.p.f((Object) jvmMetadataVersion, "jvmMetadataVersion");
        j7.e item = new j7.e(module, notFoundClasses, storageManager, kotlinClassFinder);
        item.N(jvmMetadataVersion);
        return item;
    }
}
