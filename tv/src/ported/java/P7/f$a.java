package P7;

/** modifierChecks.kt */
public final class f$a {
    private f$a() {}

    public static String a(P7.f item, R6.y functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        boolean flag = item.a(functionDescriptor);
        if (flag) {
            return null;
        }
        String text = item.getDescription();
        return text;
    }
}
