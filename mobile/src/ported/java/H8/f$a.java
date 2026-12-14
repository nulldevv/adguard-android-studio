package H8;

/** modifierChecks.kt */
public final class f$a {
    private f$a() {}

    public static String a(H8.f item, J7.y functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        boolean flag = item.b(functionDescriptor);
        if (flag) {
            return null;
        }
        String text = item.getDescription();
        return text;
    }
}
