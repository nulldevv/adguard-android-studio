package g;
import g.m$a;
import e7.l;

/** ProxyServerStartStatusExtensions.kt */
public final class m {
    private m() {}

    public static final String a(com.adguard.corelibs.proxy.ProxyServer.StartStatus startStatus) {
        kotlin.jvm.internal.p.g((Object) startStatus, "<this>");
        int[] array = m$a.a;
        int value = ((Enum) startStatus).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return "Started successfully";
        }
        if (value2 == 2) {
            return "Failed to start because the CA certificate of a key is invalid";
        }
        if (value2 != 3) {
            l item = new l();
            throw item;
        }
        return "Failed to start with internal error";
    }
}
