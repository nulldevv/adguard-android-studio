package j7;

/** methodSignatureBuildingUtils.kt */
public final class x {
    private x() {}

    public static final String a(j7.A item, R6.e classDescriptor, String jvmDescriptor) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.f((Object) jvmDescriptor, "jvmDescriptor");
        String text = j7.y.f(classDescriptor);
        return item.k(text, jvmDescriptor);
    }
}
