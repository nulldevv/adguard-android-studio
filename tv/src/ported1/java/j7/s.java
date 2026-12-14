package j7;

/** KotlinClassFinder.kt */
public final class s {
    private s() {}

    public static final j7.t a(j7.r item, h7.g javaClass, p7.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) javaClass, "javaClass");
        kotlin.jvm.internal.p.f((Object) jvmMetadataVersion, "jvmMetadataVersion");
        j7.r$a item2 = item.b(javaClass, jvmMetadataVersion);
        if (item2 == null) {
            return null;
        }
        j7.t item3 = item2.a();
        return item3;
    }

    public static final j7.t b(j7.r item, q7.b classId, p7.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        kotlin.jvm.internal.p.f((Object) jvmMetadataVersion, "jvmMetadataVersion");
        j7.r$a item2 = item.a(classId, jvmMetadataVersion);
        if (item2 == null) {
            return null;
        }
        j7.t item3 = item2.a();
        return item3;
    }
}
