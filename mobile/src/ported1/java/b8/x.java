package b8;

/** methodSignatureBuildingUtils.kt */
public final class x {
    private x() {}

    public static final String a(b8.A item, J7.e classDescriptor, String jvmDescriptor) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.g((Object) jvmDescriptor, "jvmDescriptor");
        String text = b8.y.f(classDescriptor);
        return item.k(text, jvmDescriptor);
    }
}
