package b8;

/** KotlinClassFinder.kt */
public final class s {
    private s() {}

    public static final b8.t a(b8.r item, Z7.g javaClass, h8.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) javaClass, "javaClass");
        kotlin.jvm.internal.p.g((Object) jvmMetadataVersion, "jvmMetadataVersion");
        b8.r$a item2 = item.a(javaClass, jvmMetadataVersion);
        if (item2 == null) {
            return null;
        }
        b8.t item3 = item2.a();
        return item3;
    }

    public static final b8.t b(b8.r item, i8.b classId, h8.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        kotlin.jvm.internal.p.g((Object) jvmMetadataVersion, "jvmMetadataVersion");
        b8.r$a item2 = item.b(classId, jvmMetadataVersion);
        if (item2 == null) {
            return null;
        }
        b8.t item3 = item2.a();
        return item3;
    }
}
