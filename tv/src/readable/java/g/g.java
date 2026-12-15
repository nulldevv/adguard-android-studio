package g;

import com.adguard.corelibs.proxy.ProxyServer.StartStatus;
import kotlin.jvm.internal.p;

/** ProxyServerStartStatusExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"},
    d2 = {"Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "", "a", "(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)Ljava/lang/String;", "explanation", "base_tvRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class g {
    private g() {}

    public static final String a(StartStatus startStatus) {
        p.f(startStatus, "<this>");
        int number = g$a.a[startStatus.ordinal()];
        String text;
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    throw new m6.l();
                }

                text = "Failed to start with internal error";
            } else {
                text = "Failed to start because the CA certificate of a key is invalid";
            }
        } else {
            text = "Started successfully";
        }

        return text;
    }
}
