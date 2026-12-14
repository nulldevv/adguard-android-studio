package g;

/** ConnectionInfoExtensions.kt */
public final class d {
    private d() {}

    public static final String a(com.adguard.corelibs.proxy.ConnectionInfo connectionInfo) {
        kotlin.jvm.internal.p.g((Object) connectionInfo, "<this>");
        String text = connectionInfo.getAppName();
        if (text != null) {
            return text;
        }
        return "com.adguard.system";
    }

    public static final String b(com.adguard.corelibs.proxy.ConnectionInfo connectionInfo) {
        kotlin.jvm.internal.p.g((Object) connectionInfo, "<this>");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append((Object) connectionInfo);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
